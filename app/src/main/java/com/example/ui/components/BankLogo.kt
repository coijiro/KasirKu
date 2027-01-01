package com.example.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.foundation.Image
import com.example.ui.icons.FluentIcons
import com.example.ui.icons.Win11Icons
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo700
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate50
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.util.Formatters
import com.hafidznoor.idnfinlogos.IdnFinLogos
import com.hafidznoor.idnfinlogos.LogoMeta

/**
 * Renders an official Indonesian financial logo SVG from `io.github.hafidznoor:idn-finlogos`
 * using Coil's globally registered [coil.decode.SvgDecoder], falling back to a crisp colored badge.
 */
@Composable
fun FinLogoSvg(
    logoMeta: LogoMeta,
    contentDescription: String,
    modifier: Modifier = Modifier,
    padding: Dp = 4.dp,
    cornerRadius: Dp = 10.dp,
    borderColor: Color = Slate200
) {
    val context = LocalContext.current
    val request = remember(logoMeta.assetPath, context) {
        ImageRequest.Builder(context)
            .data("file:///android_asset/${logoMeta.assetPath}")
            .crossfade(true)
            .build()
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(PureWhite)
            .border(1.dp, borderColor, RoundedCornerShape(cornerRadius))
            .padding(padding),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = request,
            contentDescription = contentDescription,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun BankLogoBadge(
    bankName: String,
    modifier: Modifier = Modifier,
    padding: Dp = 5.dp,
    cornerRadius: Dp = 10.dp,
    borderColor: Color = Slate200
) {
    val logoMeta = remember(bankName) { Formatters.resolveBankLogoMeta(bankName) }
    val brand = remember(bankName) { Formatters.bankBrandFor(bankName) }

    if (logoMeta != null) {
        FinLogoSvg(
            logoMeta = logoMeta,
            contentDescription = logoMeta.name,
            modifier = modifier,
            padding = padding,
            cornerRadius = cornerRadius,
            borderColor = borderColor
        )
    } else {
        Box(
            modifier = modifier
                .clip(RoundedCornerShape(cornerRadius))
                .background(Color(brand.colorHex))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = brand.badgeLabel,
                color = if (brand.darkText) Slate900 else PureWhite,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                maxLines = 1
            )
        }
    }
}

private data class BankPickerEntry(
    val key: String,
    val displayName: String,
    val subtitle: String,
    val logoMeta: LogoMeta?
)

@Composable
fun BankPickerDialog(
    title: String,
    selectedBank: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var query by remember { mutableStateOf("") }

    val entries = remember(query) {
        val q = query.trim().lowercase()
        val curated = Formatters.BANKS.map { b ->
            BankPickerEntry(
                key = b.name,
                displayName = b.displayName,
                subtitle = b.badgeLabel,
                logoMeta = Formatters.resolveBankLogoMeta(b.name)
            )
        }
        val filteredCurated = if (q.isEmpty()) {
            curated
        } else {
            curated.filter {
                it.displayName.lowercase().contains(q) ||
                    it.key.lowercase().contains(q) ||
                    it.subtitle.lowercase().contains(q)
            }
        }

        val usedSlugs = curated.mapNotNull { it.logoMeta?.slug }.toSet()
        val catalogMatches = if (q.length >= 2) {
            IdnFinLogos.search(q)
                .filter { meta ->
                    meta.slug !in usedSlugs &&
                        (meta.category.contains("bank", ignoreCase = true) ||
                            meta.category.contains("wallet", ignoreCase = true) ||
                            meta.category.contains("payment", ignoreCase = true))
                }
                .take(25)
                .map { meta ->
                    BankPickerEntry(
                        key = meta.name,
                        displayName = meta.name,
                        subtitle = meta.category.replace('-', ' ').uppercase(),
                        logoMeta = meta
                    )
                }
        } else {
            emptyList()
        }
        filteredCurated + catalogMatches
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            shape = RoundedCornerShape(24.dp),
            color = PureWhite
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 560.dp)
                    .padding(18.dp),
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
                                .background(PureWhite, RoundedCornerShape(6.dp))
                                .border(1.dp, Slate200, RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                imageVector = Win11Icons.Bank,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Slate900
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = FluentIcons.Dismiss,
                            contentDescription = "Close",
                            tint = Slate500,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                KasirSearchBar(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = "Cari bank (BCA, BRI, Mandiri, dll.)...",
                    testTag = "bank_picker_search"
                )

                HorizontalDivider(color = Slate100)

                if (entries.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Bank tidak ditemukan",
                            color = Slate400,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false),
                        contentPadding = PaddingValues(vertical = 2.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(entries, key = { "${it.key}_${it.logoMeta?.slug.orEmpty()}" }) { entry ->
                            val isSelected = selectedBank.equals(entry.key, ignoreCase = true) ||
                                selectedBank.equals(entry.displayName, ignoreCase = true) ||
                                (entry.logoMeta != null && selectedBank.equals(entry.logoMeta.slug, ignoreCase = true))

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 56.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable { onSelect(entry.key) }
                                    .testTag("bank_option_${entry.key.lowercase().replace(' ', '_')}"),
                                shape = RoundedCornerShape(6.dp),
                                color = if (isSelected) Indigo50 else Slate50,
                                border = BorderStroke(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) Indigo600 else Slate200
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (entry.logoMeta != null) {
                                        FinLogoSvg(
                                            logoMeta = entry.logoMeta,
                                            contentDescription = entry.displayName,
                                            modifier = Modifier.size(width = 58.dp, height = 34.dp),
                                            padding = 4.dp,
                                            cornerRadius = 8.dp,
                                            borderColor = if (isSelected) Indigo200 else Slate200
                                        )
                                    } else {
                                        BankLogoBadge(
                                            bankName = entry.key,
                                            modifier = Modifier.size(width = 58.dp, height = 34.dp),
                                            cornerRadius = 8.dp
                                        )
                                    }
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = entry.displayName,
                                            color = if (isSelected) Indigo700 else Slate900,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                            fontSize = 13.5.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = entry.subtitle,
                                            color = Slate500,
                                            fontSize = 10.5.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    if (isSelected) {
                                        Spacer(Modifier.width(8.dp))
                                        Image(
                                            imageVector = Win11Icons.StatusSuccess,
                                            contentDescription = null,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
