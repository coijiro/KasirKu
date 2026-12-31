package com.example.data

import android.content.Context
import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class KasirRepository(
    private val context: Context,
    private val db: AppDatabase
) {
    private val productDao = db.productDao()
    private val txDao = db.transactionDao()
    private val profileDao = db.profileDao()

    val products: Flow<List<Product>> = productDao.observeAll().map { list ->
        list.map { it.toDomain() }
    }

    val transactions: Flow<List<TransactionRecord>> = txDao.observeAll().map { list ->
        list.map { it.toDomain() }
    }

    val profile: Flow<StoreProfile> = profileDao.observe().map { entity ->
        entity?.toDomain() ?: StoreProfile()
    }

    suspend fun upsertProduct(product: Product) = withContext(Dispatchers.IO) {
        productDao.upsert(product.toEntity())
    }

    suspend fun deleteProduct(productId: String) = withContext(Dispatchers.IO) {
        val existing = productDao.getById(productId)
        if (existing != null && existing.photoPath.isNotBlank()) {
            deleteFileSafe(existing.photoPath)
        }
        productDao.deleteById(productId)
    }

    suspend fun saveTransactionAndUpdateStock(tx: TransactionRecord) = withContext(Dispatchers.IO) {
        tx.items.forEach { item ->
            val prod = productDao.getById(item.productId)
            if (prod != null && !prod.unlimited) {
                val newStock = (prod.stock - item.qty).coerceAtLeast(0)
                productDao.upsert(prod.copy(stock = newStock))
            }
        }
        txDao.upsert(tx.toEntity())
    }

    suspend fun deleteTransactionAndRestoreStock(tx: TransactionRecord) = withContext(Dispatchers.IO) {
        tx.items.forEach { item ->
            val prod = productDao.getById(item.productId)
            if (prod != null && !prod.unlimited) {
                productDao.upsert(prod.copy(stock = prod.stock + item.qty))
            }
        }
        txDao.deleteById(tx.id)
    }

    suspend fun saveProfile(profile: StoreProfile) = withContext(Dispatchers.IO) {
        profileDao.upsert(normalizeProfile(profile).toEntity())
    }

    fun normalizeProfile(raw: StoreProfile): StoreProfile {
        val hasQris = raw.qrisPayload.isNotBlank()
        var pm = raw.paymentMethods.copy(qris = hasQris)
        if (!pm.cash && !pm.qris && !pm.transfer && !pm.debit) {
            pm = pm.copy(cash = true)
        }
        return raw.copy(
            paperWidth = if (raw.paperWidth == "80") "80" else "58",
            cashierName = raw.cashierName.trim().ifEmpty { "Admin" },
            logoSize = raw.logoSize.coerceIn(32, 120),
            logoBgRemoved = raw.logoBgRemoved && raw.logoPath.isNotBlank(),
            paymentMethods = pm,
            qrisPayload = raw.qrisPayload.trim()
        )
    }

    suspend fun exportBackupJson(): String = withContext(Dispatchers.IO) {
        val prof = profileDao.get()?.toDomain() ?: StoreProfile()
        val prods = productDao.getAll().map { it.toDomain() }
        val txs = txDao.getAll().map { it.toDomain() }

        val root = JSONObject().apply {
            put("app", "KasirCore")
            put("version", 1)
            put("exportedAt", isoNow())
            put("profile", profileToJson(prof))
            put("products", JSONArray().apply {
                prods.forEach { put(productToJson(it)) }
            })
            put("transactions", JSONArray().apply {
                txs.forEach { put(txToJson(it)) }
            })
        }
        root.toString(2)
    }

    suspend fun restoreBackupJson(jsonString: String): Boolean = withContext(Dispatchers.IO) {
        try {
            val root = JSONObject(jsonString)
            val hasAny = root.has("products") || root.has("transactions") || root.has("profile")
            if (!hasAny) return@withContext false

            if (root.has("products") && root.get("products") is JSONArray) {
                val arr = root.getJSONArray("products")
                val imported = mutableListOf<ProductEntity>()
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val id = obj.optString("id").ifBlank { continue }
                    val name = obj.optString("name").ifBlank { continue }
                    val photoDataUrl = obj.optString("photoDataUrl", "")
                    val photoPath = if (photoDataUrl.startsWith("data:image")) {
                        writeDataUrlToFile(photoDataUrl, "prod_$id.png")
                    } else ""
                    imported.add(
                        ProductEntity(
                            id = id,
                            name = name,
                            sku = obj.optString("sku", "").uppercase(),
                            category = obj.optString("category", ""),
                            cost = obj.optDouble("cost", 0.0).coerceAtLeast(0.0),
                            price = obj.optDouble("price", 0.0).coerceAtLeast(0.0),
                            unlimited = obj.optBoolean("unlimited", true),
                            stock = obj.optInt("stock", 0).coerceAtLeast(0),
                            photoPath = photoPath,
                            createdAt = System.currentTimeMillis() - i
                        )
                    )
                }
                productDao.clearAll()
                productDao.upsertAll(imported)
            }

            if (root.has("transactions") && root.get("transactions") is JSONArray) {
                val arr = root.getJSONArray("transactions")
                val imported = mutableListOf<TransactionEntity>()
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val id = obj.optString("id").ifBlank { continue }
                    val itemsArr = obj.optJSONArray("items") ?: continue
                    val iso = obj.optString("createdAt", isoNow())
                    val millis = parseIsoMillis(iso)
                    imported.add(
                        TransactionEntity(
                            id = id,
                            invoiceNo = obj.optString("invoiceNo", ""),
                            createdAtIso = iso,
                            createdAtMillis = millis,
                            cashier = obj.optString("cashier", "Admin"),
                            customer = obj.optString("customer", ""),
                            method = obj.optString("method", "Cash"),
                            itemsJson = itemsArr.toString(),
                            subtotal = obj.optDouble("subtotal", 0.0),
                            discount = obj.optDouble("discount", 0.0),
                            total = obj.optDouble("total", 0.0),
                            costTotal = obj.optDouble("costTotal", 0.0),
                            paid = obj.optDouble("paid", 0.0),
                            change = obj.optDouble("change", 0.0)
                        )
                    )
                }
                txDao.clearAll()
                txDao.upsertAll(imported)
            }

            if (root.has("profile") && root.optJSONObject("profile") != null) {
                val obj = root.getJSONObject("profile")
                val logoData = obj.optString("logoDataUrl", "")
                val logoOrigData = obj.optString("logoOriginalDataUrl", "")
                val logoPath = if (logoData.startsWith("data:image")) {
                    writeDataUrlToFile(logoData, "store_logo.png")
                } else ""
                val logoOrigPath = if (logoOrigData.startsWith("data:image")) {
                    writeDataUrlToFile(logoOrigData, "store_logo_orig.png")
                } else ""
                val pmObj = obj.optJSONObject("paymentMethods")
                val biObj = obj.optJSONObject("bankInfo")
                val qrisPayload = obj.optString("qrisPayload", "").trim()
                val restored = normalizeProfile(
                    StoreProfile(
                        storeName = obj.optString("storeName", ""),
                        address = obj.optString("address", ""),
                        phone = obj.optString("phone", ""),
                        cashierName = obj.optString("cashierName", "Admin"),
                        lang = AppLanguage.fromCode(obj.optString("lang", "id")),
                        currency = obj.optString("currency", "IDR"),
                        paperWidth = obj.optString("paperWidth", "58"),
                        showSku = obj.optBoolean("showSku", false),
                        logoPath = logoPath,
                        logoOriginalPath = logoOrigPath,
                        logoBgRemoved = obj.optBoolean("logoBgRemoved", false),
                        showLogo = obj.optBoolean("showLogo", false),
                        logoSize = obj.optInt("logoSize", 56),
                        logoGrayscale = obj.optBoolean("logoGrayscale", true),
                        codeMode = CodeMode.fromValue(obj.optString("codeMode", "none")),
                        showHeaderNote = obj.optBoolean("showHeaderNote", false),
                        headerNote = obj.optString("headerNote", ""),
                        showFooterNote = obj.optBoolean("showFooterNote", false),
                        footerNote = obj.optString("footerNote", ""),
                        autoCut = obj.optBoolean("autoCut", false),
                        paymentMethods = PaymentMethodsConfig(
                            cash = pmObj?.optBoolean("Cash", true) ?: true,
                            qris = qrisPayload.isNotBlank(),
                            transfer = pmObj?.optBoolean("Transfer", false) ?: false,
                            debit = pmObj?.optBoolean("Debit", false) ?: false
                        ),
                        qrisPayload = qrisPayload,
                        qrisMerchantName = obj.optString("qrisMerchantName", ""),
                        qrisMerchantCity = obj.optString("qrisMerchantCity", ""),
                        qrisNmid = obj.optString("qrisNmid", ""),
                        qrisDynamicEnabled = obj.optBoolean("qrisDynamicEnabled", true),
                        bankInfo = BankInfo(
                            bank = biObj?.optString("bank", "") ?: "",
                            accountNo = biObj?.optString("accountNo", "") ?: "",
                            holder = biObj?.optString("holder", "") ?: ""
                        )
                    )
                )
                profileDao.upsert(restored.toEntity())
            }
            true
        } catch (_: Exception) {
            false
        }
    }

    private fun deleteFileSafe(path: String) {
        try {
            val f = File(path)
            if (f.exists() && f.canonicalPath.startsWith(context.filesDir.canonicalPath)) {
                f.delete()
            }
        } catch (_: Exception) {
        }
    }

    private fun fileToDataUrl(path: String): String {
        if (path.isBlank()) return ""
        return try {
            val file = File(path)
            if (!file.exists()) return ""
            val bytes = file.readBytes()
            val b64 = Base64.encodeToString(bytes, Base64.NO_WRAP)
            "data:image/png;base64,$b64"
        } catch (_: Exception) {
            ""
        }
    }

    private fun writeDataUrlToFile(dataUrl: String, fileName: String): String {
        return try {
            val comma = dataUrl.indexOf(',')
            val b64 = if (comma >= 0) dataUrl.substring(comma + 1) else dataUrl
            val bytes = Base64.decode(b64, Base64.DEFAULT)
            val dir = File(context.filesDir, "images").apply { mkdirs() }
            val safeName = fileName.replace(Regex("[^a-zA-Z0-9._-]"), "_")
            val target = File(dir, safeName)
            target.writeBytes(bytes)
            target.absolutePath
        } catch (_: Exception) {
            ""
        }
    }

    private fun productToJson(p: Product): JSONObject = JSONObject().apply {
        put("id", p.id)
        put("sku", p.sku)
        put("name", p.name)
        put("category", p.category)
        put("cost", p.cost)
        put("price", p.price)
        put("unlimited", p.unlimited)
        put("stock", p.stock)
        put("photoDataUrl", fileToDataUrl(p.photoPath))
    }

    private fun txToJson(tx: TransactionRecord): JSONObject = JSONObject().apply {
        put("id", tx.id)
        put("invoiceNo", tx.invoiceNo)
        put("createdAt", tx.createdAtIso)
        put("cashier", tx.cashier)
        put("customer", tx.customer)
        put("method", tx.method)
        put("items", itemsToJsonArray(tx.items))
        put("subtotal", tx.subtotal)
        put("discount", tx.discount)
        put("total", tx.total)
        put("costTotal", tx.costTotal)
        put("paid", tx.paid)
        put("change", tx.change)
    }

    private fun profileToJson(p: StoreProfile): JSONObject = JSONObject().apply {
        put("storeName", p.storeName)
        put("address", p.address)
        put("phone", p.phone)
        put("cashierName", p.cashierName)
        put("lang", p.lang.code)
        put("currency", p.currency)
        put("paperWidth", p.paperWidth)
        put("showSku", p.showSku)
        put("logoDataUrl", fileToDataUrl(p.logoPath))
        put("logoOriginalDataUrl", fileToDataUrl(p.logoOriginalPath))
        put("logoBgRemoved", p.logoBgRemoved)
        put("showLogo", p.showLogo)
        put("logoSize", p.logoSize)
        put("logoGrayscale", p.logoGrayscale)
        put("codeMode", p.codeMode.value)
        put("showHeaderNote", p.showHeaderNote)
        put("headerNote", p.headerNote)
        put("showFooterNote", p.showFooterNote)
        put("footerNote", p.footerNote)
        put("autoCut", p.autoCut)
        put("paymentMethods", JSONObject().apply {
            put("Cash", p.paymentMethods.cash)
            put("QRIS", p.hasQris)
            put("Transfer", p.paymentMethods.transfer)
            put("Debit", p.paymentMethods.debit)
        })
        put("qrisPayload", p.qrisPayload)
        put("qrisMerchantName", p.qrisMerchantName)
        put("qrisMerchantCity", p.qrisMerchantCity)
        put("qrisNmid", p.qrisNmid)
        put("qrisDynamicEnabled", p.qrisDynamicEnabled)
        put("bankInfo", JSONObject().apply {
            put("bank", p.bankInfo.bank)
            put("accountNo", p.bankInfo.accountNo)
            put("holder", p.bankInfo.holder)
        })
    }

    companion object {
        fun isoNow(): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
            sdf.timeZone = TimeZone.getTimeZone("UTC")
            return sdf.format(Date())
        }

        private fun parseIsoMillis(iso: String): Long {
            val formats = listOf(
                "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
                "yyyy-MM-dd'T'HH:mm:ss'Z'",
                "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
                "yyyy-MM-dd'T'HH:mm:ssXXX"
            )
            for (fmt in formats) {
                try {
                    val sdf = SimpleDateFormat(fmt, Locale.US)
                    sdf.timeZone = TimeZone.getTimeZone("UTC")
                    val d = sdf.parse(iso)
                    if (d != null) return d.time
                } catch (_: Exception) {
                }
            }
            return System.currentTimeMillis()
        }

        fun itemsToJsonArray(items: List<TransactionItem>): JSONArray = JSONArray().apply {
            items.forEach { item ->
                put(JSONObject().apply {
                    put("productId", item.productId)
                    put("sku", item.sku)
                    put("name", item.name)
                    put("price", item.price)
                    put("cost", item.cost)
                    put("qty", item.qty)
                    put("discount", item.discount)
                })
            }
        }

        fun jsonToItems(json: String): List<TransactionItem> {
            return try {
                val arr = JSONArray(json)
                buildList {
                    for (i in 0 until arr.length()) {
                        val obj = arr.optJSONObject(i) ?: continue
                        add(
                            TransactionItem(
                                productId = obj.optString("productId", ""),
                                sku = obj.optString("sku", ""),
                                name = obj.optString("name", ""),
                                price = obj.optDouble("price", 0.0),
                                cost = obj.optDouble("cost", 0.0),
                                qty = obj.optInt("qty", 1),
                                discount = obj.optDouble("discount", 0.0)
                            )
                        )
                    }
                }
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
}

private fun ProductEntity.toDomain() = Product(
    id = id, name = name, sku = sku, category = category,
    cost = cost, price = price, unlimited = unlimited,
    stock = stock, photoPath = photoPath, createdAt = createdAt
)

private fun Product.toEntity() = ProductEntity(
    id = id, name = name, sku = sku, category = category,
    cost = cost, price = price, unlimited = unlimited,
    stock = stock, photoPath = photoPath, createdAt = createdAt
)

private fun TransactionEntity.toDomain() = TransactionRecord(
    id = id, invoiceNo = invoiceNo, createdAtIso = createdAtIso,
    createdAtMillis = createdAtMillis, cashier = cashier,
    customer = customer, method = method,
    items = KasirRepository.jsonToItems(itemsJson),
    subtotal = subtotal, discount = discount, total = total,
    costTotal = costTotal, paid = paid, change = change
)

private fun TransactionRecord.toEntity() = TransactionEntity(
    id = id, invoiceNo = invoiceNo, createdAtIso = createdAtIso,
    createdAtMillis = createdAtMillis, cashier = cashier,
    customer = customer, method = method,
    itemsJson = KasirRepository.itemsToJsonArray(items).toString(),
    subtotal = subtotal, discount = discount, total = total,
    costTotal = costTotal, paid = paid, change = change
)

private fun StoreProfileEntity.toDomain() = StoreProfile(
    storeName = storeName, address = address, phone = phone,
    cashierName = cashierName.ifBlank { "Admin" },
    lang = AppLanguage.fromCode(lang),
    currency = currency, paperWidth = paperWidth,
    showSku = showSku, logoPath = logoPath,
    logoOriginalPath = logoOriginalPath,
    logoBgRemoved = logoBgRemoved, showLogo = showLogo,
    logoSize = logoSize, logoGrayscale = logoGrayscale,
    codeMode = CodeMode.fromValue(codeMode),
    showHeaderNote = showHeaderNote, headerNote = headerNote,
    showFooterNote = showFooterNote, footerNote = footerNote,
    autoCut = autoCut,
    paymentMethods = PaymentMethodsConfig(
        cash = pmCash, qris = pmQris && qrisPayload.isNotBlank(),
        transfer = pmTransfer, debit = pmDebit
    ),
    qrisPayload = qrisPayload,
    qrisMerchantName = qrisMerchantName,
    qrisMerchantCity = qrisMerchantCity,
    qrisNmid = qrisNmid,
    qrisDynamicEnabled = qrisDynamicEnabled,
    bankInfo = BankInfo(bankName, bankAccountNo, bankHolder)
)

private fun StoreProfile.toEntity() = StoreProfileEntity(
    id = 1, storeName = storeName, address = address, phone = phone,
    cashierName = cashierName, lang = lang.code, currency = currency,
    paperWidth = paperWidth, showSku = showSku, logoPath = logoPath,
    logoOriginalPath = logoOriginalPath, logoBgRemoved = logoBgRemoved,
    showLogo = showLogo, logoSize = logoSize, logoGrayscale = logoGrayscale,
    codeMode = codeMode.value, showHeaderNote = showHeaderNote,
    headerNote = headerNote, showFooterNote = showFooterNote,
    footerNote = footerNote, autoCut = autoCut,
    pmCash = paymentMethods.cash, pmQris = paymentMethods.qris && qrisPayload.isNotBlank(),
    pmTransfer = paymentMethods.transfer, pmDebit = paymentMethods.debit,
    qrisPayload = qrisPayload, qrisMerchantName = qrisMerchantName,
    qrisMerchantCity = qrisMerchantCity, qrisNmid = qrisNmid,
    qrisDynamicEnabled = qrisDynamicEnabled,
    bankName = bankInfo.bank, bankAccountNo = bankInfo.accountNo, bankHolder = bankInfo.holder
)
