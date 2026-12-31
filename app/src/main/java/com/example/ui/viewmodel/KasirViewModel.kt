package com.example.ui.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.KasirCoreApp
import com.example.data.AppLanguage
import com.example.data.AppTab
import com.example.data.BankInfo
import com.example.data.CartItem
import com.example.data.CartTotals
import com.example.data.CodeMode
import com.example.data.DownloadFormat
import com.example.data.KasirRepository
import com.example.data.Product
import com.example.data.ReportPeriod
import com.example.data.ScannerTarget
import com.example.data.StoreProfile
import com.example.data.ToastKind
import com.example.data.ToastMessage
import com.example.data.TransactionItem
import com.example.data.TransactionRecord
import com.example.util.ExcelExporter
import com.example.util.Formatters
import com.example.util.I18n
import com.example.util.ImageUtils
import com.example.util.QrisUtils
import com.example.util.ReceiptRenderer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar

data class KasirUiState(
    val activeTab: AppTab = AppTab.POS,
    val products: List<Product> = emptyList(),
    val transactions: List<TransactionRecord> = emptyList(),
    val profile: StoreProfile = StoreProfile(),
    val cart: List<CartItem> = emptyList(),
    val cartPay: String = "",
    val cartMethod: String = "Cash",
    val cartCustomer: String = "",
    val posSearch: String = "",
    val posCategory: String = "__all__",
    val prodSearch: String = "",
    val prodCategory: String = "__all__",
    val histSearch: String = "",
    val histMethod: String = "all",
    val repPeriod: ReportPeriod = ReportPeriod.TODAY,
    val showMobileCartModal: Boolean = false,
    val editingProduct: Product? = null,
    val showProductModal: Boolean = false,
    val pendingProductPhotoPath: String = "",
    val showScannerModal: Boolean = false,
    val scannerTarget: ScannerTarget = ScannerTarget.POS,
    val currentReceiptTx: TransactionRecord? = null,
    val showDownloadFmtModal: Boolean = false,
    val qrisModalPayload: String? = null,
    val qrisModalTotal: Double = 0.0,
    val qrisModalIsDynamic: Boolean = true,
    val showTransferModal: Boolean = false,
    val transferModalTotal: Double = 0.0,
    val confirmDeleteProduct: Product? = null,
    val confirmDeleteTx: TransactionRecord? = null,
    val toast: ToastMessage? = null
) {
    fun t(key: String): String = I18n.t(profile.lang, key)

    val categories: List<String>
        get() = products.mapNotNull { it.category.trim().takeIf(String::isNotEmpty) }.distinct().sorted()

    val cartTotals: CartTotals
        get() {
            val subtotal = Formatters.roundMoney(cart.sumOf { it.lineGross }, profile.currency)
            val discount = Formatters.roundMoney(cart.sumOf { it.clampedDiscount }, profile.currency)
            val total = (subtotal - discount).coerceAtLeast(0.0)
            val paidRaw = cartPay.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
            val effectivePaid = if (cartMethod == "Cash") paidRaw else total
            val change = (effectivePaid - total).coerceAtLeast(0.0)
            val itemCount = cart.sumOf { it.qty }
            return CartTotals(subtotal, discount, total, paidRaw, effectivePaid, change, itemCount)
        }
}

class KasirViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: KasirRepository = (application as KasirCoreApp).repository
    private var toastCounter = 0L

    private val _local = MutableStateFlow(KasirUiState())

    val uiState: StateFlow<KasirUiState> = combine(
        _local,
        repo.products,
        repo.transactions,
        repo.profile
    ) { local, products, transactions, profile ->
        val enabledMethods = profile.enabledPaymentMethods
        val safeMethod = if (local.cartMethod in enabledMethods) local.cartMethod else enabledMethods.first()
        val cats = products.mapNotNull { it.category.trim().takeIf(String::isNotEmpty) }.distinct()
        val safePosCat = if (local.posCategory == "__all__" || local.posCategory in cats) local.posCategory else "__all__"
        val safeProdCat = if (local.prodCategory == "__all__" || local.prodCategory in cats) local.prodCategory else "__all__"
        val safeHistFilter = if (local.histMethod == "all" || local.histMethod in enabledMethods) local.histMethod else "all"
        local.copy(
            products = products,
            transactions = transactions,
            profile = profile,
            cartMethod = safeMethod,
            posCategory = safePosCat,
            prodCategory = safeProdCat,
            histMethod = safeHistFilter
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = KasirUiState()
    )

    fun showToast(kind: ToastKind, message: String) {
        val id = ++toastCounter
        _local.update { it.copy(toast = ToastMessage(id, kind, message)) }
        viewModelScope.launch {
            delay(2_400)
            _local.update { cur -> if (cur.toast?.id == id) cur.copy(toast = null) else cur }
        }
    }

    fun dismissToast() = _local.update { it.copy(toast = null) }

    private fun t(key: String): String = I18n.t(uiState.value.profile.lang, key)

    fun selectTab(tab: AppTab) = _local.update { it.copy(activeTab = tab) }

    // Search & filters
    fun updatePosSearch(value: String) = _local.update { it.copy(posSearch = value) }
    fun selectPosCategory(cat: String) = _local.update { it.copy(posCategory = cat) }
    fun updateProdSearch(value: String) = _local.update { it.copy(prodSearch = value) }
    fun selectProdCategory(cat: String) = _local.update { it.copy(prodCategory = cat) }
    fun updateHistSearch(value: String) = _local.update { it.copy(histSearch = value) }
    fun selectHistMethod(method: String) = _local.update { it.copy(histMethod = method) }
    fun selectReportPeriod(period: ReportPeriod) = _local.update { it.copy(repPeriod = period) }

    fun submitPosBarcodeEnter() {
        val q = uiState.value.posSearch.trim()
        if (q.isEmpty()) return
        val match = findProductByBarcode(uiState.value.products, q)
        if (match != null) {
            addToCart(match.id)
            _local.update { it.copy(posSearch = "") }
        }
    }

    // Cart
    fun setMobileCartVisible(visible: Boolean) = _local.update { it.copy(showMobileCartModal = visible) }

    fun addToCart(productId: String) {
        val state = uiState.value
        val prod = state.products.firstOrNull { it.id == productId } ?: return
        val existing = state.cart.firstOrNull { it.productId == prod.id }
        val nextQty = (existing?.qty ?: 0) + 1
        if (!prod.unlimited && nextQty > prod.stock) {
            showToast(ToastKind.WARNING, t("toastStockLimit"))
            return
        }
        val nextCart = if (existing != null) {
            state.cart.map { if (it.productId == prod.id) it.copy(qty = nextQty) else it }
        } else {
            state.cart + CartItem(
                productId = prod.id,
                sku = prod.sku,
                name = prod.name,
                price = prod.price,
                cost = prod.cost,
                qty = 1
            )
        }
        _local.update { it.copy(cart = nextCart) }
    }

    fun updateCartQty(productId: String, delta: Int) {
        val state = uiState.value
        val item = state.cart.firstOrNull { it.productId == productId } ?: return
        val prod = state.products.firstOrNull { it.id == productId }
        val nextQty = item.qty + delta
        val nextCart = if (nextQty <= 0) {
            state.cart.filterNot { it.productId == productId }
        } else {
            if (prod != null && !prod.unlimited && nextQty > prod.stock) {
                showToast(ToastKind.WARNING, t("toastStockLimit"))
                return
            }
            state.cart.map {
                if (it.productId == productId) {
                    val maxDisc = it.price * nextQty
                    it.copy(qty = nextQty, discount = it.discount.coerceAtMost(maxDisc))
                } else it
            }
        }
        _local.update {
            it.copy(
                cart = nextCart,
                cartPay = if (nextCart.isEmpty()) "" else it.cartPay
            )
        }
    }

    fun updateCartItemDiscount(productId: String, rawValue: String) {
        val parsed = rawValue.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
        _local.update { st ->
            st.copy(cart = st.cart.map { item ->
                if (item.productId == productId) {
                    item.copy(discount = parsed.coerceAtMost(item.lineGross))
                } else item
            })
        }
    }

    fun updateCartCustomer(value: String) = _local.update { it.copy(cartCustomer = value) }
    fun updateCartMethod(method: String) = _local.update { it.copy(cartMethod = method) }
    fun updateCartPay(value: String) = _local.update { it.copy(cartPay = value) }

    fun setQuickCashExact() {
        val total = uiState.value.cartTotals.total
        _local.update { it.copy(cartPay = Formatters.formatInputNumber(total)) }
    }

    fun setQuickCashAmount(amountIdr: Double) {
        _local.update { it.copy(cartPay = Formatters.formatInputNumber(amountIdr)) }
    }

    fun clearCart() {
        _local.update {
            it.copy(
                cart = emptyList(),
                cartPay = "",
                cartCustomer = "",
                showMobileCartModal = false
            )
        }
    }

    // Checkout flow
    fun checkout(bypassPopup: Boolean = false) {
        val state = uiState.value
        if (state.cart.isEmpty()) {
            showToast(ToastKind.WARNING, t("toastCartEmpty"))
            return
        }
        val totals = state.cartTotals

        if (state.cartMethod == "QRIS" && !bypassPopup && state.profile.hasQris) {
            val isDynamic = state.profile.qrisDynamicEnabled && totals.total > 0.0
            val payload = if (isDynamic) {
                QrisUtils.buildDynamicQris(state.profile.qrisPayload, totals.total)
            } else {
                state.profile.qrisPayload
            }
            _local.update {
                it.copy(
                    qrisModalPayload = payload,
                    qrisModalTotal = totals.total,
                    qrisModalIsDynamic = isDynamic
                )
            }
            return
        }

        if (state.cartMethod == "Transfer" && !bypassPopup) {
            val bi = state.profile.bankInfo
            if (bi.bank.isNotBlank() || bi.accountNo.isNotBlank()) {
                _local.update {
                    it.copy(
                        showTransferModal = true,
                        transferModalTotal = totals.total
                    )
                }
                return
            }
        }

        val finalPaid = if (state.cartMethod == "Cash") {
            if (state.cartPay.isBlank()) {
                totals.total
            } else if (totals.effectivePaid < totals.total) {
                showToast(ToastKind.WARNING, t("toastPayInsufficient"))
                return
            } else {
                totals.paidRaw
            }
        } else {
            totals.total
        }

        val nowMillis = System.currentTimeMillis()
        val tx = TransactionRecord(
            id = Formatters.genId("tx"),
            invoiceNo = Formatters.genInvoiceNo(),
            createdAtIso = KasirRepository.isoNow(),
            createdAtMillis = nowMillis,
            cashier = state.profile.cashierName.ifBlank { "Admin" },
            customer = state.cartCustomer.trim(),
            method = state.cartMethod,
            items = state.cart.map {
                TransactionItem(
                    productId = it.productId,
                    sku = it.sku,
                    name = it.name,
                    price = it.price,
                    cost = it.cost,
                    qty = it.qty,
                    discount = it.clampedDiscount
                )
            },
            subtotal = totals.subtotal,
            discount = totals.discount,
            total = totals.total,
            costTotal = state.cart.sumOf { it.cost * it.qty },
            paid = finalPaid,
            change = (finalPaid - totals.total).coerceAtLeast(0.0)
        )

        viewModelScope.launch {
            repo.saveTransactionAndUpdateStock(tx)
            _local.update {
                it.copy(
                    cart = emptyList(),
                    cartPay = "",
                    cartCustomer = "",
                    showMobileCartModal = false,
                    qrisModalPayload = null,
                    showTransferModal = false,
                    currentReceiptTx = tx
                )
            }
            showToast(ToastKind.SUCCESS, t("toastCheckoutOk"))
        }
    }

    fun dismissQrisModal() = _local.update { it.copy(qrisModalPayload = null) }
    fun dismissTransferModal() = _local.update { it.copy(showTransferModal = false) }

    // Products CRUD
    fun openAddProductModal() {
        _local.update {
            it.copy(
                editingProduct = null,
                pendingProductPhotoPath = "",
                showProductModal = true
            )
        }
    }

    fun openEditProductModal(product: Product) {
        _local.update {
            it.copy(
                editingProduct = product,
                pendingProductPhotoPath = product.photoPath,
                showProductModal = true
            )
        }
    }

    fun closeProductModal() {
        _local.update { it.copy(showProductModal = false) }
    }

    fun setPendingProductPhotoFromUri(uri: Uri, extraRotationDegrees: Int = 0) {
        viewModelScope.launch {
            val fileName = "prod_${System.currentTimeMillis()}.png"
            val path = ImageUtils.saveCompressedImageFromUri(
                getApplication(),
                uri,
                fileName,
                maxSide = 360,
                extraRotationDegrees = extraRotationDegrees
            )
            if (path != null) {
                _local.update { it.copy(pendingProductPhotoPath = path) }
            } else {
                showToast(ToastKind.ERROR, t("toastLogoError"))
            }
        }
    }

    fun clearPendingProductPhoto() = _local.update { it.copy(pendingProductPhotoPath = "") }

    fun saveProduct(
        id: String?,
        name: String,
        sku: String,
        category: String,
        costText: String,
        priceText: String,
        stockText: String,
        unlimited: Boolean
    ) {
        val cleanName = name.trim()
        val price = priceText.trim().toDoubleOrNull()
        if (cleanName.isEmpty() || price == null || price < 0.0) {
            showToast(ToastKind.WARNING, t("toastInvalidProduct"))
            return
        }
        val cost = (costText.trim().toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)
        val stock = if (unlimited) 0 else (stockText.trim().toIntOrNull() ?: 0).coerceAtLeast(0)
        val existing = id?.let { eid -> uiState.value.products.firstOrNull { it.id == eid } }
        val product = Product(
            id = existing?.id ?: Formatters.genId("prod"),
            name = cleanName,
            sku = sku.trim().uppercase(),
            category = category.trim(),
            cost = cost,
            price = price,
            unlimited = unlimited,
            stock = stock,
            photoPath = _local.value.pendingProductPhotoPath,
            createdAt = existing?.createdAt ?: System.currentTimeMillis()
        )
        viewModelScope.launch {
            repo.upsertProduct(product)
            // Keep cart synced with edited product
            _local.update { st ->
                val syncedCart = st.cart.mapNotNull { item ->
                    if (item.productId != product.id) item
                    else if (!product.unlimited && product.stock <= 0) null
                    else item.copy(
                        name = product.name,
                        sku = product.sku,
                        price = product.price,
                        cost = product.cost,
                        qty = if (product.unlimited) item.qty else item.qty.coerceAtMost(product.stock)
                    )
                }
                st.copy(cart = syncedCart, showProductModal = false)
            }
            showToast(ToastKind.SUCCESS, t("toastProdSaved"))
        }
    }

    fun requestDeleteProduct(product: Product) = _local.update { it.copy(confirmDeleteProduct = product) }
    fun cancelDeleteProduct() = _local.update { it.copy(confirmDeleteProduct = null) }

    fun confirmDeleteProduct() {
        val prod = _local.value.confirmDeleteProduct ?: return
        viewModelScope.launch {
            repo.deleteProduct(prod.id)
            _local.update {
                it.copy(
                    confirmDeleteProduct = null,
                    cart = it.cart.filterNot { c -> c.productId == prod.id }
                )
            }
            showToast(ToastKind.SUCCESS, t("toastProdDeleted"))
        }
    }

    // History
    fun openReceipt(tx: TransactionRecord) = _local.update { it.copy(currentReceiptTx = tx) }
    fun closeReceipt() = _local.update { it.copy(currentReceiptTx = null, showDownloadFmtModal = false) }
    fun setDownloadFmtVisible(visible: Boolean) = _local.update { it.copy(showDownloadFmtModal = visible) }

    fun requestDeleteTx(tx: TransactionRecord) = _local.update { it.copy(confirmDeleteTx = tx) }
    fun cancelDeleteTx() = _local.update { it.copy(confirmDeleteTx = null) }

    fun confirmDeleteTx() {
        val tx = _local.value.confirmDeleteTx ?: return
        viewModelScope.launch {
            repo.deleteTransactionAndRestoreStock(tx)
            _local.update { it.copy(confirmDeleteTx = null) }
            showToast(ToastKind.SUCCESS, t("toastTxDeleted"))
        }
    }

    // Barcode Scanner
    private val _scannedSkuCallback = MutableStateFlow<String?>(null)
    val scannedSkuCallback: StateFlow<String?> = _scannedSkuCallback.asStateFlow()
    fun consumeScannedSku() { _scannedSkuCallback.value = null }

    fun openScanner(target: ScannerTarget) {
        _local.update { it.copy(scannerTarget = target, showScannerModal = true) }
    }

    fun closeScanner() = _local.update { it.copy(showScannerModal = false) }

    private fun findProductByBarcode(products: List<Product>, rawCode: String): Product? {
        val code = rawCode.trim().uppercase()
        if (code.isEmpty()) return null
        products.firstOrNull { it.sku.trim().uppercase() == code }?.let { return it }
        if (code.all { it.isDigit() } && code.length in 12..13) {
            val normalizedCode = code.trimStart('0')
            if (normalizedCode.isNotEmpty()) {
                return products.firstOrNull { prod ->
                    val sku = prod.sku.trim()
                    sku.all { it.isDigit() } && sku.length in 12..13 && sku.trimStart('0') == normalizedCode
                }
            }
        }
        return null
    }

    fun onBarcodeScanned(rawCode: String) {
        val code = rawCode.trim().uppercase()
        val target = _local.value.scannerTarget
        closeScanner()
        if (code.isEmpty()) return
        if (target == ScannerTarget.POS) {
            val match = findProductByBarcode(uiState.value.products, code)
            if (match != null) {
                if (!match.unlimited && match.stock <= 0) {
                    showToast(ToastKind.WARNING, "${t("toastScanOutOfStock")}: ${match.name}")
                } else {
                    addToCart(match.id)
                    showToast(ToastKind.SUCCESS, "${t("toastScanOk")}: ${match.name}")
                }
            } else {
                showToast(ToastKind.WARNING, "${t("toastScanNotFound")}: $code")
            }
        } else {
            _scannedSkuCallback.value = code
            showToast(ToastKind.SUCCESS, "${t("toastScanOk")}: $code")
        }
    }

    // Profile & Settings
    private fun updateProfile(toastMsg: String? = null, transform: (StoreProfile) -> StoreProfile) {
        val next = repo.normalizeProfile(transform(uiState.value.profile))
        viewModelScope.launch {
            repo.saveProfile(next)
            if (toastMsg != null) showToast(ToastKind.SUCCESS, toastMsg)
        }
    }

    fun saveStoreIdentity(storeName: String, address: String, phone: String, cashierName: String) {
        updateProfile(toastMsg = t("toastProfileSaved")) {
            it.copy(
                storeName = storeName.trim(),
                address = address.trim(),
                phone = phone.trim(),
                cashierName = cashierName.trim().ifEmpty { "Admin" }
            )
        }
    }

    fun updateIdentityLive(storeName: String? = null, address: String? = null, phone: String? = null, cashierName: String? = null) {
        updateProfile { cur ->
            cur.copy(
                storeName = storeName ?: cur.storeName,
                address = address ?: cur.address,
                phone = phone ?: cur.phone,
                cashierName = (cashierName ?: cur.cashierName).ifBlank { "Admin" }
            )
        }
    }

    fun togglePaymentMethod(key: String, checked: Boolean) {
        val cur = uiState.value.profile
        val pm = cur.paymentMethods
        val nextPm = when (key) {
            "Cash" -> pm.copy(cash = checked)
            "Transfer" -> pm.copy(transfer = checked)
            else -> pm
        }
        val activeCount = listOf(nextPm.cash, nextPm.qris && cur.hasQris, nextPm.transfer).count { it }
        if (!checked && activeCount == 0) {
            showToast(ToastKind.WARNING, t("pmMinOne"))
            return
        }
        updateProfile { it.copy(paymentMethods = nextPm) }
    }

    fun updateBankInfo(bank: String? = null, accountNo: String? = null, holder: String? = null) {
        updateProfile { cur ->
            cur.copy(
                bankInfo = BankInfo(
                    bank = bank ?: cur.bankInfo.bank,
                    accountNo = accountNo ?: cur.bankInfo.accountNo,
                    holder = holder ?: cur.bankInfo.holder
                )
            )
        }
    }

    fun importQrisFromUri(uri: Uri) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                QrisUtils.decodeQrPayloadFromUri(getApplication(), uri)
            }
            result.onSuccess { payload ->
                val info = QrisUtils.extractQrisInfo(payload)
                updateProfile(toastMsg = t("pmQrisExtracted")) { cur ->
                    cur.copy(
                        qrisPayload = payload,
                        qrisMerchantName = info.merchantName,
                        qrisMerchantCity = info.merchantCity,
                        qrisNmid = info.nmid,
                        paymentMethods = cur.paymentMethods.copy(qris = true)
                    )
                }
            }.onFailure { err ->
                showToast(ToastKind.ERROR, err.message ?: t("toastLogoError"))
            }
        }
    }

    fun toggleQrisDynamic(enabled: Boolean) {
        updateProfile { it.copy(qrisDynamicEnabled = enabled) }
    }

    fun removeQris() {
        updateProfile(toastMsg = t("pmQrisRemoved")) { cur ->
            val otherActive = cur.paymentMethods.cash || cur.paymentMethods.transfer
            cur.copy(
                qrisPayload = "",
                qrisMerchantName = "",
                qrisMerchantCity = "",
                qrisNmid = "",
                paymentMethods = cur.paymentMethods.copy(
                    qris = false,
                    cash = if (otherActive) cur.paymentMethods.cash else true
                )
            )
        }
    }

    fun setLanguage(lang: AppLanguage) = updateProfile { it.copy(lang = lang) }

    fun setCurrency(code: String) {
        if (!Formatters.CURRENCIES.containsKey(code)) return
        updateProfile { it.copy(currency = code) }
        val meta = Formatters.currencyMeta(code)
        val msg = if (code == "IDR") {
            "Mata uang aktif: IDR (Rp)"
        } else {
            "Kurs aktif: 1 $code ≈ ${Formatters.formatIdrPlain(meta.idrRate)}"
        }
        showToast(ToastKind.INFO, msg)
    }

    fun setPaperWidth(width: String) {
        updateProfile { it.copy(paperWidth = if (width == "80") "80" else "58") }
    }

    fun updateReceiptSettings(
        showSku: Boolean? = null,
        showLogo: Boolean? = null,
        logoGrayscale: Boolean? = null,
        logoSize: Int? = null,
        codeMode: CodeMode? = null,
        showHeaderNote: Boolean? = null,
        headerNote: String? = null,
        showFooterNote: Boolean? = null,
        footerNote: String? = null,
        autoCut: Boolean? = null
    ) {
        updateProfile { cur ->
            cur.copy(
                showSku = showSku ?: cur.showSku,
                showLogo = showLogo ?: cur.showLogo,
                logoGrayscale = logoGrayscale ?: cur.logoGrayscale,
                logoSize = logoSize ?: cur.logoSize,
                codeMode = codeMode ?: cur.codeMode,
                showHeaderNote = showHeaderNote ?: cur.showHeaderNote,
                headerNote = headerNote ?: cur.headerNote,
                showFooterNote = showFooterNote ?: cur.showFooterNote,
                footerNote = footerNote ?: cur.footerNote,
                autoCut = autoCut ?: cur.autoCut
            )
        }
    }

    fun importLogoFromUri(uri: Uri) {
        viewModelScope.launch {
            val saved = ImageUtils.saveCompressedImageFromUri(getApplication(), uri, "store_logo_${System.currentTimeMillis()}.png", maxSide = 320)
            if (saved != null) {
                updateProfile(toastMsg = t("toastLogoUpdated")) {
                    it.copy(
                        logoPath = saved,
                        logoOriginalPath = "",
                        logoBgRemoved = false,
                        showLogo = true
                    )
                }
            } else {
                showToast(ToastKind.ERROR, t("toastLogoError"))
            }
        }
    }

    fun removeLogo() {
        updateProfile(toastMsg = t("toastLogoRemoved")) {
            it.copy(
                logoPath = "",
                logoOriginalPath = "",
                logoBgRemoved = false,
                showLogo = false
            )
        }
    }

    fun toggleLogoBackgroundRemoval() {
        val cur = uiState.value.profile
        if (!cur.hasLogo) return
        viewModelScope.launch {
            if (cur.logoBgRemoved) {
                val restored = cur.logoOriginalPath.ifBlank { cur.logoPath }
                updateProfile(toastMsg = t("toastLogoBgRestored")) {
                    it.copy(
                        logoPath = restored,
                        logoOriginalPath = "",
                        logoBgRemoved = false
                    )
                }
            } else {
                val origPath = cur.logoOriginalPath.ifBlank { cur.logoPath }
                val processed = ImageUtils.removeBackgroundFloodFill(
                    getApplication(),
                    origPath,
                    "store_logo_nobg_${System.currentTimeMillis()}.png"
                )
                if (processed != null) {
                    updateProfile(toastMsg = t("toastLogoBgRemoved")) {
                        it.copy(
                            logoOriginalPath = origPath,
                            logoPath = processed,
                            logoBgRemoved = true
                        )
                    }
                } else {
                    showToast(ToastKind.ERROR, t("toastLogoBgError"))
                }
            }
        }
    }

    // Export / Backup / Restore
    fun filteredReportTransactions(state: KasirUiState): List<TransactionRecord> {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val todayStart = cal.timeInMillis
        val minMillis = when (state.repPeriod) {
            ReportPeriod.TODAY -> todayStart
            ReportPeriod.DAYS_7 -> todayStart - 6L * 86_400_000L
            ReportPeriod.DAYS_30 -> todayStart - 29L * 86_400_000L
            ReportPeriod.ALL -> 0L
        }
        return state.transactions.filter { it.createdAtMillis >= minMillis }
    }

    fun exportExcelToUri(uri: Uri) {
        val txs = filteredReportTransactions(uiState.value)
        if (txs.isEmpty()) {
            showToast(ToastKind.WARNING, t("toastExportEmpty"))
            return
        }
        viewModelScope.launch {
            val ok = ExcelExporter.exportTransactionsXlsx(getApplication(), uri, txs)
            showToast(
                if (ok) ToastKind.SUCCESS else ToastKind.ERROR,
                t(if (ok) "toastExportOk" else "toastExportErr")
            )
        }
    }

    fun exportBackupToUri(uri: Uri) {
        viewModelScope.launch {
            try {
                val json = repo.exportBackupJson()
                val ok = withContext(Dispatchers.IO) {
                    getApplication<Application>().contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(json.toByteArray(Charsets.UTF_8))
                        true
                    } ?: false
                }
                showToast(
                    if (ok) ToastKind.SUCCESS else ToastKind.ERROR,
                    t(if (ok) "toastBackupOk" else "toastRestoreErr")
                )
            } catch (_: Exception) {
                showToast(ToastKind.ERROR, t("toastRestoreErr"))
            }
        }
    }

    fun restoreBackupFromUri(uri: Uri) {
        viewModelScope.launch {
            val json = withContext(Dispatchers.IO) {
                try {
                    getApplication<Application>().contentResolver.openInputStream(uri)?.use {
                        it.bufferedReader(Charsets.UTF_8).readText()
                    }
                } catch (_: Exception) {
                    null
                }
            }
            if (json.isNullOrBlank()) {
                showToast(ToastKind.ERROR, t("toastRestoreErr"))
                return@launch
            }
            val ok = repo.restoreBackupJson(json)
            showToast(
                if (ok) ToastKind.SUCCESS else ToastKind.ERROR,
                t(if (ok) "toastRestoreOk" else "toastRestoreErr")
            )
        }
    }

    fun downloadReceiptToUri(uri: Uri, format: DownloadFormat) {
        val tx = uiState.value.currentReceiptTx ?: return
        val profile = uiState.value.profile
        viewModelScope.launch {
            val ok = when (format) {
                DownloadFormat.PNG -> ReceiptRenderer.savePngToUri(getApplication(), uri, tx, profile)
                DownloadFormat.PDF -> ReceiptRenderer.savePdfToUri(getApplication(), uri, tx, profile)
            }
            _local.update { it.copy(showDownloadFmtModal = false) }
            showToast(
                if (ok) ToastKind.SUCCESS else ToastKind.ERROR,
                t(if (ok) {
                    if (format == DownloadFormat.PNG) "toastDlPngOk" else "toastDlPdfOk"
                } else "toastDlErr")
            )
        }
    }
}
