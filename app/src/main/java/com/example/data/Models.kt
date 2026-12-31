package com.example.data

enum class AppTab(val route: String) {
    HISTORY("history"),
    PRODUCTS("products"),
    POS("pos"),
    REPORTS("reports"),
    PROFILE("profile")
}

enum class AppLanguage(val code: String) {
    ID("id"),
    EN("en");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            if (code.equals("en", ignoreCase = true)) EN else ID
    }
}

enum class CodeMode(val value: String) {
    NONE("none"),
    BARCODE("barcode"),
    QR("qr");

    companion object {
        fun fromValue(value: String?): CodeMode =
            entries.firstOrNull { it.value.equals(value, ignoreCase = true) } ?: NONE
    }
}

enum class ReportPeriod(val key: String) {
    TODAY("today"),
    DAYS_7("7d"),
    DAYS_30("30d"),
    ALL("all")
}

enum class ToastKind {
    SUCCESS, WARNING, ERROR, INFO
}

data class ToastMessage(
    val id: Long,
    val kind: ToastKind,
    val message: String
)

data class CurrencyMeta(
    val code: String,
    val symbol: String,
    val decimals: Int,
    val idrRate: Double,
    val sampleIdr: Double,
    val presets: List<Int>
)

data class BankBrand(
    val name: String,
    val displayName: String,
    val badgeLabel: String,
    val colorHex: Long,
    val darkText: Boolean = false,
    val logoSlug: String = ""
)

data class Product(
    val id: String,
    val name: String,
    val sku: String = "",
    val category: String = "",
    val cost: Double = 0.0,
    val price: Double = 0.0,
    val unlimited: Boolean = true,
    val stock: Int = 0,
    val photoPath: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

data class CartItem(
    val productId: String,
    val sku: String,
    val name: String,
    val price: Double,
    val cost: Double,
    val qty: Int,
    val discount: Double = 0.0
) {
    val lineGross: Double get() = price * qty
    val clampedDiscount: Double get() = discount.coerceIn(0.0, lineGross)
    val lineNet: Double get() = (lineGross - clampedDiscount).coerceAtLeast(0.0)
}

data class TransactionItem(
    val productId: String,
    val sku: String,
    val name: String,
    val price: Double,
    val cost: Double,
    val qty: Int,
    val discount: Double = 0.0
)

data class TransactionRecord(
    val id: String,
    val invoiceNo: String,
    val createdAtIso: String,
    val createdAtMillis: Long,
    val cashier: String,
    val customer: String,
    val method: String,
    val items: List<TransactionItem>,
    val subtotal: Double,
    val discount: Double,
    val total: Double,
    val costTotal: Double,
    val paid: Double,
    val change: Double
) {
    val totalQty: Int get() = items.sumOf { it.qty }
}

data class PaymentMethodsConfig(
    val cash: Boolean = true,
    val qris: Boolean = false,
    val transfer: Boolean = false,
    val debit: Boolean = false
) {
    fun enabledKeys(hasQrisPayload: Boolean): List<String> {
        val list = mutableListOf<String>()
        if (cash) list.add("Cash")
        if (qris && hasQrisPayload) list.add("QRIS")
        if (transfer) list.add("Transfer")
        if (debit) list.add("Debit")
        if (list.isEmpty()) list.add("Cash")
        return list
    }
}

data class BankInfo(
    val bank: String = "",
    val accountNo: String = "",
    val holder: String = ""
)

data class StoreProfile(
    val storeName: String = "",
    val address: String = "",
    val phone: String = "",
    val cashierName: String = "Admin",
    val lang: AppLanguage = AppLanguage.ID,
    val currency: String = "IDR",
    val paperWidth: String = "58",
    val showSku: Boolean = false,
    val logoPath: String = "",
    val logoOriginalPath: String = "",
    val logoBgRemoved: Boolean = false,
    val showLogo: Boolean = false,
    val logoSize: Int = 56,
    val logoGrayscale: Boolean = true,
    val codeMode: CodeMode = CodeMode.NONE,
    val showHeaderNote: Boolean = false,
    val headerNote: String = "",
    val showFooterNote: Boolean = false,
    val footerNote: String = "",
    val autoCut: Boolean = false,
    val paymentMethods: PaymentMethodsConfig = PaymentMethodsConfig(),
    val qrisPayload: String = "",
    val qrisMerchantName: String = "",
    val qrisMerchantCity: String = "",
    val qrisNmid: String = "",
    val qrisDynamicEnabled: Boolean = true,
    val bankInfo: BankInfo = BankInfo()
) {
    val hasQris: Boolean get() = qrisPayload.isNotBlank()
    val hasLogo: Boolean get() = logoPath.isNotBlank()
    val enabledPaymentMethods: List<String> get() = paymentMethods.enabledKeys(hasQris)
}

data class CartTotals(
    val subtotal: Double,
    val discount: Double,
    val total: Double,
    val paidRaw: Double,
    val effectivePaid: Double,
    val change: Double,
    val itemCount: Int
)

enum class ScannerTarget {
    POS, SKU
}

enum class DownloadFormat {
    PNG, PDF
}

object PaymentMethodLabels {
    const val CASH = "Cash"
    const val QRIS = "QRIS"
    const val TRANSFER = "Transfer"
    const val DEBIT = "Debit"

    fun display(method: String): String = when (method) {
        CASH -> "Cash / Tunai"
        QRIS -> "QRIS"
        TRANSFER -> "Transfer"
        DEBIT -> "Debit / Kartu"
        else -> method
    }
}
