package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CodeMode
import com.example.data.StoreProfile
import com.example.data.TransactionItem
import com.example.data.TransactionRecord
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.ReceiptInk
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate500
import com.example.util.Formatters
import com.example.util.I18n
import com.example.util.ImageUtils
import com.example.util.QrisUtils

fun sampleReceiptTx(profile: StoreProfile): TransactionRecord = TransactionRecord(
    id = "sample",
    invoiceNo = "XXXXXXXXX",
    createdAtIso = "",
    createdAtMillis = System.currentTimeMillis(),
    cashier = profile.cashierName.ifBlank { "Admin" },
    customer = "",
    method = "Cash",
    items = listOf(
        TransactionItem(
            productId = "p1",
            sku = "XXXXXX",
            name = "XXXXXXXXXXXXXX",
            price = 0.0,
            cost = 0.0,
            qty = 1
        )
    ),
    subtotal = 0.0,
    discount = 0.0,
    total = 0.0,
    costTotal = 0.0,
    paid = 0.0,
    change = 0.0
)

@Composable
fun ReceiptSheet(
    tx: TransactionRecord,
    profile: StoreProfile,
    modifier: Modifier = Modifier
) {
    val is80 = profile.paperWidth == "80"
    val isSample = tx.id == "sample"
    val maxSheetW = if (is80) 344.dp else 268.dp
    val padH = if (is80) 15.dp else 12.dp
    val padV = if (is80) 16.dp else 14.dp
    val bodySp = if (is80) 11.5.sp else 11.sp
    val smallSp = if (is80) 10.sp else 9.5.sp
    val t: (String) -> String = { k -> I18n.t(profile.lang, k) }

    val curMeta = Formatters.currencyMeta(profile.currency)
    val samplePrice = if (curMeta.code == "IDR") "RP. XX.XXX,-" else "${curMeta.symbol} XX.XXX"
    val sampleChange = if (curMeta.code == "IDR") "RP. X,-" else "${curMeta.symbol} X"

    val storeTitle = profile.storeName.trim().uppercase().ifEmpty {
        if (isSample) t("rcStoreFallback") else ""
    }
    val addrLines = listOf(profile.address.trim(), profile.phone.trim()).filter { it.isNotEmpty() }

    val logoBitmap: Bitmap? = remember(profile.logoPath, profile.showLogo) {
        if (profile.showLogo && profile.hasLogo) ImageUtils.loadBitmap(profile.logoPath) else null
    }
    val qrBitmap: Bitmap? = remember(profile.codeMode, tx.invoiceNo) {
        if (profile.codeMode == CodeMode.QR) QrisUtils.generateQrBitmap(tx.invoiceNo, 280) else null
    }
    val barcodeBitmap: Bitmap? = remember(profile.codeMode, tx.invoiceNo) {
        if (profile.codeMode == CodeMode.BARCODE) QrisUtils.generateCode39Bitmap(tx.invoiceNo, 480, 76) else null
    }

    val grayscaleFilter = remember {
        ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
    }

    Box(
        modifier = modifier
            .widthIn(max = maxSheetW)
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(12.dp),
                ambientColor = ReceiptInk.copy(alpha = 0.14f),
                spotColor = ReceiptInk.copy(alpha = 0.14f)
            )
            .background(PureWhite, RoundedCornerShape(12.dp))
            .border(1.dp, Slate300, RoundedCornerShape(12.dp))
            .padding(horizontal = padH, vertical = padV)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Store Logo
            if (logoBitmap != null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        bitmap = logoBitmap.asImageBitmap(),
                        contentDescription = "Store Logo",
                        contentScale = ContentScale.Fit,
                        colorFilter = if (profile.logoGrayscale) grayscaleFilter else null,
                        modifier = Modifier.heightIn(max = profile.logoSize.dp)
                    )
                }
            }

            // Store header
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                if (storeTitle.isNotEmpty()) {
                    Text(
                        text = storeTitle,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp,
                        color = ReceiptInk,
                        textAlign = TextAlign.Center
                    )
                }
                addrLines.forEach { line ->
                    Text(
                        text = line,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = smallSp,
                        color = ReceiptInk.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center,
                        lineHeight = 13.sp
                    )
                }
                if (profile.showHeaderNote && profile.headerNote.isNotBlank()) {
                    Text(
                        text = profile.headerNote.trim(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = smallSp,
                        color = ReceiptInk.copy(alpha = 0.88f),
                        textAlign = TextAlign.Center,
                        lineHeight = 13.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            DashedDivider()

            Text(
                text = t("rcHeading"),
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 10.5.sp,
                color = ReceiptInk,
                letterSpacing = 0.8.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            // Meta rows
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                if (profile.showSku) {
                    ReceiptPairRow(t("rcNoResi"), "#${tx.invoiceNo}", smallSp, bold = true)
                }
                ReceiptPairRow(t("rcDate"), Formatters.formatDateTime(tx.createdAtMillis), smallSp)
                ReceiptPairRow(t("rcCashier"), tx.cashier.ifBlank { profile.cashierName }, smallSp)
                if (tx.customer.isNotBlank()) {
                    ReceiptPairRow(t("rcCustomer"), tx.customer, smallSp)
                }
                ReceiptPairRow(t("rcMethod"), Formatters.receiptMethodLabel(tx, profile), smallSp)
            }

            DashedDivider()

            // Line items
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                tx.items.forEach { item ->
                    val skuTag = if (profile.showSku && item.sku.isNotBlank()) {
                        "[${if (isSample) "XXXXXX" else item.sku}] "
                    } else ""
                    val gross = item.price * item.qty
                    val disc = if (!isSample) item.discount.coerceIn(0.0, gross) else 0.0
                    val unitTxt = if (isSample) samplePrice else Formatters.formatReceiptMoney(item.price, profile.currency)
                    val totalTxt = if (isSample) samplePrice else Formatters.formatReceiptMoney(gross, profile.currency)
                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        Text(
                            text = skuTag + if (isSample) "XXXXXXXXXXXXXX" else item.name,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = bodySp,
                            color = ReceiptInk,
                            lineHeight = 14.sp
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${item.qty} × $unitTxt",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = smallSp,
                                color = ReceiptInk.copy(alpha = 0.85f)
                            )
                            Text(
                                text = totalTxt,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = smallSp,
                                color = ReceiptInk
                            )
                        }
                        if (disc > 0.0) {
                            ReceiptPairRow(
                                label = t("rcDiscount"),
                                value = "-${Formatters.formatReceiptMoney(disc, profile.currency)}",
                                fontSize = 9.5.sp
                            )
                        }
                    }
                }
            }

            DashedDivider()

            // Totals
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                if (!isSample && tx.discount > 0.0) {
                    ReceiptPairRow(t("rcSubtotal"), Formatters.formatReceiptMoney(tx.subtotal, profile.currency), bodySp)
                    ReceiptPairRow(t("rcDiscount"), "-${Formatters.formatReceiptMoney(tx.discount, profile.currency)}", bodySp)
                }
                ReceiptPairRow(
                    label = t("rcTotal"),
                    value = if (isSample) samplePrice else Formatters.formatReceiptMoney(tx.total, profile.currency),
                    fontSize = 12.sp,
                    bold = true
                )
                ReceiptPairRow(
                    label = t("rcPay"),
                    value = if (isSample) samplePrice else Formatters.formatReceiptMoney(tx.paid, profile.currency),
                    fontSize = 10.5.sp
                )
                ReceiptPairRow(
                    label = t("rcChange"),
                    value = if (isSample) sampleChange else Formatters.formatReceiptMoney(tx.change, profile.currency),
                    fontSize = 10.5.sp
                )
                Spacer(Modifier.height(2.dp))
                ReceiptPairRow(t("rcStatus"), t("rcStatusOk"), smallSp, bold = true)
            }

            // Optional Barcode / QR
            if (barcodeBitmap != null || qrBitmap != null) {
                DashedDivider()
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (barcodeBitmap != null) {
                        Image(
                            bitmap = barcodeBitmap.asImageBitmap(),
                            contentDescription = "Barcode",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(38.dp)
                                .padding(horizontal = 8.dp)
                        )
                    } else if (qrBitmap != null) {
                        Image(
                            bitmap = qrBitmap.asImageBitmap(),
                            contentDescription = "QR Code",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(88.dp)
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = tx.invoiceNo,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 9.sp,
                        letterSpacing = 1.5.sp,
                        color = ReceiptInk.copy(alpha = 0.7f)
                    )
                }
            }

            if (profile.showFooterNote && profile.footerNote.isNotBlank()) {
                Text(
                    text = profile.footerNote.trim(),
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = smallSp,
                    color = ReceiptInk.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                    lineHeight = 13.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                )
            }

            if (profile.autoCut) {
                Spacer(Modifier.height(8.dp))
                DashedDivider()
                Text(
                    text = "✂ - - - ${t("rcAutoCut")} - - -",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 9.sp,
                    letterSpacing = 1.2.sp,
                    color = Slate500,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun DashedDivider() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .height(1.dp)
    ) {
        drawLine(
            color = Slate400,
            start = Offset(0f, 0f),
            end = Offset(size.width, 0f),
            strokeWidth = 2f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
        )
    }
}

@Composable
private fun ReceiptPairRow(
    label: String,
    value: String,
    fontSize: androidx.compose.ui.unit.TextUnit,
    bold: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            fontSize = fontSize,
            color = ReceiptInk.copy(alpha = if (bold) 1f else 0.85f),
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            fontSize = fontSize,
            color = ReceiptInk,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f, fill = false)
        )
    }
}
