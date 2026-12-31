package com.example.util

import com.example.data.BankBrand
import com.example.data.CurrencyMeta
import com.example.data.StoreProfile
import com.example.data.TransactionRecord
import com.hafidznoor.idnfinlogos.IdnFinLogos
import com.hafidznoor.idnfinlogos.LogoMeta
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.roundToLong
import kotlin.random.Random

object Formatters {
    val CURRENCIES: Map<String, CurrencyMeta> = linkedMapOf(
        "IDR" to CurrencyMeta("IDR", "Rp", 0, 1.0, 50000.0, listOf(10000, 20000, 50000, 100000)),
        "USD" to CurrencyMeta("USD", "$", 2, 16000.0, 50000.0, listOf(10, 20, 50, 100)),
        "SGD" to CurrencyMeta("SGD", "S$", 2, 12000.0, 50000.0, listOf(10, 20, 50, 100)),
        "MYR" to CurrencyMeta("MYR", "RM", 2, 3600.0, 50000.0, listOf(10, 20, 50, 100)),
        "EUR" to CurrencyMeta("EUR", "€", 2, 17200.0, 50000.0, listOf(10, 20, 50, 100))
    )

    val BANKS: List<BankBrand> = listOf(
        BankBrand("BCA", "BCA (Bank Central Asia)", "BCA", 0xFF0060AF, logoSlug = "bca"),
        BankBrand("BRI", "BRI (Bank Rakyat Indonesia)", "BRI", 0xFF00529C, logoSlug = "bri"),
        BankBrand("Mandiri", "Bank Mandiri", "MDR", 0xFF003D79, logoSlug = "mandiri"),
        BankBrand("BNI", "BNI (Bank Negara Indonesia)", "BNI", 0xFFF15A22, logoSlug = "bni"),
        BankBrand("BSI", "BSI (Bank Syariah Indonesia)", "BSI", 0xFF00A39D, logoSlug = "bsi"),
        BankBrand("CIMB Niaga", "CIMB Niaga", "CIMB", 0xFF790008, logoSlug = "cimb-niaga"),
        BankBrand("Permata", "Bank Permata", "PRM", 0xFF008C45, logoSlug = "permata"),
        BankBrand("Danamon", "Bank Danamon", "DNM", 0xFFF58220, logoSlug = "danamon"),
        BankBrand("BTN", "BTN (Bank Tabungan Negara)", "BTN", 0xFF004990, logoSlug = "btn"),
        BankBrand("Mega", "Bank Mega", "MEGA", 0xFFE31E24, logoSlug = "mega"),
        BankBrand("OCBC NISP", "OCBC NISP", "OCBC", 0xFFED1C24, logoSlug = "ocbc-nisp"),
        BankBrand("Panin", "Panin Bank", "PNN", 0xFF0054A6, logoSlug = "paninbank"),
        BankBrand("BTPN", "BTPN / Jenius", "BTPN", 0xFF00AEEF, logoSlug = "btpn"),
        BankBrand("SeaBank", "SeaBank", "SEA", 0xFFEE4D2D, logoSlug = "seabank"),
        BankBrand("Bank Jago", "Bank Jago", "JAGO", 0xFFF9A825, logoSlug = "jago"),
        BankBrand("Blu BCA", "Blu by BCA Digital", "BLU", 0xFF0095DA, logoSlug = "blu-bca"),
        BankBrand("Allo Bank", "Allo Bank", "ALLO", 0xFF0F62FE, logoSlug = "allo"),
        BankBrand("Neobank", "Bank Neo Commerce (BNC)", "BNC", 0xFFFFCB05, darkText = true, logoSlug = "neobank"),
        BankBrand("Maybank", "Maybank Indonesia", "MBB", 0xFFFFC600, darkText = true, logoSlug = "maybank"),
        BankBrand("Sinarmas", "Bank Sinarmas", "BSM", 0xFFD71920, logoSlug = "sinarmas"),
        BankBrand("Bank Jatim", "Bank Jatim", "BJTM", 0xFFD9261C, logoSlug = "bank-bpd-jatim"),
        BankBrand("Bank Jateng", "Bank Jateng", "BJTG", 0xFF00468C, logoSlug = "bank-bpd-jateng"),
        BankBrand("BJB", "Bank BJB", "BJB", 0xFF00549F, logoSlug = "bank-bjb"),
        BankBrand("Bank DKI", "Bank DKI (Bank Jakarta)", "DKI", 0xFFE31E24, logoSlug = "bank-jakarta"),
        BankBrand("Lainnya", "Bank Lainnya", "BANK", 0xFF0284C7, logoSlug = "")
    )

    fun bankBrandFor(name: String): BankBrand {
        val trimmed = name.trim()
        return BANKS.firstOrNull {
            it.name.equals(trimmed, ignoreCase = true) ||
                it.displayName.equals(trimmed, ignoreCase = true) ||
                (it.logoSlug.isNotBlank() && it.logoSlug.equals(trimmed, ignoreCase = true))
        } ?: BankBrand(
            name = trimmed.ifBlank { "BANK" },
            displayName = trimmed.ifBlank { "Transfer Bank" },
            badgeLabel = trimmed.ifBlank { "BANK" }.take(4).uppercase(),
            colorHex = 0xFF0284C7
        )
    }

