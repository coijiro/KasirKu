package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PaymentMethodLabels
import com.example.data.Product
import com.example.data.ScannerTarget
import com.example.ui.components.BankLogoBadge
import com.example.ui.components.CategoryChipsRow
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.FinLogoSvg
import com.example.ui.components.KasirSearchBar
import com.example.ui.components.SurfaceCard
import com.example.ui.components.ViewHeader
import com.hafidznoor.idnfinlogos.IdnFinLogos
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber700
import com.example.ui.theme.CardBorder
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

@Composable
fun PosScreen(
    state: KasirUiState,
    vm: KasirViewModel,
    topPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val filtered = remember(state.products, state.posSearch, state.posCategory) {
        val q = state.posSearch.trim().lowercase()
        state.products.filter { p ->
            (state.posCategory == "__all__" || p.category.trim() == state.posCategory) &&
                (q.isEmpty() || p.name.lowercase().contains(q) || p.sku.lowercase().contains(q) || p.category.lowercase().contains(q))
        }
    }
    val cartMap = remember(state.cart) { state.cart.associate { it.productId to it.qty } }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 700.dp
        val bottomPad = if (!isWide && state.cart.isNotEmpty()) 170.dp else 112.dp

        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = topPadding.calculateTopPadding() + 14.dp, start = 20.dp, end = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(0.6f)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ViewHeader(
                        icon = PhosphorPack.Duotone.Barcode,
                        title = state.t("posTitle"),
                        subtitle = state.t("posSubtitle")
                    )
                    SurfaceCard(padding = 14.dp) {
                        KasirSearchBar(
                            value = state.posSearch,
                            onValueChange = vm::updatePosSearch,
                            placeholder = state.t("posSearchPh"),
                            testTag = "pos_search_input",
                            onImeSearch = vm::submitPosBarcodeEnter,
                            trailing = {
                                IconButton(
                                    onClick = { vm.openScanner(ScannerTarget.POS) },
                                    modifier = Modifier.testTag("btn_pos_scan")
                                ) {
                                    Icon(
                                        imageVector = PhosphorPack.Bold.Barcode,
                                        contentDescription = state.t("btnScanBarcode"),
                                        tint = Indigo600,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        )
                        if (state.categories.isNotEmpty()) {
                            Spacer(Modifier.height(10.dp))
                            CategoryChipsRow(
                                allLabel = state.t("catAll"),
                                categories = state.categories,
                                selected = state.posCategory,
                                onSelect = vm::selectPosCategory
                            )
                        }
                    }

                    if (filtered.isEmpty()) {
                        EmptyStateCard(
                            icon = PhosphorPack.Thin.ShoppingBag,
                            title = state.t("posEmptyTitle"),
                            description = state.t("posEmptyDesc")
                        )
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Adaptive(minSize = 150.dp),
                            contentPadding = PaddingValues(top = 8.dp, start = 4.dp, end = 4.dp, bottom = 112.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(filtered, key = { it.id }) { prod ->
                                PosProductCard(
                                    product = prod,
                                    inCartQty = cartMap[prod.id] ?: 0,
                                    showSku = state.profile.showSku,
                                    currency = state.profile.currency,
                                    stockLabel = state.t("labelStock"),
                                    unlimitedLabel = state.t("labelUnlimited"),
                                    onClick = { vm.addToCart(prod.id) }
                                )
                            }
                        }
                    }
                }

                // Desktop / Tablet sticky Cart Panel
                Column(
                    modifier = Modifier
                        .weight(0.4f)
                        .padding(bottom = 104.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(8.dp, RoundedCornerShape(20.dp), ambientColor = Indigo700.copy(alpha = 0.12f)),
                        shape = RoundedCornerShape(20.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, Indigo200)
                    ) {
                        CartPanelContent(
                            state = state,
                            vm = vm,
                            showCloseButton = false,
                            onClose = {}
                        )
                    }
                }
            }
        } else {
            // Compact Phone layout
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = topPadding.calculateTopPadding() + 14.dp, start = 14.dp, end = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ViewHeader(
                    icon = PhosphorPack.Duotone.Barcode,
                    title = state.t("posTitle"),
                    subtitle = state.t("posSubtitle")
                )
                SurfaceCard(padding = 12.dp) {
                    KasirSearchBar(
                        value = state.posSearch,
                        onValueChange = vm::updatePosSearch,
                        placeholder = state.t("posSearchPh"),
                        testTag = "pos_search_input",
                        onImeSearch = vm::submitPosBarcodeEnter,
                        trailing = {
                            IconButton(
                                onClick = { vm.openScanner(ScannerTarget.POS) },
                                modifier = Modifier.testTag("btn_pos_scan")
                            ) {
                                Icon(
                                    imageVector = PhosphorPack.Bold.Barcode,
                                    contentDescription = state.t("btnScanBarcode"),
                                    tint = Indigo600,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    )
                    if (state.categories.isNotEmpty()) {
                        Spacer(Modifier.height(10.dp))
                        CategoryChipsRow(
                            allLabel = state.t("catAll"),
                            categories = state.categories,
                            selected = state.posCategory,
                            onSelect = vm::selectPosCategory
                        )
                    }
                }

                if (filtered.isEmpty()) {
                    EmptyStateCard(
                        icon = PhosphorPack.Thin.ShoppingBag,
                        title = state.t("posEmptyTitle"),
                        description = state.t("posEmptyDesc")
                    )
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(top = 8.dp, start = 4.dp, end = 4.dp, bottom = bottomPad),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(filtered, key = { it.id }) { prod ->
                            PosProductCard(
                                product = prod,
                                inCartQty = cartMap[prod.id] ?: 0,
                                showSku = state.profile.showSku,
                                currency = state.profile.currency,
                                stockLabel = state.t("labelStock"),
                                unlimitedLabel = state.t("labelUnlimited"),
                                onClick = { vm.addToCart(prod.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PosProductCard(
    product: Product,
    inCartQty: Int,
    showSku: Boolean,
    currency: String,
    stockLabel: String,
    unlimitedLabel: String,
    onClick: () -> Unit
) {
    val outOfStock = !product.unlimited && product.stock <= 0
    val photoBitmap = remember(product.photoPath) {
        if (product.photoPath.isNotBlank()) ImageUtils.loadBitmap(product.photoPath) else null
    }
    val (stockBg, stockFg, stockBorder) = when {
        product.unlimited -> Triple(Emerald50, Emerald700, Emerald200)
        product.stock <= 0 -> Triple(Rose50, Rose600, Rose200)
        product.stock <= 5 -> Triple(Amber50, Amber700, Amber200)
        else -> Triple(Sky50, Sky700, Sky200)
    }
    val cardShape = RoundedCornerShape(18.dp)
    Box(modifier = Modifier.fillMaxWidth()) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(if (outOfStock) 0.55f else 1f)
                .shadow(
                    elevation = if (inCartQty > 0) 6.dp else 3.dp,
                    shape = cardShape,
                    clip = false,
                    ambientColor = if (inCartQty > 0) Indigo600.copy(alpha = 0.22f) else Slate900.copy(alpha = 0.08f),
                    spotColor = if (inCartQty > 0) Indigo600.copy(alpha = 0.26f) else Slate900.copy(alpha = 0.10f)
                )
                .clip(cardShape)
                .clickable(enabled = !outOfStock, onClick = onClick)
                .testTag("pos_product_${product.id}"),
            shape = cardShape,
            color = if (inCartQty > 0) Indigo50 else PureWhite,
            border = BorderStroke(
                width = if (inCartQty > 0) 2.dp else 1.dp,
                color = if (inCartQty > 0) Indigo500 else CardBorder
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (photoBitmap != null) {
                    Image(
                        bitmap = photoBitmap.asImageBitmap(),
                        contentDescription = product.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(92.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Indigo50)
                            .border(1.dp, Indigo200.copy(alpha = 0.7f), RoundedCornerShape(12.dp))
                    )
                }
                if (showSku && product.sku.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .background(Indigo50, RoundedCornerShape(6.dp))
                            .border(1.dp, Indigo200.copy(alpha = 0.8f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = product.sku,
                            color = Indigo700,
                            fontWeight = FontWeight.Bold,
                            fontSize = 9.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Text(
                    text = product.name,
                    color = Slate900,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.5.sp,
                    lineHeight = 17.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                HorizontalDivider(color = if (inCartQty > 0) Indigo200.copy(alpha = 0.6f) else Slate100)
                Text(
                    text = Formatters.formatMoney(product.price, currency),
                    color = Indigo700,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Box(
                    modifier = Modifier
                        .background(stockBg, CircleShape)
                        .border(1.dp, stockBorder, CircleShape)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "$stockLabel: ${if (product.unlimited) unlimitedLabel else product.stock.coerceAtLeast(0)}",
                        color = stockFg,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
        if (inCartQty > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 5.dp, y = (-6).dp)
                    .height(24.dp)
                    .background(Indigo600, CircleShape)
                    .padding(horizontal = 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = inCartQty.toString(),
                    color = PureWhite,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CartPanelContent(
    state: KasirUiState,
    vm: KasirViewModel,
    showCloseButton: Boolean,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totals = state.cartTotals
    val enabledMethods = state.profile.enabledPaymentMethods
    val curMeta = Formatters.currencyMeta(state.profile.currency)
    val isCash = state.cartMethod == "Cash"

    Column(modifier = modifier.fillMaxWidth()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Indigo50)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = PhosphorPack.Duotone.ShoppingBag,
                    contentDescription = null,
                    tint = Indigo600,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = state.t("cartTitle"),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate900
                )
                Spacer(Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .background(Indigo600, CircleShape)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = totals.itemCount.toString(),
                        color = PureWhite,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (state.cart.isNotEmpty()) {
                    TextButton(
                        onClick = vm::clearCart,
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text(
                            text = state.t("btnClearCart"),
                            color = Rose600,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                if (showCloseButton) {
                    IconButton(onClick = onClose) {
                        Icon(PhosphorPack.Bold.X, contentDescription = "Close", tint = Slate600, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
        HorizontalDivider(color = Indigo200)

        // Cart Items list
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 90.dp, max = 230.dp)
                .verticalScroll(rememberScrollState())
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (state.cart.isEmpty()) {
                Text(
                    text = state.t("cartEmpty"),
                    color = Slate400,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 28.dp)
                )
            } else {
                state.cart.forEach { item ->
                    var discText by remember(item.productId, item.qty) {
                        mutableStateOf(Formatters.formatInputNumber(item.discount))
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Indigo50.copy(alpha = 0.55f),
                        border = BorderStroke(1.dp, Indigo200.copy(alpha = 0.85f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.name,
                                        color = Slate900,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.5.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${Formatters.formatMoney(item.price, state.profile.currency)} × ${item.qty}",
                                        color = Slate500,
                                        fontSize = 11.sp
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .size(30.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(PureWhite)
                                            .border(1.dp, Slate200, RoundedCornerShape(8.dp))
                                            .clickable { vm.updateCartQty(item.productId, -1) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(PhosphorPack.Bold.Minus, contentDescription = "Decrease", tint = Slate700, modifier = Modifier.size(14.dp))
                                    }
                                    Text(
                                        text = item.qty.toString(),
                                        color = Slate900,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.5.sp,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    )
                                    Box(
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .size(30.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Indigo50)
                                            .border(1.dp, Indigo200, RoundedCornerShape(8.dp))
                                            .clickable { vm.updateCartQty(item.productId, 1) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(PhosphorPack.Bold.Plus, contentDescription = "Increase", tint = Indigo700, modifier = Modifier.size(14.dp))
                                    }
                                }
                            }
                            HorizontalDivider(color = Slate200.copy(alpha = 0.7f))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = state.t("cartDiscountLabel"),
                                        color = Slate500,
                                        fontSize = 10.5.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    OutlinedTextField(
                                        value = discText,
                                        onValueChange = {
                                            discText = it
                                            vm.updateCartItemDiscount(item.productId, it)
                                        },
                                        singleLine = true,
                                        placeholder = { Text("0", fontSize = 11.sp, color = Slate400) },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                        textStyle = androidx.compose.ui.text.TextStyle(
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Rose600
                                        ),
                                        shape = RoundedCornerShape(8.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedContainerColor = PureWhite,
                                            unfocusedContainerColor = PureWhite,
                                            focusedBorderColor = Indigo500,
                                            unfocusedBorderColor = Slate200
                                        ),
                                        modifier = Modifier.width(88.dp)
                                    )
                                }
                                Text(
                                    text = Formatters.formatMoney(item.lineNet, state.profile.currency),
                                    color = Indigo700,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        HorizontalDivider(color = Indigo200.copy(alpha = 0.7f))

        // Footer checkout form
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate100.copy(alpha = 0.85f))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = state.t("cartCustomerLabel"),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate500
            )
            OutlinedTextField(
                value = state.cartCustomer,
                onValueChange = vm::updateCartCustomer,
                placeholder = { Text(state.t("cartCustomerPh"), fontSize = 12.sp, color = Slate400, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = PureWhite,
                    unfocusedContainerColor = PureWhite,
                    focusedBorderColor = Indigo500,
                    unfocusedBorderColor = Slate200
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = state.t("cartMethodLabel"),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate500
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val qrisMeta = remember { IdnFinLogos.get("qris") }
                enabledMethods.forEach { method ->
                    val selected = state.cartMethod == method
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { vm.updateCartMethod(method) }
                            .testTag("pay_method_${method.lowercase()}"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) Indigo50 else PureWhite,
                        border = BorderStroke(
                            width = if (selected) 1.5.dp else 1.dp,
                            color = if (selected) Indigo600 else Slate200
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            when (method) {
                                "Transfer" -> {
                                    if (state.profile.bankInfo.bank.isNotBlank()) {
                                        BankLogoBadge(
                                            bankName = state.profile.bankInfo.bank,
                                            modifier = Modifier.size(width = 40.dp, height = 22.dp),
                                            padding = 2.dp,
                                            cornerRadius = 5.dp,
                                            borderColor = if (selected) Indigo200 else Slate200
                                        )
                                    } else {
                                        Icon(
                                            imageVector = PhosphorPack.Duotone.Bank,
                                            contentDescription = null,
                                            tint = if (selected) Indigo600 else Sky700,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                                "QRIS" -> {
                                    if (qrisMeta != null) {
                                        FinLogoSvg(
                                            logoMeta = qrisMeta,
                                            contentDescription = "QRIS",
                                            modifier = Modifier.size(width = 40.dp, height = 22.dp),
                                            padding = 2.dp,
                                            cornerRadius = 5.dp,
                                            borderColor = if (selected) Indigo200 else Slate200
                                        )
                                    } else {
                                        Icon(
                                            imageVector = PhosphorPack.Duotone.QrCode,
                                            contentDescription = null,
                                            tint = if (selected) Indigo600 else Slate600,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                                "Cash" -> Icon(
                                    imageVector = PhosphorPack.Duotone.Money,
                                    contentDescription = null,
                                    tint = if (selected) Indigo600 else Emerald600,
                                    modifier = Modifier.size(16.dp)
                                )
                                else -> Icon(
                                    imageVector = PhosphorPack.Duotone.CreditCard,
                                    contentDescription = null,
                                    tint = if (selected) Indigo600 else Slate600,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Text(
                                text = PaymentMethodLabels.display(method),
                                color = if (selected) Indigo700 else Slate700,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                                fontSize = 12.sp,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(state.t("labelSubtotal"), color = Slate600, fontSize = 12.sp)
                Text(
                    text = Formatters.formatMoney(totals.subtotal, state.profile.currency),
                    color = Slate900,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            }
            if (totals.discount > 0.0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(state.t("cartDiscountLabel"), color = Rose600, fontSize = 12.sp)
                    Text(
                        text = "-${Formatters.formatMoney(totals.discount, state.profile.currency)}",
                        color = Rose600,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Indigo50,
                border = BorderStroke(1.dp, Indigo200),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(state.t("labelTotal"), color = Slate900, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                    Text(
                        text = Formatters.formatMoney(totals.total, state.profile.currency),
                        color = Indigo700,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 17.sp
                    )
                }
            }

            Text(
                text = state.t("cartPayLabel"),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate500
            )
            OutlinedTextField(
                value = if (isCash) state.cartPay else if (totals.total > 0) Formatters.formatInputNumber(totals.total) else "",
                onValueChange = { if (isCash) vm.updateCartPay(it) },
                enabled = isCash,
                singleLine = true,
                placeholder = { Text(state.t("cartPayPh"), fontSize = 12.sp, color = Slate400) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = PureWhite,
                    unfocusedContainerColor = PureWhite,
                    disabledContainerColor = Slate100,
                    focusedBorderColor = Indigo500,
                    unfocusedBorderColor = Slate200
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("cart_pay_input")
            )

            if (isCash && totals.total > 0.0) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = vm::setQuickCashExact),
                        shape = RoundedCornerShape(8.dp),
                        color = Indigo50,
                        border = BorderStroke(1.dp, Indigo200)
                    ) {
                        Text(
                            text = state.t("labelExactCash"),
                            color = Indigo700,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    curMeta.presets.forEach { preset ->
                        val idrVal = preset * curMeta.idrRate
                        Surface(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { vm.setQuickCashAmount(idrVal) },
                            shape = RoundedCornerShape(8.dp),
                            color = PureWhite,
                            border = BorderStroke(1.dp, Slate200)
                        ) {
                            Text(
                                text = Formatters.formatMoney(idrVal, state.profile.currency),
                                color = Slate700,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Emerald50,
                border = BorderStroke(1.dp, Emerald200),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(state.t("labelChange"), color = Emerald700, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Text(
                        text = Formatters.formatMoney(totals.change, state.profile.currency),
                        color = Emerald700,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Button(
                onClick = { vm.checkout(false) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("btn_checkout"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Indigo600, contentColor = PureWhite)
            ) {
                Icon(PhosphorPack.Bold.Receipt, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(state.t("btnCheckout"), fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
    }
}
