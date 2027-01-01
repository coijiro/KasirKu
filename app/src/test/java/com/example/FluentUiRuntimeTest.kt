package com.example

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.data.AppTab
import com.example.ui.components.CategoryChipsRow
import com.example.ui.components.FloatingGlassDock
import com.example.ui.components.IndigoSwitch
import com.example.ui.components.KasirTopNavbar
import com.example.ui.components.SurfaceCard
import com.example.ui.icons.FluentIcons
import com.example.ui.icons.Win11Icons
import com.example.ui.theme.KasirCoreTheme
import com.microsoft.fluentui.theme.token.FluentStyle
import com.microsoft.fluentui.theme.token.controlTokens.ButtonSize
import com.microsoft.fluentui.theme.token.controlTokens.ButtonStyle
import com.microsoft.fluentui.tokenized.controls.Button as FluentButton
import com.microsoft.fluentui.tokenized.segmentedcontrols.PillMetaData
import com.microsoft.fluentui.tokenized.segmentedcontrols.PillTabs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class FluentUiRuntimeTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun allOfficialFluentIconsBuildWithoutException() {
        val mono = listOf(
            FluentIcons.HistoryRegular, FluentIcons.HistoryFilled,
            FluentIcons.BoxRegular, FluentIcons.BoxFilled,
            FluentIcons.ScanRegular, FluentIcons.ScanFilled,
            FluentIcons.ChartRegular, FluentIcons.ChartFilled,
            FluentIcons.PersonRegular, FluentIcons.PersonFilled,
            FluentIcons.Search, FluentIcons.Add, FluentIcons.Subtract,
            FluentIcons.Dismiss, FluentIcons.ChevronRight, FluentIcons.Edit,
            FluentIcons.Delete, FluentIcons.Save, FluentIcons.Receipt,
            FluentIcons.ExportSheet, FluentIcons.ArrowDownload, FluentIcons.ArrowUpload,
            FluentIcons.ShoppingBag, FluentIcons.Camera, FluentIcons.Money,
            FluentIcons.Bank, FluentIcons.QrCode, FluentIcons.Wallet,
            FluentIcons.TrendUp, FluentIcons.Storefront, FluentIcons.Database,
            FluentIcons.CheckCircleFilled, FluentIcons.WarningFilled,
            FluentIcons.ErrorCircleFilled, FluentIcons.InfoFilled,
            FluentIcons.Printer, FluentIcons.Copy, FluentIcons.Prohibit,
            FluentIcons.Scissors, FluentIcons.MagicWand, FluentIcons.Sliders,
            FluentIcons.Globe, FluentIcons.CreditCard, FluentIcons.ImageFile,
            FluentIcons.PdfFile, FluentIcons.BarcodeGlyph, FluentIcons.FlashFilled,
            FluentIcons.FlashOffRegular, FluentIcons.RotateClockwise
        )
        assertEquals(49, mono.size)
        assertTrue(mono.all { it.root.size > 0 })

        val color = listOf(
            Win11Icons.History, Win11Icons.Chart, Win11Icons.Person,
            Win11Icons.Settings, Win11Icons.Storefront, Win11Icons.Receipt,
            Win11Icons.Database, Win11Icons.Globe, Win11Icons.TrendUp,
            Win11Icons.AvgMetric, Win11Icons.StatusSuccess, Win11Icons.StatusWarning,
            Win11Icons.StatusError, Win11Icons.ExplorerBox, Win11Icons.Scan,
            Win11Icons.Excel, Win11Icons.Bag, Win11Icons.Wallet,
            Win11Icons.Money, Win11Icons.Bank, Win11Icons.QrCode, Win11Icons.StatusInfo
        )
        assertEquals(22, color.size)
        assertTrue(color.all { it.root.size > 0 })
    }

    @Test
    fun officialFluentControlsComposeWithoutCrash() {
        composeRule.setContent {
            KasirCoreTheme {
                Column(modifier = androidx.compose.ui.Modifier.fillMaxWidth()) {
                    KasirTopNavbar(tagline = "POS Kasir")
                    SurfaceCard {
                        Text("Card")
                        CategoryChipsRow(
                            allLabel = "Semua",
                            categories = listOf("Minuman", "Makanan"),
                            selected = "__all__",
                            onSelect = {}
                        )
                        IndigoSwitch(checked = true, onCheckedChange = {})
                        FluentButton(
                            onClick = {},
                            style = ButtonStyle.Button,
                            size = ButtonSize.Medium,
                            icon = FluentIcons.Add,
                            text = "Tambah"
                        )
                        FluentButton(
                            onClick = {},
                            style = ButtonStyle.OutlinedButton,
                            size = ButtonSize.Large,
                            icon = FluentIcons.ArrowUpload,
                            text = "Restore"
                        )
                        PillTabs(
                            metadataList = mutableListOf(
                                PillMetaData(text = "Hari ini", onClick = {}, selected = true),
                                PillMetaData(text = "7 Hari", onClick = {}, selected = false)
                            ),
                            selectedIndex = 0,
                            scrollable = false,
                            style = FluentStyle.Brand
                        )
                    }
                    FloatingGlassDock(
                        activeTab = AppTab.POS,
                        labelHistory = "Riwayat",
                        labelProducts = "Produk",
                        labelPos = "Kasir",
                        labelReports = "Laporan",
                        labelProfile = "Profil",
                        onSelect = {}
                    )
                }
            }
        }
        composeRule.waitForIdle()
    }
}
