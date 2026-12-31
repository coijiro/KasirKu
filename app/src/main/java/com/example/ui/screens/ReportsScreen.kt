package com.example.ui.screens

import android.graphics.Paint
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.verticalScroll
import com.example.ui.icons.PhosphorPack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ReportPeriod
import com.example.ui.components.SurfaceCard
import com.example.ui.components.ViewHeader
import com.example.ui.theme.Amber100
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber700
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo400
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo700
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Sky100
import com.example.ui.theme.Sky200
import com.example.ui.theme.Sky50
import com.example.ui.theme.Sky600
import com.example.ui.theme.Sky700
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate400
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

@Composable
fun ReportsScreen(
    state: KasirUiState,
    vm: KasirViewModel,
    topPadding: PaddingValues,
    onExportExcel: () -> Unit,
    modifier: Modifier = Modifier
) {
    val txs = remember(state.transactions, state.repPeriod) {
        vm.filteredReportTransactions(state)
    }
    val revenue = remember(txs) { txs.sumOf { it.total } }
    val cost = remember(txs) { txs.sumOf { it.costTotal } }
    val profit = revenue - cost
    val avg = if (txs.isNotEmpty()) revenue / txs.size else 0.0

    val chartEntries = remember(txs, state.repPeriod) {
        val buckets = linkedMapOf<String, Double>()
        txs.sortedBy { it.createdAtMillis }.forEach { tx ->
            val label = if (state.repPeriod == ReportPeriod.TODAY) {
                Formatters.formatHour(tx.createdAtMillis)
            } else {
                Formatters.formatDayMonth(tx.createdAtMillis)
            }
            buckets[label] = (buckets[label] ?: 0.0) + tx.total
        }
        buckets.entries.toList().takeLast(10).map { it.key to it.value }
    }

    val methodBreakdown = remember(txs) {
        val map = linkedMapOf<String, Pair<Int, Double>>()
        txs.forEach { tx ->
            val key = tx.method.ifBlank { "Cash" }
            val prev = map[key] ?: (0 to 0.0)
            map[key] = (prev.first + 1) to (prev.second + tx.total)
        }
        map.entries.map { Triple(it.key, it.value.first, it.value.second) }
    }

    val topProducts = remember(txs) {
        data class ProdAgg(val name: String, var qty: Int = 0, var total: Double = 0.0)
        val map = linkedMapOf<String, ProdAgg>()
        txs.forEach { tx ->
            tx.items.forEach { item ->
                val key = item.productId.ifBlank { item.name }
                val agg = map.getOrPut(key) { ProdAgg(item.name) }
                agg.qty += item.qty
                agg.total += item.price * item.qty
            }
        }
        map.values.sortedByDescending { it.qty }.take(8)
    }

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
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ViewHeader(
            icon = PhosphorPack.Duotone.ChartBar,
            title = state.t("repTitle"),
            subtitle = state.t("repSubtitle"),
            trailing = {
                Button(
                    onClick = onExportExcel,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Emerald600, contentColor = PureWhite),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("btn_export_excel")
                ) {
                    Icon(PhosphorPack.Bold.FileXls, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = state.t("btnExportExcel"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        maxLines = 1
                    )
                }
            }
        )

        // Period selector
        SurfaceCard(
            padding = 6.dp,
            containerColor = Indigo50.copy(alpha = 0.85f),
            borderColor = Indigo200
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val periods = listOf(
                    ReportPeriod.TODAY to state.t("repToday"),
                    ReportPeriod.DAYS_7 to state.t("rep7d"),
                    ReportPeriod.DAYS_30 to state.t("rep30d"),
                    ReportPeriod.ALL to state.t("repAll")
                )
                periods.forEach { (period, label) ->
                    val active = state.repPeriod == period
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) Indigo600 else Color.Transparent)
                            .clickable { vm.selectReportPeriod(period) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            color = if (active) PureWhite else Slate700,
                            fontSize = 12.sp,
                            fontWeight = if (active) FontWeight.Bold else FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // 2x2 KPI Cards with distinct semantic tints
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            KpiCard(
                label = state.t("kpiRevenue"),
                value = Formatters.formatMoney(revenue, state.profile.currency),
                icon = PhosphorPack.Duotone.Wallet,
                valueColor = Indigo700,
                containerColor = Indigo50,
                borderColor = Indigo200,
                iconBg = Indigo600,
                modifier = Modifier.weight(1f)
            )
            KpiCard(
                label = state.t("kpiProfit"),
                value = Formatters.formatMoney(profit, state.profile.currency),
                icon = PhosphorPack.Duotone.TrendUp,
                valueColor = Emerald700,
                containerColor = Emerald50,
                borderColor = Emerald200,
                iconBg = Emerald600,
                modifier = Modifier.weight(1f)
            )
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            KpiCard(
                label = state.t("kpiOrders"),
                value = txs.size.toString(),
                icon = PhosphorPack.Duotone.Receipt,
                valueColor = Sky700,
                containerColor = Sky50,
                borderColor = Sky200,
                iconBg = Sky600,
                modifier = Modifier.weight(1f)
            )
            KpiCard(
                label = state.t("kpiAvg"),
                value = Formatters.formatMoney(avg, state.profile.currency),
                icon = PhosphorPack.Duotone.ChartBar,
                valueColor = Violet700,
                containerColor = Violet50,
                borderColor = Violet200,
                iconBg = Violet600,
                modifier = Modifier.weight(1f)
            )
        }

        // Revenue bar chart
        SurfaceCard(padding = 16.dp) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(state.t("repChartTitle"), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Slate900)
                Text(
                    text = "${txs.size} ${state.t("kpiOrders").lowercase()}",
                    fontSize = 11.sp,
                    color = Slate500,
                    fontWeight = FontWeight.Medium
                )
            }
            Spacer(Modifier.height(12.dp))
            if (chartEntries.isEmpty()) {
                Text(
                    text = state.t("repEmpty"),
                    fontSize = 12.sp,
                    color = Slate400,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 36.dp)
                )
            } else {
                RevenueBarChart(
                    entries = chartEntries,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                )
            }
        }

        // Payment Method Breakdown
        SurfaceCard(padding = 16.dp) {
            Text(state.t("repMethodTitle"), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Slate900)
            Spacer(Modifier.height(12.dp))
            if (methodBreakdown.isEmpty()) {
                Text(
                    text = state.t("repEmpty"),
                    fontSize = 12.sp,
                    color = Slate400,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 18.dp)
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    methodBreakdown.forEach { (method, count, amount) ->
                        val fraction = if (revenue > 0.0) (amount / revenue).toFloat().coerceIn(0f, 1f) else 0f
                        val palette = paymentMethodBadgePalette(method)
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(palette.bg, CircleShape)
                                        .border(1.dp, palette.border, CircleShape)
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text("$method ($count)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = palette.fg)
                                }
                                Text(
                                    text = Formatters.formatMoney(amount, state.profile.currency),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate900
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(9.dp)
                                    .clip(CircleShape)
                                    .background(palette.bg)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(fraction)
                                        .height(9.dp)
                                        .clip(CircleShape)
                                        .background(palette.accent)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Top Products
        SurfaceCard(padding = 16.dp) {
            Text(state.t("repTopTitle"), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Slate900)
            Spacer(Modifier.height(10.dp))
            if (topProducts.isEmpty()) {
                Text(
                    text = state.t("repEmpty"),
                    fontSize = 12.sp,
                    color = Slate400,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 18.dp)
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    topProducts.forEachIndexed { idx, prod ->
                        val (rankBg, rankBorder, rankFg) = when (idx) {
                            0 -> Triple(Amber100, Amber200, Amber700)
                            1 -> Triple(Sky100, Sky200, Sky700)
                            2 -> Triple(Indigo100, Indigo200, Indigo700)
                            else -> Triple(Slate100, Slate200, Slate600)
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (idx == 0) Amber50.copy(alpha = 0.65f) else Indigo50.copy(alpha = 0.45f),
                            modifier = Modifier.border(
                                1.dp,
                                if (idx == 0) Amber200 else Indigo200.copy(alpha = 0.7f),
                                RoundedCornerShape(12.dp)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(26.dp)
                                            .background(rankBg, RoundedCornerShape(8.dp))
                                            .border(1.dp, rankBorder, RoundedCornerShape(8.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = (idx + 1).toString(),
                                            color = rankFg,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 11.sp
                                        )
                                    }
                                    Spacer(Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = prod.name,
                                            color = Slate900,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.5.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${prod.qty} ${state.t("labelItems")}",
                                            color = Slate500,
                                            fontSize = 10.5.sp
                                        )
                                    }
                                }
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = Formatters.formatMoney(prod.total, state.profile.currency),
                                    color = Indigo700,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 12.5.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KpiCard(
    label: String,
    value: String,
    icon: ImageVector,
    valueColor: Color,
    containerColor: Color,
    borderColor: Color,
    iconBg: Color,
    modifier: Modifier = Modifier
) {
    SurfaceCard(
        modifier = modifier,
        padding = 14.dp,
        containerColor = containerColor,
        borderColor = borderColor,
        elevation = 4.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label.uppercase(),
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold,
                color = Slate600,
                letterSpacing = 0.4.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(iconBg, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = value,
            fontSize = 17.sp,
            fontWeight = FontWeight.ExtraBold,
            color = valueColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun RevenueBarChart(
    entries: List<Pair<String, Double>>,
    modifier: Modifier = Modifier
) {
    val maxVal = remember(entries) { entries.maxOfOrNull { it.second }?.coerceAtLeast(1.0) ?: 1.0 }
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val baselineY = h - 32.dp.toPx()
        val maxBarH = (baselineY - 12.dp.toPx()).coerceAtLeast(24f)
        val gap = 10.dp.toPx()
        val padH = 12.dp.toPx()
        val availW = w - padH * 2
        val barW = ((availW - gap * (entries.size - 1)) / entries.size).coerceIn(14.dp.toPx(), 42.dp.toPx())
        val totalBarsW = entries.size * barW + (entries.size - 1) * gap
        val startX = (w - totalBarsW) / 2f

        drawLine(
            color = Slate200,
            start = Offset(padH, baselineY),
            end = Offset(w - padH, baselineY),
            strokeWidth = 2f
        )

        val textPaint = Paint().apply {
            isAntiAlias = true
            color = android.graphics.Color.parseColor("#64748B")
            textSize = 10.sp.toPx()
            textAlign = Paint.Align.CENTER
        }

        entries.forEachIndexed { idx, (label, value) ->
            val ratio = (value / maxVal).toFloat().coerceIn(0f, 1f)
            val barH = (ratio * maxBarH).coerceAtLeast(6.dp.toPx())
            val x = startX + idx * (barW + gap)
            val y = baselineY - barH

            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Indigo600, Indigo400),
                    startY = y,
                    endY = baselineY
                ),
                topLeft = Offset(x, y),
                size = Size(barW, barH),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
            drawContext.canvas.nativeCanvas.drawText(
                label,
                x + barW / 2f,
                baselineY + 18.dp.toPx(),
                textPaint
            )
        }
    }
}
