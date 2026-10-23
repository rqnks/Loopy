package com.loopy.app.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.loopy.app.data.Product
import com.loopy.app.data.SampleData
import com.loopy.app.ui.components.FavoriteButton
import com.loopy.app.ui.components.LoopyCard
import com.loopy.app.ui.components.LoopyDivider
import com.loopy.app.ui.components.LoopyIconButton
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.PrimaryButton
import com.loopy.app.ui.components.ProductArtwork
import com.loopy.app.ui.components.ProductCard
import com.loopy.app.ui.components.SecondaryButton
import com.loopy.app.ui.components.SellerCard
import com.loopy.app.ui.components.formatKm
import com.loopy.app.ui.state.LoopyState

@Composable
fun ProductDetailScreen(
    product: Product,
    state: LoopyState,
    onBack: () -> Unit,
    onBuy: () -> Unit,
    onMakeOffer: () -> Unit,
    onOpenProduct: (String) -> Unit
) {
    val context = LocalContext.current
    val carouselState = rememberLazyListState()
    val currentPage by remember {
        derivedStateOf { carouselState.firstVisibleItemIndex }
    }
    val isFavorite = state.isFavorite(product.id)
    val similarProducts = remember(product.id) {
        SampleData.products
            .filter {
                it.id != product.id &&
                    (it.category == product.category || it.audience == product.audience)
            }
            .take(6)
    }
    val tags = remember(product.id) {
        listOf(
            product.condition,
            "Veličina ${product.size}",
            product.category,
            product.brand
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 116.dp)
        ) {
            item(key = "gallery") {
                Box {
                    LazyRow(state = carouselState) {
                        items(count = 3, key = { "slide-$it" }) { index ->
                            ProductArtwork(
                                product = product.copy(artStyle = product.artStyle + index),
                                modifier = Modifier
                                    .fillParentMaxWidth()
                                    .height(340.dp),
                                cornerRadius = 0.dp,
                                iconSize = 112.dp
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LoopyIconButton(
                            icon = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Nazad",
                            onClick = onBack,
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            LoopyIconButton(
                                icon = Icons.Outlined.Share,
                                contentDescription = "Podijeli artikal",
                                onClick = {
                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            "${product.title} · ${formatKm(product.price)} na Loopy aplikaciji."
                                        )
                                    }
                                    context.startActivity(
                                        Intent.createChooser(shareIntent, "Podijeli artikal")
                                    )
                                },
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.width(8.dp))
                            FavoriteButton(
                                isFavorite = isFavorite,
                                onToggle = { state.toggleFavorite(product.id) }
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 14.dp)
                            .clip(RoundedCornerShape(50))
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.78f))
                            .padding(horizontal = 9.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(3) { index ->
                            Box(
                                modifier = Modifier
                                    .size(width = if (index == currentPage) 16.dp else 6.dp, height = 6.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (index == currentPage) {
                                            MaterialTheme.colorScheme.onSurface
                                        } else {
                                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.28f)
                                        }
                                    )
                            )
                        }
                    }
                }
            }

            item(key = "main-info") {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = product.title,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "${product.brand} · ${product.colorName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = formatKm(product.price),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Spacer(Modifier.height(14.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(tags, key = { it }) { tag ->
                            LoopyPill(text = tag)
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = product.location,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.width(12.dp))
                        Icon(
                            imageVector = Icons.Outlined.Schedule,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = product.postedAgo,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item(key = "seller") {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    SellerCard(seller = product.seller)
                }
            }

            item(key = "description") {
                Column(
                    modifier = Modifier.padding(
                        start = 20.dp,
                        end = 20.dp,
                        top = 24.dp
                    )
                ) {
                    Text(
                        text = "Opis",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = product.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item(key = "details") {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)) {
                    Text(
                        text = "Detalji",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(10.dp))
                    LoopyCard {
                        DetailRow(label = "Marka", value = product.brand)
                        DetailRow(label = "Veličina", value = product.size)
                        DetailRow(label = "Stanje", value = product.condition)
                        DetailRow(label = "Materijal", value = product.material)
                        DetailRow(label = "Boja", value = product.colorName, showDivider = false)
                    }
                }
            }

            item(key = "protection") {
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(13.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Security,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(21.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Zaštita kupca",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Tvoja kupovina je zaštićena. Ako nešto nije u redu, tu smo da pomognemo.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item(key = "similar-title") {
                Spacer(Modifier.height(26.dp))
                Text(
                    text = "Slični komadi",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            item(key = "similar-products") {
                Spacer(Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(similarProducts, key = { it.id }) { similar ->
                        ProductCard(
                            product = similar,
                            isFavorite = state.isFavorite(similar.id),
                            onClick = { onOpenProduct(similar.id) },
                            onToggleFavorite = { state.toggleFavorite(similar.id) },
                            modifier = Modifier.width(172.dp)
                        )
                    }
                }
            }
        }

        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SecondaryButton(
                    text = "Ponuda",
                    onClick = onMakeOffer,
                    leadingIcon = Icons.Outlined.LocalOffer,
                    modifier = Modifier.weight(1f)
                )
                PrimaryButton(
                    text = "Kupi odmah",
                    onClick = onBuy,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String,
    showDivider: Boolean = true
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (showDivider) {
            LoopyDivider()
        }
    }
}
