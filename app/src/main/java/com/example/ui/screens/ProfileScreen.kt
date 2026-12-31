package com.example.ui.screens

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
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppLanguage
import com.example.data.CodeMode
import com.example.ui.components.BankLogoBadge
import com.example.ui.components.BankPickerDialog
import com.example.ui.components.CheckerboardBackground
import com.example.ui.components.FinLogoSvg
import com.example.ui.components.FlagBadge
import com.example.ui.components.IndigoSwitch
import com.example.ui.components.ReceiptSheet
import com.example.ui.components.SectionHeader
import com.example.ui.components.SurfaceCard
import com.example.ui.components.ViewHeader
import com.example.ui.components.sampleReceiptTx
import com.hafidznoor.idnfinlogos.IdnFinLogos
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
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
import com.example.ui.theme.Sky200
import com.example.ui.theme.Sky50
import com.example.ui.theme.Sky600
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate50
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.ui.theme.Violet200
import com.example.ui.theme.Violet50
import com.example.ui.theme.Violet600
import com.example.ui.viewmodel.KasirUiState
import com.example.ui.viewmodel.KasirViewModel
import com.example.util.Formatters
import com.example.util.ImageUtils
import com.example.util.QrisUtils
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    state: KasirUiState,
    vm: KasirViewModel,
    topPadding: PaddingValues,
    onPickQris: () -> Unit,
    onPickLogo: () -> Unit,
    onBackupJson: () -> Unit,
    onRestoreJson: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = state.profile

    var storeName by remember { mutableStateOf(profile.storeName) }
    var address by remember { mutableStateOf(profile.address) }
    var phone by remember { mutableStateOf(profile.phone) }
    var cashierName by remember { mutableStateOf(profile.cashierName) }
    var bankAccount by remember { mutableStateOf(profile.bankInfo.accountNo) }
    var bankHolder by remember { mutableStateOf(profile.bankInfo.holder) }
    var headerNote by remember { mutableStateOf(profile.headerNote) }
    var footerNote by remember { mutableStateOf(profile.footerNote) }
    var logoSizeSlider by remember { mutableFloatStateOf(profile.logoSize.toFloat()) }

    // Sync when JSON restore changes Room data externally
    LaunchedEffect(profile.storeName, profile.address, profile.phone, profile.cashierName) {
        if (storeName != profile.storeName) storeName = profile.storeName
        if (address != profile.address) address = profile.address
        if (phone != profile.phone) phone = profile.phone
        if (cashierName != profile.cashierName) cashierName = profile.cashierName
    }
    LaunchedEffect(profile.bankInfo.accountNo, profile.bankInfo.holder) {
        if (bankAccount != profile.bankInfo.accountNo) bankAccount = profile.bankInfo.accountNo
        if (bankHolder != profile.bankInfo.holder) bankHolder = profile.bankInfo.holder
    }
    LaunchedEffect(profile.headerNote, profile.footerNote, profile.logoSize) {
        if (headerNote != profile.headerNote) headerNote = profile.headerNote
        if (footerNote != profile.footerNote) footerNote = profile.footerNote
        logoSizeSlider = profile.logoSize.toFloat()
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = PureWhite,
        unfocusedContainerColor = Indigo50.copy(alpha = 0.45f),
        focusedBorderColor = Indigo500,
        unfocusedBorderColor = Slate300
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                top = topPadding.calculateTopPadding() + 14.dp,
                start = 14.dp,
                end = 14.dp,
                bottom = 112.dp
            ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        ViewHeader(
            icon = PhosphorPack.Duotone.User,
            title = state.t("profTitle"),
            subtitle = state.t("profSubtitle")
        )

        // 1. Identitas Toko
        SurfaceCard(padding = 16.dp) {
            SectionHeader(
                icon = PhosphorPack.Duotone.Storefront,
                title = state.t("profIdentityTitle"),
                subtitle = state.t("profIdentityDesc")
            )
            Spacer(Modifier.height(12.dp))
            LabeledField(state.t("profNameLabel")) {
                OutlinedTextField(
                    value = storeName,
                    onValueChange = {
                        storeName = it
                        vm.updateIdentityLive(storeName = it)
                    },
                    placeholder = { Text(state.t("profNamePh"), fontSize = 13.sp, color = Slate400) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(10.dp))
            LabeledField(state.t("profAddrLabel")) {
                OutlinedTextField(
                    value = address,
                    onValueChange = {
                        address = it
                        vm.updateIdentityLive(address = it)
                    },
                    placeholder = { Text(state.t("profAddrPh"), fontSize = 13.sp, color = Slate400) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(10.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    LabeledField(state.t("profPhoneLabel")) {
                        OutlinedTextField(
                            value = phone,
                            onValueChange = {
                                phone = it
                                vm.updateIdentityLive(phone = it)
                            },
                            placeholder = { Text(state.t("profPhonePh"), fontSize = 12.sp, color = Slate400, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                Box(modifier = Modifier.weight(1f)) {
                    LabeledField(state.t("profCashierLabel")) {
                        OutlinedTextField(
                            value = cashierName,
                            onValueChange = {
                                cashierName = it
                                vm.updateIdentityLive(cashierName = it)
                            },
                            placeholder = { Text(state.t("profCashierPh"), fontSize = 12.sp, color = Slate400, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = { vm.saveStoreIdentity(storeName, address, phone, cashierName) },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("btn_save_identity")
            ) {
                Icon(PhosphorPack.Bold.FloppyDisk, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(state.t("btnSaveIdentity"), fontWeight = FontWeight.Bold, fontSize = 13.5.sp)
            }
        }

        // 1b. Metode Pembayaran
        SurfaceCard(padding = 16.dp) {
            SectionHeader(
                icon = PhosphorPack.Duotone.CreditCard,
                title = state.t("pmTitle"),
                subtitle = state.t("pmSubtitle"),
                iconBg = Sky50,
                iconBorder = Sky200,
                iconTint = Sky600
            )
            Spacer(Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Cash
                PaymentMethodRow(
                    icon = PhosphorPack.Duotone.Money,
                    iconBg = Emerald50,
                    iconTint = Emerald600,
                    title = "Cash / Tunai",
                    desc = state.t("pmCashDesc"),
                    trailing = {
                        IndigoSwitch(
                            checked = profile.paymentMethods.cash,
                            onCheckedChange = { vm.togglePaymentMethod("Cash", it) }
                        )
                    }
                )

                // QRIS Dinamis (EMVCo)
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(Indigo50, RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(PhosphorPack.Duotone.QrCode, contentDescription = null, tint = Indigo600, modifier = Modifier.size(18.dp))
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(state.t("pmQrisTitle"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                                    Text(
                                        text = if (profile.hasQris) state.t("pmQrisActive") else state.t("pmQrisEmpty"),
                                        fontSize = 10.5.sp,
                                        color = Slate500,
                                        lineHeight = 13.sp
                                    )
                                }
                            }
                            Spacer(Modifier.width(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Button(
                                    onClick = onPickQris,
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                                    modifier = Modifier.height(34.dp)
                                ) {
                                    Icon(PhosphorPack.Light.UploadSimple, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = if (profile.hasQris) state.t("rsLogoReplace") else state.t("btnUploadLogo"),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                if (profile.hasQris) {
                                    Surface(
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .clickable(onClick = vm::removeQris),
                                        shape = RoundedCornerShape(8.dp),
                                        color = Rose50,
                                        border = BorderStroke(1.dp, Rose200)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(PhosphorPack.Light.Trash, contentDescription = "Delete QRIS", tint = Rose600, modifier = Modifier.size(15.dp))
                                        }
                                    }
                                }
                            }
                        }

                        if (profile.hasQris) {
                            val qrBmp = remember(profile.qrisPayload) {
                                QrisUtils.generateQrBitmap(profile.qrisPayload, 220)
                            }
                            HorizontalDivider(color = Slate200)
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = PureWhite,
                                border = BorderStroke(1.dp, Slate200)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(72.dp)
                                            .border(1.dp, Slate200, RoundedCornerShape(8.dp))
                                            .padding(4.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (qrBmp != null) {
                                            Image(
                                                bitmap = qrBmp.asImageBitmap(),
                                                contentDescription = "QRIS Preview",
                                                modifier = Modifier.fillMaxSize()
                                            )
                                        }
                                    }
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            val qrisMeta = remember { IdnFinLogos.get("qris") }
                                            if (qrisMeta != null) {
                                                FinLogoSvg(
                                                    logoMeta = qrisMeta,
                                                    contentDescription = "QRIS",
                                                    modifier = Modifier.size(width = 48.dp, height = 22.dp),
                                                    padding = 2.dp,
                                                    cornerRadius = 4.dp
                                                )
                                            } else {
                                                Box(
                                                    modifier = Modifier
                                                        .background(Rose600, RoundedCornerShape(4.dp))
                                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                                ) {
                                                    Text("QRIS", color = PureWhite, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold)
                                                }
                                            }
                                            Box(
                                                modifier = Modifier
                                                    .background(if (profile.qrisDynamicEnabled) Emerald50 else Slate100, RoundedCornerShape(4.dp))
                                                    .border(1.dp, if (profile.qrisDynamicEnabled) Emerald200 else Slate200, RoundedCornerShape(4.dp))
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Text(
                                                    text = if (profile.qrisDynamicEnabled) "Dinamis" else "Statis",
                                                    color = if (profile.qrisDynamicEnabled) Emerald700 else Slate600,
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                        Text(
                                            text = profile.qrisMerchantName.ifBlank { profile.storeName.ifBlank { "MERCHANT QRIS" } },
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 12.5.sp,
                                            color = Slate900,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = profile.qrisMerchantCity.ifBlank { "INDONESIA" },
                                            fontSize = 10.5.sp,
                                            color = Slate500,
                                            maxLines = 1
                                        )
                                        if (profile.qrisNmid.isNotBlank()) {
                                            Text(
                                                text = "NMID: ${profile.qrisNmid}",
                                                fontFamily = JetBrainsMonoFontFamily,
                                                fontSize = 9.sp,
                                                color = Slate400,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(state.t("pmQrisDynamicTitle"), fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = Slate900)
                                    Text(state.t("pmQrisDynamicDesc"), fontSize = 10.sp, color = Slate500)
                                }
                                IndigoSwitch(
                                    checked = profile.qrisDynamicEnabled,
                                    onCheckedChange = vm::toggleQrisDynamic
                                )
                            }
                        }
                    }
                }

                // Transfer Bank
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(Sky50, RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(PhosphorPack.Duotone.Bank, contentDescription = null, tint = Sky600, modifier = Modifier.size(18.dp))
                                }
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    Text(state.t("pmTransferTitle"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                                    Text(state.t("pmTransferDesc"), fontSize = 10.5.sp, color = Slate500)
                                }
                            }
                            IndigoSwitch(
                                checked = profile.paymentMethods.transfer,
                                onCheckedChange = { vm.togglePaymentMethod("Transfer", it) }
                            )
                        }
                        if (profile.paymentMethods.transfer) {
                            var showBankPicker by remember { mutableStateOf(false) }
                            val hasSelectedBank = profile.bankInfo.bank.isNotBlank()
                            val selectedDisplay = remember(profile.bankInfo.bank) {
                                if (!hasSelectedBank) "-- ${state.t("selectBankLabel")} --"
                                else Formatters.bankBrandFor(profile.bankInfo.bank).displayName
                            }
                            HorizontalDivider(color = Slate200)
                            LabeledField(state.t("selectBankLabel")) {
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { showBankPicker = true }
                                        .testTag("btn_select_bank"),
                                    shape = RoundedCornerShape(12.dp),
                                    color = PureWhite,
                                    border = BorderStroke(1.dp, if (hasSelectedBank) Indigo200 else Slate300)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            if (hasSelectedBank) {
                                                BankLogoBadge(
                                                    bankName = profile.bankInfo.bank,
                                                    modifier = Modifier.size(width = 52.dp, height = 30.dp),
                                                    padding = 3.dp,
                                                    cornerRadius = 7.dp
                                                )
                                            } else {
                                                Box(
                                                    modifier = Modifier
                                                        .size(width = 52.dp, height = 30.dp)
                                                        .background(Sky50, RoundedCornerShape(7.dp))
                                                        .border(1.dp, Sky200, RoundedCornerShape(7.dp)),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Icon(
                                                        imageVector = PhosphorPack.Duotone.Bank,
                                                        contentDescription = null,
                                                        tint = Sky600,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
                                            }
                                            Spacer(Modifier.width(10.dp))
                                            Text(
                                                text = selectedDisplay,
                                                color = if (hasSelectedBank) Slate900 else Slate500,
                                                fontWeight = if (hasSelectedBank) FontWeight.SemiBold else FontWeight.Normal,
                                                fontSize = 13.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Spacer(Modifier.width(8.dp))
                                        Icon(
                                            imageVector = PhosphorPack.Bold.CaretRight,
                                            contentDescription = state.t("selectBankLabel"),
                                            tint = Slate500,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                            if (showBankPicker) {
                                BankPickerDialog(
                                    title = state.t("selectBankLabel"),
                                    selectedBank = profile.bankInfo.bank,
                                    onSelect = { bankName ->
                                        vm.updateBankInfo(bank = bankName)
                                        showBankPicker = false
                                    },
                                    onDismiss = { showBankPicker = false }
                                )
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(modifier = Modifier.weight(1f)) {
                                    LabeledField(state.t("accountNoLabel")) {
                                        OutlinedTextField(
                                            value = bankAccount,
                                            onValueChange = {
                                                bankAccount = it
                                                vm.updateBankInfo(accountNo = it)
                                            },
                                            singleLine = true,
                                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                            shape = RoundedCornerShape(12.dp),
                                            colors = fieldColors,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                                Box(modifier = Modifier.weight(1f)) {
                                    LabeledField(state.t("accountHolderLabel")) {
                                        OutlinedTextField(
                                            value = bankHolder,
                                            onValueChange = {
                                                bankHolder = it
                                                vm.updateBankInfo(holder = it)
                                            },
                                            singleLine = true,
                                            shape = RoundedCornerShape(12.dp),
                                            colors = fieldColors,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Debit / Card
                PaymentMethodRow(
                    icon = PhosphorPack.Duotone.CreditCard,
                    iconBg = Violet50,
                    iconTint = Violet600,
                    title = "Debit / Kartu",
                    desc = state.t("pmDebitDesc"),
                    trailing = {
                        IndigoSwitch(
                            checked = profile.paymentMethods.debit,
                            onCheckedChange = { vm.togglePaymentMethod("Debit", it) }
                        )
                    }
                )
            }
        }

        // 2. Pengaturan Struk
        SurfaceCard(padding = 16.dp) {
            SectionHeader(
                icon = PhosphorPack.Duotone.SlidersHorizontal,
                title = state.t("rsTitle"),
                subtitle = state.t("rsSubtitle"),
                iconBg = Violet50,
                iconBorder = Violet200,
                iconTint = Violet600
            )
            Spacer(Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SettingToggleCard(
                    title = state.t("rsSkuLabel"),
                    desc = state.t("rsSkuDesc"),
                    checked = profile.showSku,
                    onCheckedChange = { vm.updateReceiptSettings(showSku = it) }
                )

                // Logo card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(state.t("rsLogoLabel"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                                Text(state.t("rsLogoDesc"), fontSize = 10.5.sp, color = Slate500)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Button(
                                    onClick = onPickLogo,
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                                    modifier = Modifier.height(34.dp)
                                ) {
                                    Icon(PhosphorPack.Light.UploadSimple, contentDescription = null, modifier = Modifier.size(14.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (profile.hasLogo) state.t("rsLogoReplace") else state.t("btnUploadLogo"), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                                if (profile.hasLogo) {
                                    Surface(
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .clickable(onClick = vm::removeLogo),
                                        shape = RoundedCornerShape(8.dp),
                                        color = Rose50,
                                        border = BorderStroke(1.dp, Rose200)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(PhosphorPack.Light.Trash, contentDescription = "Delete Logo", tint = Rose600, modifier = Modifier.size(15.dp))
                                        }
                                    }
                                }
                            }
                        }
                        if (profile.hasLogo) {
                            val logoBmp = remember(profile.logoPath) { ImageUtils.loadBitmap(profile.logoPath) }
                            HorizontalDivider(color = Slate200)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(1.dp, Slate200, RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (profile.logoBgRemoved) {
                                        CheckerboardBackground(modifier = Modifier.fillMaxSize())
                                    } else {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .background(PureWhite)
                                        )
                                    }
                                    if (logoBmp != null) {
                                        Image(
                                            bitmap = logoBmp.asImageBitmap(),
                                            contentDescription = "Logo",
                                            contentScale = ContentScale.Fit,
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(4.dp)
                                        )
                                    }
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(state.t("rsLogoShow"), fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                                        IndigoSwitch(
                                            checked = profile.showLogo,
                                            onCheckedChange = { vm.updateReceiptSettings(showLogo = it) }
                                        )
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(state.t("rsLogoGray"), fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                                        IndigoSwitch(
                                            checked = profile.logoGrayscale,
                                            onCheckedChange = { vm.updateReceiptSettings(logoGrayscale = it) }
                                        )
                                    }
                                }
                            }
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(state.t("rsLogoSize"), fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                                    Text("${logoSizeSlider.roundToInt()}px", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = Indigo700)
                                }
                                Slider(
                                    value = logoSizeSlider,
                                    onValueChange = { logoSizeSlider = it },
                                    onValueChangeFinished = {
                                        vm.updateReceiptSettings(logoSize = logoSizeSlider.roundToInt())
                                    },
                                    valueRange = 32f..120f,
                                    colors = SliderDefaults.colors(thumbColor = Indigo600, activeTrackColor = Indigo600)
                                )
                            }
                            OutlinedButton(
                                onClick = vm::toggleLogoBackgroundRemoval,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Slate200),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(PhosphorPack.Duotone.MagicWand, contentDescription = null, tint = Indigo600, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = state.t(if (profile.logoBgRemoved) "rsLogoRestoreBg" else "rsLogoRmBg"),
                                    color = Slate700,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }

                // Barcode / QRCode selector
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(state.t("rsCodeLabel"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                        Text(state.t("rsCodeDesc"), fontSize = 10.5.sp, color = Slate500)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Slate200.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf(
                                Triple(CodeMode.NONE, state.t("rsCodeOff"), PhosphorPack.Regular.Prohibit),
                                Triple(CodeMode.BARCODE, "Barcode", PhosphorPack.Regular.Barcode),
                                Triple(CodeMode.QR, "QRCode", PhosphorPack.Regular.QrCode)
                            ).forEach { (mode, label, icon) ->
                                val active = profile.codeMode == mode
                                Row(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(38.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (active) Indigo600 else Color.Transparent)
                                        .clickable { vm.updateReceiptSettings(codeMode = mode) },
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        tint = if (active) PureWhite else Slate600,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = label,
                                        color = if (active) PureWhite else Slate600,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.5.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // Header note
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(state.t("rsHeaderLabel"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                                Text(state.t("rsHeaderDesc"), fontSize = 10.5.sp, color = Slate500)
                            }
                            IndigoSwitch(
                                checked = profile.showHeaderNote,
                                onCheckedChange = { vm.updateReceiptSettings(showHeaderNote = it) }
                            )
                        }
                        if (profile.showHeaderNote) {
                            OutlinedTextField(
                                value = headerNote,
                                onValueChange = {
                                    headerNote = it
                                    vm.updateReceiptSettings(headerNote = it)
                                },
                                placeholder = { Text(state.t("rsHeaderPh"), fontSize = 12.sp, color = Slate400) },
                                minLines = 2,
                                maxLines = 3,
                                shape = RoundedCornerShape(12.dp),
                                colors = fieldColors,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Footer note
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(state.t("rsFooterLabel"), fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                                Text(state.t("rsFooterDesc"), fontSize = 10.5.sp, color = Slate500)
                            }
                            IndigoSwitch(
                                checked = profile.showFooterNote,
                                onCheckedChange = { vm.updateReceiptSettings(showFooterNote = it) }
                            )
                        }
                        if (profile.showFooterNote) {
                            OutlinedTextField(
                                value = footerNote,
                                onValueChange = {
                                    footerNote = it
                                    vm.updateReceiptSettings(footerNote = it)
                                },
                                placeholder = { Text(state.t("rsFooterPh"), fontSize = 12.sp, color = Slate400) },
                                minLines = 2,
                                maxLines = 3,
                                shape = RoundedCornerShape(12.dp),
                                colors = fieldColors,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Auto Cut
                PaymentMethodRow(
                    icon = PhosphorPack.Duotone.Scissors,
                    iconBg = Indigo50,
                    iconTint = Indigo600,
                    title = state.t("rsAutoCutLabel"),
                    desc = state.t("rsAutoCutDesc"),
                    trailing = {
                        IndigoSwitch(
                            checked = profile.autoCut,
                            onCheckedChange = { vm.updateReceiptSettings(autoCut = it) }
                        )
                    }
                )
            }
        }

        // 3. Pratinjau Struk
        SurfaceCard(padding = 16.dp) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SectionHeader(icon = PhosphorPack.Duotone.Receipt, title = state.t("profPreviewTitle"))
                PaperWidthToggle(
                    paperWidth = profile.paperWidth,
                    onSelect = vm::setPaperWidth
                )
            }
            Spacer(Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Indigo100.copy(alpha = 0.65f), RoundedCornerShape(14.dp))
                    .border(1.dp, Indigo200, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                contentAlignment = Alignment.Center
            ) {
                val previewTx = remember(profile.cashierName) { sampleReceiptTx(profile) }
                ReceiptSheet(tx = previewTx, profile = profile)
            }
        }

        // 4. Bahasa & Mata Uang
        SurfaceCard(padding = 16.dp) {
            SectionHeader(
                icon = PhosphorPack.Duotone.Globe,
                title = state.t("profLocaleTitle"),
                subtitle = state.t("profLocaleDesc"),
                iconBg = Emerald50,
                iconBorder = Emerald200,
                iconTint = Emerald600
            )
            Spacer(Modifier.height(12.dp))

            Text(state.t("profLangLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Slate100, RoundedCornerShape(12.dp))
                    .border(1.dp, Slate200, RoundedCornerShape(12.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    Triple(AppLanguage.ID, "ID", "ID · Indonesia"),
                    Triple(AppLanguage.EN, "EN", "EN · English")
                ).forEach { (lang, flag, label) ->
                    val active = profile.lang == lang
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (active) Indigo600 else Color.Transparent)
                            .clickable { vm.setLanguage(lang) }
                            .testTag("lang_${lang.code}"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        FlagBadge(code = flag)
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = label,
                            color = if (active) PureWhite else Slate600,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.5.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(state.t("profCurrencyLabel"), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                Box(
                    modifier = Modifier
                        .background(Indigo50, CircleShape)
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = Formatters.formatMoney(Formatters.currencyMeta(profile.currency).sampleIdr, profile.currency),
                        color = Indigo700,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Formatters.CURRENCIES.values.forEach { meta ->
                    val active = profile.currency == meta.code
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) Indigo600 else Slate50)
                            .border(1.dp, if (active) Indigo600 else Slate200, RoundedCornerShape(12.dp))
                            .clickable { vm.setCurrency(meta.code) },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        FlagBadge(code = meta.code, modifier = Modifier.size(width = 18.dp, height = 12.dp))
                        Spacer(Modifier.height(5.dp))
                        Text(
                            text = "${meta.symbol} | ${meta.code}",
                            color = if (active) PureWhite else Slate700,
                            fontWeight = if (active) FontWeight.ExtraBold else FontWeight.Bold,
                            fontSize = 9.5.sp,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // 5. Manajemen Data (Backup & Restore)
        SurfaceCard(padding = 16.dp) {
            SectionHeader(
                icon = PhosphorPack.Duotone.Database,
                title = state.t("profDataTitle"),
                subtitle = state.t("profDataDesc"),
                iconBg = Amber50,
                iconBorder = Amber200,
                iconTint = Amber600
            )
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onBackupJson,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("btn_backup_json")
                ) {
                    Icon(PhosphorPack.Bold.DownloadSimple, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(state.t("btnBackupJson"), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                OutlinedButton(
                    onClick = onRestoreJson,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Slate200),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = Slate100, contentColor = Slate700),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("btn_restore_json")
                ) {
                    Icon(PhosphorPack.Bold.UploadSimple, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(state.t("btnRestoreJson"), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }

        // Footer
        Text(
            text = buildAnnotatedString {
                append("11 Des 2026 • ")
                withStyle(
                    SpanStyle(
                        color = Indigo600,
                        fontWeight = FontWeight.Bold
                    )
                ) {
                    append("Co-LAB")
                }
                append(" • 30 Des 2026")
            },
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Medium,
            color = Slate500,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp, bottom = 8.dp)
                .testTag("profile_footer")
        )
    }
}

@Composable
fun PaperWidthToggle(
    paperWidth: String,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .background(Slate100, RoundedCornerShape(8.dp))
            .border(1.dp, Slate200, RoundedCornerShape(8.dp))
            .padding(2.dp)
    ) {
        listOf("58", "80").forEach { mm ->
            val active = paperWidth == mm
            Box(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(6.dp))
                    .background(if (active) Indigo600 else Color.Transparent)
                    .clickable { onSelect(mm) }
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${mm}mm",
                    color = if (active) PureWhite else Slate600,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun LabeledField(label: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = Slate700
        )
        content()
    }
}

@Composable
private fun SettingToggleCard(
    title: String,
    desc: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Slate50,
        border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                Text(desc, fontSize = 10.5.sp, color = Slate500)
            }
            Spacer(Modifier.width(8.dp))
            IndigoSwitch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}

@Composable
private fun PaymentMethodRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBg: Color,
    iconTint: Color,
    title: String,
    desc: String,
    trailing: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Slate50,
        border = BorderStroke(1.dp, Slate200.copy(alpha = 0.85f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .background(iconBg, RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(18.dp))
                }
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, color = Slate900)
                    Text(desc, fontSize = 10.5.sp, color = Slate500)
                }
            }
            Spacer(Modifier.width(8.dp))
            trailing()
        }
    }
}
