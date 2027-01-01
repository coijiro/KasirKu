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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.ui.icons.FluentIcons
import com.example.ui.icons.Win11Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Product
import com.example.ui.components.CategoryChipsRow
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.KasirSearchBar
import com.example.ui.components.SurfaceCard
import com.example.ui.components.ViewHeader
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber700
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo700
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.Sky200
import com.example.ui.theme.Sky50
import com.example.ui.theme.Sky700
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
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
import com.microsoft.fluentui.theme.token.controlTokens.ButtonSize
import com.microsoft.fluentui.theme.token.controlTokens.ButtonStyle
import com.microsoft.fluentui.tokenized.controls.Button as FluentButton

@Composable
fun ProductsScreen(
    state: KasirUiState,
    vm: KasirViewModel,
    topPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val filtered = remember(state.products, state.prodSearch, state.prodCategory) {
        val q = state.prodSearch.trim().lowercase()
        state.products.filter { p ->
            (state.prodCategory == "__all__" || p.category.trim() == state.prodCategory) &&
                (q.isEmpty() || p.name.lowercase().contains(q) || p.sku.lowercase().contains(q) || p.category.lowercase().contains(q))
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = topPadding.calculateTopPadding() + 14.dp, start = 14.dp, end = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ViewHeader(
            icon = Win11Icons.ExplorerBox,
            title = state.t("prodTitle"),
            subtitle = state.t("prodSubtitle"),
            useOriginalColor = true,
            trailing = {
                FluentButton(
                    onClick = vm::openAddProductModal,
                    modifier = Modifier.testTag("btn_add_product"),
                    style = ButtonStyle.Button,
                    size = ButtonSize.Medium,
                    icon = FluentIcons.Add,
                    text = state.t("btnAdd")
                )
            }
        )

        SurfaceCard(padding = 12.dp) {
            KasirSearchBar(
                value = state.prodSearch,
                onValueChange = vm::updateProdSearch,
                placeholder = state.t("prodSearchPh"),
                testTag = "prod_search_input"
            )
            if (state.categories.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                CategoryChipsRow(
                    allLabel = state.t("catAll"),
                    categories = state.categories,
                    selected = state.prodCategory,
                    onSelect = vm::selectProdCategory
                )
            }
        }

        if (filtered.isEmpty()) {
            EmptyStateCard(
                icon = Win11Icons.ExplorerBox,
                title = state.t("prodEmptyTitle"),
                description = state.t("prodEmptyDesc"),
                useOriginalColor = true
            )
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 260.dp),
                contentPadding = PaddingValues(bottom = topPadding.calculateBottomPadding() + 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.id }) { prod ->
                    ProductCatalogCard(
                        product = prod,
                        showSku = state.profile.showSku,
                        currency = state.profile.currency,
                        stockLabel = state.t("labelStock"),
                        unlimitedLabel = state.t("labelUnlimited"),
                        costLabel = state.t("labelCost"),
                        marginLabel = state.t("labelMargin"),
                        editLabel = state.t("btnEdit"),
                        deleteLabel = state.t("btnDelete"),
                        onEdit = { vm.openEditProductModal(prod) },
                        onDelete = { vm.requestDeleteProduct(prod) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ProductCatalogCard(
    product: Product,
    showSku: Boolean,
    currency: String,
    stockLabel: String,
    unlimitedLabel: String,
    costLabel: String,
    marginLabel: String,
    editLabel: String,
    deleteLabel: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val margin = product.price - product.cost
    val stockText = if (product.unlimited) unlimitedLabel else product.stock.coerceAtLeast(0).toString()
    val (stockBg, stockFg, stockBorder) = when {
        product.unlimited -> Triple(Emerald50, Emerald700, Emerald200)
        product.stock <= 0 -> Triple(Rose50, Rose600, Rose200)
        product.stock <= 5 -> Triple(Amber50, Amber700, Amber200)
        else -> Triple(Sky50, Sky700, Sky200)
    }
    val photoBitmap = remember(product.photoPath) {
        if (product.photoPath.isNotBlank()) ImageUtils.loadBitmap(product.photoPath) else null
    }

    SurfaceCard(padding = 0.dp) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.Top) {
                    if (photoBitmap != null) {
                        Image(
                            bitmap = photoBitmap.asImageBitmap(),
                            contentDescription = product.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .border(1.dp, Slate200, RoundedCornerShape(6.dp))
                                .background(Slate50)
                        )
                        Spacer(Modifier.width(10.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        if (showSku && product.sku.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .padding(bottom = 4.dp)
                                    .background(Indigo50, RoundedCornerShape(4.dp))
                                    .border(1.dp, Indigo200, RoundedCornerShape(4.dp))
                                    .padding(horizontal = 7.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = product.sku,
                                    color = Indigo700,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                )
                            }
                        }
                        Text(
                            text = product.name,
                            color = Slate900,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            lineHeight = 18.sp
                        )
                        if (product.category.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .background(Sky50, RoundedCornerShape(4.dp))
                                    .border(1.dp, Sky200, RoundedCornerShape(4.dp))
                                    .padding(horizontal = 7.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = product.category,
                                    color = Sky700,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.width(8.dp))
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = stockBg,
                    border = BorderStroke(1.dp, stockBorder)
                ) {
                    Text(
                        text = "$stockLabel: $stockText",
                        color = stockFg,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            Text(
                text = Formatters.formatMoney(product.price, currency),
                color = Indigo700,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Emerald50, RoundedCornerShape(6.dp))
                    .border(1.dp, Emerald200, RoundedCornerShape(6.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$costLabel: ${Formatters.formatMoney(product.cost, currency)}",
                    color = Slate700,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(text = "  •  ", color = Slate400, fontSize = 10.5.sp)
                Text(
                    text = "$marginLabel: ${Formatters.formatMoney(margin, currency)}",
                    color = Emerald700,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        HorizontalDivider(color = Slate200)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate50)
                .padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .clickable(onClick = onEdit)
                    .testTag("btn_edit_${product.id}"),
                shape = RoundedCornerShape(4.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, Indigo200)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(FluentIcons.Edit, contentDescription = editLabel, tint = Indigo700, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(editLabel, color = Indigo700, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp)
                }
            }
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .clickable(onClick = onDelete)
                    .testTag("btn_del_${product.id}"),
                shape = RoundedCornerShape(4.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, Rose200)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(FluentIcons.Delete, contentDescription = deleteLabel, tint = Rose600, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(deleteLabel, color = Rose600, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp)
                }
            }
        }
    }
}