    fun resolveBankLogoMeta(nameOrSlug: String): LogoMeta? {
        val q = nameOrSlug.trim()
        if (q.isEmpty() || q.equals("Lainnya", ignoreCase = true)) return null
        val brand = BANKS.firstOrNull {
            it.name.equals(q, ignoreCase = true) ||
                it.displayName.equals(q, ignoreCase = true) ||
                (it.logoSlug.isNotBlank() && it.logoSlug.equals(q, ignoreCase = true))
        }
        if (brand != null && brand.logoSlug.isNotBlank()) {
            IdnFinLogos.get(brand.logoSlug)?.let { return it }
        }
        IdnFinLogos.get(q.lowercase(Locale.US))?.let { return it }
        return IdnFinLogos.search(q).firstOrNull()
    }

    fun currencyMeta(code: String): CurrencyMeta = CURRENCIES[code] ?: CURRENCIES.getValue("IDR")

    private fun localeFor(code: String): Locale = when (code) {
        "USD" -> Locale.US
        "SGD" -> Locale("en", "SG")
        "MYR" -> Locale("ms", "MY")
        "EUR" -> Locale.GERMANY
        else -> Locale("id", "ID")
    }

    fun roundMoney(value: Double, currencyCode: String): Double {
        if (!value.isFinite()) return 0.0
        val meta = currencyMeta(currencyCode)
        val factor = 10.0.pow(meta.decimals)
        return round(value * factor) / factor
    }

    fun formatMoney(valueIdr: Double, currencyCode: String): String {
        val meta = currencyMeta(currencyCode)
        val converted = if (valueIdr.isFinite()) valueIdr / meta.idrRate else 0.0
        val rounded = roundMoney(converted, currencyCode)
        return if (meta.code == "IDR") {
            val nf = NumberFormat.getNumberInstance(Locale("id", "ID")).apply {
                maximumFractionDigits = 0
                minimumFractionDigits = 0
            }
            val sign = if (rounded < 0) "-" else ""
            "${sign}Rp ${nf.format(kotlin.math.abs(rounded).roundToLong())}"
        } else {
            val nf = NumberFormat.getNumberInstance(localeFor(meta.code)).apply {
                minimumFractionDigits = meta.decimals
                maximumFractionDigits = meta.decimals
            }
            val sign = if (rounded < 0) "-" else ""
            "${sign}${meta.symbol}${nf.format(kotlin.math.abs(rounded))}"
        }
    }

    fun formatReceiptMoney(valueIdr: Double, currencyCode: String): String {
        val meta = currencyMeta(currencyCode)
        return if (meta.code == "IDR") {
            val nf = NumberFormat.getNumberInstance(Locale("id", "ID")).apply {
                maximumFractionDigits = 0
            }
            "RP. ${nf.format(kotlin.math.abs(valueIdr).roundToLong())},-"
        } else {
            formatMoney(valueIdr, currencyCode)
        }
    }

    fun formatIdrPlain(valueIdr: Double): String {
        val nf = NumberFormat.getNumberInstance(Locale("id", "ID")).apply { maximumFractionDigits = 0 }
        return "Rp ${nf.format(valueIdr.roundToLong())}"
    }

    fun formatDateTime(millis: Long): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.US)
        return sdf.format(Date(millis))
    }

    fun formatDayMonth(millis: Long): String {
        val sdf = SimpleDateFormat("dd/MM", Locale.US)
        return sdf.format(Date(millis))
    }

    fun formatHour(millis: Long): String {
        val sdf = SimpleDateFormat("HH:00", Locale.US)
        return sdf.format(Date(millis))
    }

    fun formatInputNumber(value: Double): String {
        if (value == 0.0) return ""
        return if (value % 1.0 == 0.0) value.roundToLong().toString() else value.toString()
    }

    fun genId(prefix: String): String =
        "${prefix}_${System.currentTimeMillis().toString(36)}_${UUID.randomUUID().toString().take(5)}"

    fun genInvoiceNo(): String {
        val sdf = SimpleDateFormat("yyMMdd", Locale.US)
        val ss = SimpleDateFormat("ss", Locale.US)
        val now = Date()
        val rand = Random.nextInt(1000, 9999)
        return "${sdf.format(now)}$rand${ss.format(now)}"
    }

    fun sanitizeCode39(text: String): String {
        val clean = text.uppercase(Locale.US).replace(Regex("[^0-9A-Z\\-. ]"), "").trim()
        return clean.ifBlank { "000000" }.take(18)
    }

    fun receiptMethodLabel(tx: TransactionRecord, profile: StoreProfile): String {
        val method = tx.method.trim()
        return when {
            method.equals("Transfer", ignoreCase = true) && profile.bankInfo.bank.isNotBlank() ->
                profile.bankInfo.bank.trim()
            method.isBlank() -> "Cash"
            else -> method
        }
    }
}
