package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import com.example.ui.icons.PhosphorPack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.DownloadFormat
import com.example.data.Product
import com.example.data.StoreProfile
import com.example.data.TransactionRecord
import com.example.ui.screens.CartPanelContent
import com.example.ui.screens.PaperWidthToggle
import com.example.ui.theme.Amber600
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo700
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.Sky50
import com.example.ui.theme.Sky600
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate50
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.ui.viewmodel.KasirUiState
import com.example.ui.viewmodel.KasirViewModel
import com.example.util.Formatters
import com.example.util.ImageUtils
import com.example.util.QrisUtils
import com.hafidznoor.idnfinlogos.IdnFinLogos
import kotlinx.coroutines.delay

@Composable
fun ProductFormDialog(
    state: KasirUiState,
    editingProduct: Product?,
    pendingPhotoPath: String,
    scannedSku: String?,
    onConsumeScannedSku: () -> Unit,
    onOpenPhotoSource: () -> Unit,
    onRemovePhoto: () -> Unit,
    onScanSku: () -> Unit,
    onSave: (
        id: String?,
        name: String,
        sku: String,
        category: String,
        cost: String,
        price: String,
        stock: String,
        unlimited: Boolean
    ) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember(editingProduct) { mutableStateOf(editingProduct?.name.orEmpty()) }
    var sku by remember(editingProduct) { mutableStateOf(editingProduct?.sku.orEmpty()) }
    var category by remember(editingProduct) { mutableStateOf(editingProduct?.category.orEmpty()) }
    var cost by remember(editingProduct) {
        mutableStateOf(
            if (editingProduct != null && editingProduct.cost > 0.0) {
                Formatters.formatInputNumber(editingProduct.cost)
            } else ""
        )
    }
    var price by remember(editingProduct) {
        mutableStateOf(
            if (editingProduct != null) Formatters.formatInputNumber(editingProduct.price) else ""
        )
    }
    var unlimited by remember(editingProduct) { mutableStateOf(editingProduct?.unlimited ?: true) }
    var stock by remember(editingProduct) {
        mutableStateOf(
            if (editingProduct != null && !editingProduct.unlimited) editingProduct.stock.toString() else ""
        )
    }

    LaunchedEffect(scannedSku) {
        if (!scannedSku.isNullOrBlank()) {
            sku = scannedSku
            onConsumeScannedSku()
        }
    }

    val photoBmp = remember(pendingPhotoPath) {
        if (pendingPhotoPath.isNotBlank()) ImageUtils.loadBitmap(pendingPhotoPath) else null
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = PureWhite,
        unfocusedContainerColor = Indigo50.copy(alpha = 0.45f),
        focusedBorderColor = Indigo500,
        unfocusedBorderColor = Indigo200
    )

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            color = PureWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = state.t(if (editingProduct != null) "modalEditProdTitle" else "modalAddProdTitle"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Slate900
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(PhosphorPack.Bold.X, contentDescription = "Close", tint = Slate500, modifier = Modifier.size(20.dp))
                    }
                }

                // Name + Photo button
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(state.t("pfNameLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = { Text(state.t("pfNamePh"), fontSize = 13.sp, color = Slate400) },
                        singleLine = true,
                        trailingIcon = {
                            IconButton(onClick = onOpenPhotoSource) {
                                Icon(PhosphorPack.Regular.Camera, contentDescription = state.t("photoTitle"), tint = Indigo600, modifier = Modifier.size(20.dp))
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("pf_name_input")
                    )
                    if (photoBmp != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Slate50,
                            border = BorderStroke(1.dp, Slate200)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        bitmap = photoBmp.asImageBitmap(),
                                        contentDescription = "Product Photo",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                    )
                                    Spacer(Modifier.width(10.dp))
                                    Text(state.t("photoReady"), fontSize = 11.5.sp, fontWeight = FontWeight.Medium, color = Slate600)
                                }
                                IconButton(onClick = onRemovePhoto) {
                                    Icon(PhosphorPack.Light.Trash, contentDescription = "Remove Photo", tint = Rose600, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }

                // SKU + Category
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(state.t("pfSkuLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                        OutlinedTextField(
                            value = sku,
                            onValueChange = { sku = it.uppercase() },
                            placeholder = { Text(state.t("pfSkuPh"), fontSize = 12.sp, color = Slate400) },
                            singleLine = true,
                            trailingIcon = {
                                IconButton(onClick = onScanSku) {
                                    Icon(PhosphorPack.Regular.Barcode, contentDescription = state.t("btnScanBarcode"), tint = Indigo600, modifier = Modifier.size(20.dp))
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(state.t("pfCatLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                        OutlinedTextField(
                            value = category,
                            onValueChange = { category = it },
                            placeholder = { Text(state.t("pfCatPh"), fontSize = 12.sp, color = Slate400) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                // Cost + Price
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(state.t("pfCostLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                        OutlinedTextField(
                            value = cost,
                            onValueChange = { cost = it },
                            placeholder = { Text(state.t("pfCostPh"), fontSize = 12.sp, color = Slate400) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(state.t("pfPriceLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                        OutlinedTextField(
                            value = price,
                            onValueChange = { price = it },
                            placeholder = { Text(state.t("pfPricePh"), fontSize = 12.sp, color = Slate400) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("pf_price_input")
                        )
                    }
                }

                // Stock + Unlimited checkbox
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(state.t("pfStockLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                        OutlinedTextField(
                            value = stock,
                            onValueChange = { stock = it },
                            enabled = !unlimited,
                            placeholder = { Text(state.t("pfStockPh"), fontSize = 12.sp, color = Slate400) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                unlimited = !unlimited
                                if (unlimited) stock = ""
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = Slate50,
                        border = BorderStroke(1.dp, Slate200)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        ) {
                            Checkbox(
                                checked = unlimited,
                                onCheckedChange = {
                                    unlimited = it
                                    if (it) stock = ""
                                },
                                colors = CheckboxDefaults.colors(checkedColor = Indigo600)
                            )
                            Text(
                                text = state.t("pfUnlimitedLabel"),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Slate700,
                                maxLines = 1
                            )
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Slate100, contentColor = Slate700),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text(state.t("btnCancel"), fontWeight = FontWeight.SemiBold)
                    }
                    Button(
                        onClick = { onSave(editingProduct?.id, name, sku, category, cost, price, stock, unlimited) },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("btn_save_product")
                    ) {
                        Text(state.t("btnSave"), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun MobileCartDialog(
    state: KasirUiState,
    vm: KasirViewModel,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .heightIn(max = 680.dp),
            shape = RoundedCornerShape(24.dp),
            color = PureWhite
        ) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                CartPanelContent(
                    state = state,
                    vm = vm,
                    showCloseButton = true,
                    onClose = onDismiss
                )
            }
        }
    }
}

@Composable
fun ReceiptModalDialog(
    tx: TransactionRecord,
    profile: StoreProfile,
    onPaperWidthChange: (String) -> Unit,
    onPrint: () -> Unit,
    onOpenDownload: () -> Unit,
    onDismiss: () -> Unit
) {
    val t: (String) -> String = { k -> com.example.util.I18n.t(profile.lang, k) }
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp)
                .heightIn(max = 740.dp),
            shape = RoundedCornerShape(24.dp),
            color = PureWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Icon(PhosphorPack.Duotone.Receipt, contentDescription = null, tint = Indigo600, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(t("rcModalTitle"), fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Slate900, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    PaperWidthToggle(paperWidth = profile.paperWidth, onSelect = onPaperWidthChange)
                }

                Box(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .fillMaxWidth()
                        .background(Indigo100.copy(alpha = 0.65f), RoundedCornerShape(16.dp))
                        .border(1.dp, Indigo200, RoundedCornerShape(16.dp))
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    ReceiptSheet(tx = tx, profile = profile)
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onPrint,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Icon(PhosphorPack.Bold.Printer, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(t("btnPrintReceipt"), fontWeight = FontWeight.Bold, fontSize = 11.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    Button(
                        onClick = onOpenDownload,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Emerald600, contentColor = PureWhite),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Icon(PhosphorPack.Bold.DownloadSimple, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(t("btnDownloadReceipt"), fontWeight = FontWeight.Bold, fontSize = 11.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
                Button(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Slate100, contentColor = Slate700),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                ) {
                    Text(t("btnClose"), fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun DownloadFormatDialog(
    title: String,
    desc: String,
    cancelLabel: String,
    onSelect: (DownloadFormat) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(24.dp), color = PureWhite) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Slate900)
                Text(desc, fontSize = 12.sp, color = Slate500)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(84.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelect(DownloadFormat.PNG) },
                        shape = RoundedCornerShape(16.dp),
                        color = Indigo50,
                        border = BorderStroke(1.dp, Indigo200)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(PhosphorPack.Fill.Image, contentDescription = "PNG", tint = Indigo700, modifier = Modifier.size(28.dp))
                            Spacer(Modifier.height(4.dp))
                            Text("PNG", color = Indigo700, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        }
                    }
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(84.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelect(DownloadFormat.PDF) },
                        shape = RoundedCornerShape(16.dp),
                        color = Rose50,
                        border = BorderStroke(1.dp, Rose200)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(PhosphorPack.Fill.FilePdf, contentDescription = "PDF", tint = Rose600, modifier = Modifier.size(28.dp))
                            Spacer(Modifier.height(4.dp))
                            Text("PDF", color = Rose600, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        }
                    }
                }
                Button(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Slate100, contentColor = Slate700),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                ) {
                    Text(cancelLabel, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun QrisPaymentDialog(
    payload: String,
    totalIdr: Double,
    isDynamic: Boolean,
    profile: StoreProfile,
    onConfirmPaid: () -> Unit,
    onDismiss: () -> Unit
) {
    val t: (String) -> String = { k -> com.example.util.I18n.t(profile.lang, k) }
    val qrBitmap = remember(payload) { QrisUtils.generateQrBitmap(payload, 512) }
    var remainingSec by remember(payload) { mutableIntStateOf(45) }

    LaunchedEffect(payload) {
        while (remainingSec > 0) {
            delay(1_000L)
            remainingSec -= 1
        }
        onConfirmPaid()
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(24.dp), color = PureWhite) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(Indigo50, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(PhosphorPack.Duotone.QrCode, contentDescription = null, tint = Indigo600, modifier = Modifier.size(18.dp))
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(t("qrisTitle"), fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Slate900)
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(PhosphorPack.Bold.X, contentDescription = "Close", tint = Slate500, modifier = Modifier.size(20.dp))
                    }
                }
                HorizontalDivider(color = Slate100)

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val qrisMeta = remember { IdnFinLogos.get("qris") }
                            if (qrisMeta != null) {
                                FinLogoSvg(
                                    logoMeta = qrisMeta,
                                    contentDescription = "QRIS",
                                    modifier = Modifier.size(width = 64.dp, height = 28.dp),
                                    padding = 3.dp,
                                    cornerRadius = 6.dp
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .background(Rose600, RoundedCornerShape(5.dp))
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text("QRIS", color = PureWhite, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .background(if (isDynamic) Emerald50 else Slate100, CircleShape)
                                    .border(1.dp, if (isDynamic) Emerald200 else Slate200, CircleShape)
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = t(if (isDynamic) "qrisDynamicBadge" else "qrisStaticBadge"),
                                    color = if (isDynamic) Emerald700 else Slate600,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        HorizontalDivider(color = Slate200)
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = profile.qrisMerchantName.ifBlank { profile.storeName.ifBlank { "MERCHANT QRIS" } },
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp,
                                color = Slate900,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = profile.qrisMerchantCity.ifBlank { "INDONESIA" },
                                fontSize = 10.5.sp,
                                color = Slate500
                            )
                        }
                        if (qrBitmap != null) {
                            Image(
                                bitmap = qrBitmap.asImageBitmap(),
                                contentDescription = "QRIS Code",
                                modifier = Modifier.size(196.dp)
                            )
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Indigo50,
                    border = BorderStroke(1.dp, Indigo200),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(t("qrisTotalLabel").uppercase(), color = Indigo600, fontSize = 10.5.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = Formatters.formatMoney(totalIdr, profile.currency),
                            color = Indigo700,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        if (profile.currency != "IDR") {
                            Text(
                                text = "Nominal QRIS (IDR): ${Formatters.formatIdrPlain(totalIdr)}",
                                fontSize = 10.sp,
                                color = Slate500
                            )
                        }
                        Text(
                            text = "Otomatis selesai & cetak struk dalam $remainingSec dtk...",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Emerald700,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }

                Text(t("qrisHint"), fontSize = 11.sp, color = Slate500, textAlign = TextAlign.Center)

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Slate100, contentColor = Slate700),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text(t("btnCancel"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp)
                    }
                    Button(
                        onClick = onConfirmPaid,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text(t("qrisConfirm"), fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun TransferPaymentDialog(
    totalIdr: Double,
    profile: StoreProfile,
    onCopyAccount: (String) -> Unit,
    onConfirmPaid: () -> Unit,
    onDismiss: () -> Unit
) {
    val t: (String) -> String = { k -> com.example.util.I18n.t(profile.lang, k) }
    val bi = profile.bankInfo
    val brand = remember(bi.bank) { Formatters.bankBrandFor(bi.bank) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(24.dp), color = PureWhite) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(Sky50, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(PhosphorPack.Duotone.Bank, contentDescription = null, tint = Sky600, modifier = Modifier.size(18.dp))
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(t("pmTransferTitle"), fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Slate900)
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(PhosphorPack.Bold.X, contentDescription = "Close", tint = Slate500, modifier = Modifier.size(20.dp))
                    }
                }
                HorizontalDivider(color = Slate100)

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BankLogoBadge(
                            bankName = bi.bank,
                            modifier = Modifier.size(width = 160.dp, height = 58.dp),
                            padding = 8.dp,
                            cornerRadius = 14.dp,
                            borderColor = Slate200
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(brand.displayName.ifBlank { t("pmTransferTitle") }, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Slate900, textAlign = TextAlign.Center)
                            Text("a.n. ${bi.holder.ifBlank { "-" }}", fontSize = 11.5.sp, color = Slate500)
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = PureWhite,
                            border = BorderStroke(1.dp, Slate200),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = bi.accountNo.ifBlank { "-" },
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = Slate900,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(Modifier.width(8.dp))
                                Surface(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable {
                                            if (bi.accountNo.isNotBlank()) onCopyAccount(bi.accountNo)
                                        },
                                    shape = RoundedCornerShape(8.dp),
                                    color = Indigo50,
                                    border = BorderStroke(1.dp, Indigo200)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(PhosphorPack.Bold.Copy, contentDescription = t("copyLabel"), tint = Indigo700, modifier = Modifier.size(13.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(t("copyLabel"), color = Indigo700, fontWeight = FontWeight.Bold, fontSize = 11.5.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Indigo50,
                    border = BorderStroke(1.dp, Indigo200),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(t("qrisTotalLabel").uppercase(), color = Indigo600, fontSize = 10.5.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = Formatters.formatMoney(totalIdr, profile.currency),
                            color = Indigo700,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Slate100, contentColor = Slate700),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text(t("btnCancel"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp)
                    }
                    Button(
                        onClick = onConfirmPaid,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text(t("transferConfirm"), fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ConfirmDeleteDialog(
    title: String,
    text: String,
    deleteLabel: String,
    cancelLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(24.dp), color = PureWhite) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .background(Rose50, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(PhosphorPack.Fill.Warning, contentDescription = null, tint = Amber600, modifier = Modifier.size(28.dp))
                }
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Slate900, textAlign = TextAlign.Center)
                Text(text, fontSize = 12.5.sp, color = Slate500, textAlign = TextAlign.Center)
                Spacer(Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Slate100, contentColor = Slate700),
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                    ) {
                        Text(cancelLabel, fontWeight = FontWeight.SemiBold)
                    }
                    Button(
                        onClick = onConfirm,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Rose600, contentColor = PureWhite),
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                    ) {
                        Text(deleteLabel, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
