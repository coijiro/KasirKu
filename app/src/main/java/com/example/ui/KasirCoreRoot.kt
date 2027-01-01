package com.example.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.AppTab
import com.example.data.DownloadFormat
import com.example.data.ScannerTarget
import com.example.data.ToastKind
import com.example.ui.components.BarcodeScannerDialog
import com.example.ui.components.ConfirmDeleteDialog
import com.example.ui.components.DownloadFormatDialog
import com.example.ui.components.FloatingGlassDock
import com.example.ui.components.KasirCoreBackground
import com.example.ui.components.KasirNavigationRail
import com.example.ui.components.KasirTopNavbar
import com.example.ui.components.MobileCartBar
import com.example.ui.components.MobileCartDialog
import com.example.ui.components.ProductCameraDialog
import com.example.ui.components.ProductFormDialog
import com.example.ui.components.QrisPaymentDialog
import com.example.ui.components.ReceiptModalDialog
import com.example.ui.components.ToastBanner
import com.example.ui.components.TransferPaymentDialog
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.PosScreen
import com.example.ui.screens.ProductsScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReportsScreen
import com.example.ui.viewmodel.KasirViewModel
import com.example.util.Formatters
import com.example.util.ReceiptRenderer
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun KasirCoreRoot(vm: KasirViewModel) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val scannedSku by vm.scannedSkuCallback.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Back handler on secondary tabs returns to POS home tab
    BackHandler(enabled = state.activeTab != AppTab.POS) {
        vm.selectTab(AppTab.POS)
    }

    var showProductCamera by remember { mutableStateOf(false) }

    // Zero-permission Photo Picker launchers for QRIS & Store Logo
    val qrisPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> uri?.let { vm.importQrisFromUri(it) } }

    val logoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> uri?.let { vm.importLogoFromUri(it) } }

    // SAF Document launchers for Export / Backup / Restore / Download Receipt
    val exportExcelLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
    ) { uri -> uri?.let { vm.exportExcelToUri(it) } }

    val backupJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri -> uri?.let { vm.exportBackupToUri(it) } }

    val restoreJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri -> uri?.let { vm.restoreBackupFromUri(it) } }

    val downloadPngLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("image/png")
    ) { uri -> uri?.let { vm.downloadReceiptToUri(it, DownloadFormat.PNG) } }

    val downloadPdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri -> uri?.let { vm.downloadReceiptToUri(it, DownloadFormat.PDF) } }

    KasirCoreBackground(modifier = Modifier.fillMaxSize()) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isCompact = maxWidth < 700.dp

            Row(modifier = Modifier.fillMaxSize()) {
                // Canonical Now in Android adaptive NavigationRail for expanded / tablet widths
                if (!isCompact) {
                    KasirNavigationRail(
                        activeTab = state.activeTab,
                        labelHistory = state.t("navHistory"),
                        labelProducts = state.t("navProducts"),
                        labelPos = state.t("navPos"),
                        labelReports = state.t("navReports"),
                        labelProfile = state.t("navProfile"),
                        onSelect = vm::selectTab
                    )
                }

                Scaffold(
                    modifier = Modifier.weight(1f),
                    containerColor = Color.Transparent,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    topBar = {
                        KasirTopNavbar(tagline = state.t("appTagline"))
                    },
                    bottomBar = {
                        if (isCompact) {
                            FloatingGlassDock(
                                activeTab = state.activeTab,
                                labelHistory = state.t("navHistory"),
                                labelProducts = state.t("navProducts"),
                                labelPos = state.t("navPos"),
                                labelReports = state.t("navReports"),
                                labelProfile = state.t("navProfile"),
                                onSelect = vm::selectTab
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Crossfade(
                            targetState = state.activeTab,
                            animationSpec = tween(durationMillis = 180),
                            label = "tabFade"
                        ) { tab ->
                            when (tab) {
                                AppTab.HISTORY -> HistoryScreen(state = state, vm = vm, topPadding = innerPadding)
                                AppTab.PRODUCTS -> ProductsScreen(state = state, vm = vm, topPadding = innerPadding)
                                AppTab.POS -> PosScreen(state = state, vm = vm, topPadding = innerPadding)
                                AppTab.REPORTS -> ReportsScreen(
                                    state = state,
                                    vm = vm,
                                    topPadding = innerPadding,
                                    onExportExcel = {
                                        if (vm.filteredReportTransactions(state).isEmpty()) {
                                            vm.showToast(ToastKind.WARNING, state.t("toastExportEmpty"))
                                        } else {
                                            exportExcelLauncher.launch("kasircore-laporan-${state.repPeriod.key}.xlsx")
                                        }
                                    }
                                )
                                AppTab.PROFILE -> ProfileScreen(
                                    state = state,
                                    vm = vm,
                                    topPadding = innerPadding,
                                    onPickQris = {
                                        qrisPickerLauncher.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    },
                                    onPickLogo = {
                                        logoPickerLauncher.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    },
                                    onBackupJson = {
                                        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                                        backupJsonLauncher.launch("kasircore-backup-$today.json")
                                    },
                                    onRestoreJson = {
                                        restoreJsonLauncher.launch(arrayOf("application/json", "text/plain", "*/*"))
                                    }
                                )
                            }
                        }

                        // Mobile Floating Cart Bar anchored directly above the translucent TabBar
                        if (isCompact && state.activeTab == AppTab.POS && state.cartTotals.itemCount > 0) {
                            MobileCartBar(
                                itemCount = state.cartTotals.itemCount,
                                totalText = Formatters.formatMoney(state.cartTotals.total, state.profile.currency),
                                labelViewCart = state.t("viewCart"),
                                onClick = { vm.setMobileCartVisible(true) },
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(
                                        start = 14.dp,
                                        end = 14.dp,
                                        bottom = innerPadding.calculateBottomPadding() + 12.dp
                                    )
                            )
                        }

                        // Top floating Toast Banner
                        ToastBanner(
                            toast = state.toast,
                            onDismiss = vm::dismissToast,
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .windowInsetsPadding(WindowInsets.statusBars)
                                .padding(top = 74.dp)
                        )
                    }
                }
            }
        }
    }

    // ==================== DIALOGS / MODALS ====================

    if (state.showProductModal) {
        ProductFormDialog(
            state = state,
            editingProduct = state.editingProduct,
            pendingPhotoPath = state.pendingProductPhotoPath,
            scannedSku = scannedSku,
            onConsumeScannedSku = vm::consumeScannedSku,
            onOpenPhotoSource = { showProductCamera = true },
            onRemovePhoto = vm::clearPendingProductPhoto,
            onScanSku = { vm.openScanner(ScannerTarget.SKU) },
            onSave = vm::saveProduct,
            onDismiss = vm::closeProductModal
        )
    }

    if (showProductCamera) {
        ProductCameraDialog(
            title = state.t("photoTitle"),
            hint = state.t("photoSubtitle"),
            grantPermLabel = state.t("grantCameraPerm"),
            galleryLabel = state.t("photoGallery"),
            captureLabel = state.t("photoCamera"),
            onPhotoSelected = { uri, rotationDegrees ->
                showProductCamera = false
                vm.setPendingProductPhotoFromUri(uri, rotationDegrees)
            },
            onError = {
                vm.showToast(ToastKind.ERROR, state.t("toastLogoError"))
            },
            onDismiss = { showProductCamera = false }
        )
    }

    if (state.showMobileCartModal) {
        MobileCartDialog(
            state = state,
            vm = vm,
            onDismiss = { vm.setMobileCartVisible(false) }
        )
    }

    if (state.showScannerModal) {
        BarcodeScannerDialog(
            title = state.t("scanTitle"),
            hint = state.t("scanHint"),
            grantPermLabel = state.t("grantCameraPerm"),
            onResult = vm::onBarcodeScanned,
            onDismiss = vm::closeScanner
        )
    }

    state.qrisModalPayload?.let { payload ->
        QrisPaymentDialog(
            payload = payload,
            totalIdr = state.qrisModalTotal,
            isDynamic = state.qrisModalIsDynamic,
            profile = state.profile,
            onConfirmPaid = {
                vm.dismissQrisModal()
                vm.checkout(bypassPopup = true)
            },
            onDismiss = vm::dismissQrisModal
        )
    }

    if (state.showTransferModal) {
        TransferPaymentDialog(
            totalIdr = state.transferModalTotal,
            profile = state.profile,
            onCopyAccount = { acc ->
                val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                cm?.setPrimaryClip(ClipData.newPlainText("Account Number", acc))
                vm.showToast(ToastKind.SUCCESS, state.t("pmAccountCopied"))
            },
            onConfirmPaid = {
                vm.dismissTransferModal()
                vm.checkout(bypassPopup = true)
            },
            onDismiss = vm::dismissTransferModal
        )
    }

    state.currentReceiptTx?.let { tx ->
        ReceiptModalDialog(
            tx = tx,
            profile = state.profile,
            onPaperWidthChange = vm::setPaperWidth,
            onPrint = { ReceiptRenderer.printReceipt(context, tx, state.profile) },
            onOpenDownload = { vm.setDownloadFmtVisible(true) },
            onDismiss = vm::closeReceipt
        )
    }

    if (state.showDownloadFmtModal) {
        val tx = state.currentReceiptTx
        DownloadFormatDialog(
            title = state.t("dlFmtTitle"),
            desc = state.t("dlFmtDesc"),
            cancelLabel = state.t("btnCancel"),
            onSelect = { fmt ->
                val base = "struk-${Formatters.sanitizeCode39(tx?.invoiceNo ?: "000000").replace(' ', '-')}"
                when (fmt) {
                    DownloadFormat.PNG -> downloadPngLauncher.launch("$base.png")
                    DownloadFormat.PDF -> downloadPdfLauncher.launch("$base.pdf")
                }
            },
            onDismiss = { vm.setDownloadFmtVisible(false) }
        )
    }

    state.confirmDeleteProduct?.let {
        ConfirmDeleteDialog(
            title = state.t("confirmDeleteProdTitle"),
            text = state.t("confirmDeleteProdText"),
            deleteLabel = state.t("btnDelete"),
            cancelLabel = state.t("btnCancel"),
            onConfirm = vm::confirmDeleteProduct,
            onDismiss = vm::cancelDeleteProduct
        )
    }

    state.confirmDeleteTx?.let {
        ConfirmDeleteDialog(
            title = state.t("confirmDeleteTxTitle"),
            text = state.t("confirmDeleteTxText"),
            deleteLabel = state.t("btnDelete"),
            cancelLabel = state.t("btnCancel"),
            onConfirm = vm::confirmDeleteTx,
            onDismiss = vm::cancelDeleteTx
        )
    }
}
