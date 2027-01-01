package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.ui.components.FluentInputShape
import com.example.ui.icons.FluentIcons
import com.example.ui.icons.Win11Icons
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PaymentMethodLabels
import com.example.data.TransactionRecord
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.KasirSearchBar
import com.example.ui.components.SurfaceCard
import com.example.ui.components.ViewHeader
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber600
import com.example.ui.theme.Amber700
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald700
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
import com.example.ui.theme.Sky700
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate50
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.ui.theme.Violet200
import com.example.ui.theme.Violet50
import com.example.ui.theme.Violet600
import com.example.ui.theme.Violet700
import com.example.ui.viewmodel.KasirUiState
import com.example.ui.viewmodel.KasirViewModel
import com.example.util.Formatters

internal data class PaymentBadgePalette(
    val bg: Color,
    val border: Color,
    val fg: Color,
    val accent: Color
)

internal fun paymentMethodBadgePalette(method: String): PaymentBadgePalette {
    val m = method.lowercase()
    return when {
        m.contains("cash") || m.contains("tunai") -> PaymentBadgePalette(Emerald50, Emerald200, Emerald700, Emerald600)
        m.contains("qris") -> PaymentBadgePalette(Indigo50, Indigo200, Indigo700, Indigo600)
        m.contains("transfer") || m.contains("bank") -> PaymentBadgePalette(Sky50, Sky200, Sky700, Sky600)
        m.contains("wallet") || m.contains("ewallet") -> PaymentBadgePalette(Violet50, Violet200, Violet700, Violet600)
        else -> PaymentBadgePalette(Amber50, Amber200, Amber700, Amber600)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    state: KasirUiState,
    vm: KasirViewModel,
    topPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val filtered = remember(state.transactions, state.histSearch, state.histMethod) {
        val q = state.histSearch.trim().lowercase()
        state.transactions.filter { tx ->
            (state.histMethod == "all" || tx.method == state.histMethod) &&
                (q.isEmpty() ||
                    tx.invoiceNo.lowercase().contains(q) ||
                    tx.customer.lowercase().contains(q) ||
                    tx.items.any { it.name.lowercase().contains(q) })
        }
    }

    var filterExpanded by remember { mutableStateOf(false) }
    val enabledMethods = state.profile.enabledPaymentMethods

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = topPadding.calculateTopPadding() + 14.dp, start = 14.dp, end = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ViewHeader(
            icon = Win11Icons.History,
            title = state.t("histTitle"),
            subtitle = state.t("histSubtitle"),
            useOriginalColor = true
        )

        SurfaceCard(padding = 12.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                KasirSearchBar(
                    value = state.histSearch,
                    onValueChange = vm::updateHistSearch,
                    placeholder = state.t("histSearchPh"),
                    testTag = "hist_search_input"
                )
                ExposedDropdownMenuBox(
                    expanded = filterExpanded,
                    onExpandedChange = { filterExpanded = it }
                ) {
                    val activeText = if (state.histMethod == "all") {
                        state.t("filterAllMethods")
                    } else {
                        PaymentMethodLabels.display(state.histMethod)
                    }
                    OutlinedTextField(
                        value = activeText,
                        onValueChange = {},
                        readOnly = true,
                        singleLine = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = filterExpanded) },
                        shape = FluentInputShape,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = PureWhite,
                            unfocusedContainerColor = PureWhite,
                            focusedBorderColor = Indigo600,
                            unfocusedBorderColor = Slate300
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    )
                    ExposedDropdownMenu(
                        expanded = filterExpanded,
                        onDismissRequest = { filterExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(state.t("filterAllMethods"), fontSize = 13.sp) },
                            onClick = {
                                vm.selectHistMethod("all")
                                filterExpanded = false
                            }
                        )
                        enabledMethods.forEach { method ->
                            DropdownMenuItem(
                                text = { Text(PaymentMethodLabels.display(method), fontSize = 13.sp) },
                                onClick = {
                                    vm.selectHistMethod(method)
                                    filterExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        if (filtered.isEmpty()) {
            EmptyStateCard(
                icon = Win11Icons.History,
                title = state.t("histEmptyTitle"),
                description = state.t("histEmptyDesc"),
                useOriginalColor = true
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = topPadding.calculateBottomPadding() + 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.id }) { tx ->
                    HistoryTransactionCard(
                        tx = tx,
                        currency = state.profile.currency,
                        itemsLabel = state.t("labelItems"),
                        viewReceiptLabel = state.t("btnViewReceipt"),
                        deleteLabel = state.t("btnDelete"),
                        onViewReceipt = { vm.openReceipt(tx) },
                        onDelete = { vm.requestDeleteTx(tx) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HistoryTransactionCard(
    tx: TransactionRecord,
    currency: String,
    itemsLabel: String,
    viewReceiptLabel: String,
    deleteLabel: String,
    onViewReceipt: () -> Unit,
    onDelete: () -> Unit
) {
    val methodLabel = tx.method.ifBlank { "Cash" }
    val palette = paymentMethodBadgePalette(methodLabel)
    SurfaceCard(padding = 14.dp, accentColor = palette.accent) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "#${tx.invoiceNo}",
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = Slate900
            )
            Box(
                modifier = Modifier
                    .background(palette.bg, RoundedCornerShape(4.dp))
                    .border(1.dp, palette.border, RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = methodLabel,
                    color = palette.fg,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
            }
            if (tx.customer.isNotBlank()) {
                Box(
                    modifier = Modifier
                        .background(Slate100, RoundedCornerShape(4.dp))
                        .border(1.dp, Slate300, RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = tx.customer,
                        color = Slate700,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = "${Formatters.formatDateTime(tx.createdAtMillis)} · ${tx.totalQty} $itemsLabel",
            color = Slate500,
            fontSize = 11.5.sp
        )
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = Formatters.formatMoney(tx.total, currency),
                color = Indigo700,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .height(36.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .clickable(onClick = onViewReceipt)
                        .testTag("btn_hist_receipt_${tx.id}"),
                    shape = RoundedCornerShape(4.dp),
                    color = Indigo50,
                    border = BorderStroke(1.dp, Indigo200)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(FluentIcons.Receipt, contentDescription = viewReceiptLabel, tint = Indigo700, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(viewReceiptLabel, color = Indigo700, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    }
                }
                Surface(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .size(36.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .clickable(onClick = onDelete)
                        .testTag("btn_hist_del_${tx.id}"),
                    shape = RoundedCornerShape(4.dp),
                    color = Rose50,
                    border = BorderStroke(1.dp, Rose200)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(FluentIcons.Delete, contentDescription = deleteLabel, tint = Rose600, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}
