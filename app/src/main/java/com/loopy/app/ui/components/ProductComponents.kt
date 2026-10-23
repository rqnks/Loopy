package com.loopy.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.DirectionsWalk
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.SportsSoccer
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.outlined.Watch
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.loopy.app.data.Product
import com.loopy.app.data.Seller
import com.loopy.app.ui.theme.LoopyRatingGold
import java.util.Locale

private val artworkPalettes = listOf(
    listOf(Color(0xFFF3D9C6), Color(0xFFE9BFA5)),
    listOf(Color(0xFFD8E3CF), Color(0xFFB7C9AA)),
    listOf(Color(0xFFD8DCEA), Color(0xFFB9C2DA)),
    listOf(Color(0xFFF1D6D6), Color(0xFFDDAFAF)),
    listOf(Color(0xFFE4DCCB), Color(0xFFC9B99C)),
    listOf(Color(0xFFCFDDE2), Color(0xFFA8C1C9)),
    listOf(Color(0xFFE7DBEC), Color(0xFFCBB7D6)),
    listOf(Color(0xFFE9E1D2), Color(0xFFD2C2A6))
)

internal fun productIcon(iconKey: String): ImageVector = when (iconKey) {
    "bag" -> Icons.Outlined.ShoppingBag
    "watch" -> Icons.Outlined.Watch
    "shoes" -> Icons.AutoMirrored.Outlined.DirectionsWalk
    "sport" -> Icons.Outlined.SportsSoccer
    else -> Icons.Outlined.Checkroom
}

@Composable
fun ProductArtwork(
    product: Product,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 18.dp,
    iconSize: Dp = 56.dp,
    showBrand: Boolean = true,
    contentDescription: String? = null
) {
    val palette = artworkPalettes[
        ((product.artStyle % artworkPalettes.size) + artworkPalettes.size) % artworkPalettes.size
    ]

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(Brush.linearGradient(palette))
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            drawCircle(
                color = Color.White.copy(alpha = 0.20f),
                radius = size.minDimension * 0.46f,
                center = Offset(size.width * 0.84f, size.height * 0.14f)
            )
            drawCircle(
                color = Color(0xFF272B35).copy(alpha = 0.05f),
                radius = size.minDimension * 0.55f,
                center = Offset(size.width * 0.12f, size.height * 0.96f)
            )
        }
        Icon(
            imageVector = productIcon(product.iconKey),
            contentDescription = contentDescription,
            tint = Color(0xFF272B35).copy(alpha = 0.45f),
            modifier = Modifier
                .align(Alignment.Center)
                .size(iconSize)
        )
        if (showBrand) {
            Text(
                text = product.brand.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 1.2.sp,
                color = Color(0xFF272B35).copy(alpha = 0.55f),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            )
        }
    }
}

@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.94f))
            .loopyClickable(onClick = onToggle),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isFavorite) {
                Icons.Filled.Favorite
            } else {
                Icons.Outlined.FavoriteBorder
            },
            contentDescription = if (isFavorite) {
                "Ukloni iz sačuvanog"
            } else {
                "Sačuvaj artikal"
            },
            tint = if (isFavorite) {
                MaterialTheme.colorScheme.secondary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
fun ProductCard(
    product: Product,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .loopyClickable(onClick = onClick)
            .padding(bottom = 4.dp)
    ) {
        Box {
            ProductArtwork(
                product = product,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.86f)
            )
            FavoriteButton(
                isFavorite = isFavorite,
                onToggle = onToggleFavorite,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            )
        }
        Spacer(Modifier.size(10.dp))
        Text(
            text = product.title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.size(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = formatKm(product.price),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = "· ${product.size}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = "${product.brand} · ${product.condition}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun ProductRowCard(
    product: Product,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
    showFavorite: Boolean = true
) {
    val shape = RoundedCornerShape(20.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape)
            .loopyClickable(onClick = onClick)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProductArtwork(
            product = product,
            modifier = Modifier.size(90.dp),
            cornerRadius = 14.dp,
            iconSize = 32.dp,
            showBrand = false
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = product.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.size(2.dp))
            Text(
                text = "${product.brand} · ${product.size} · ${product.condition}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.size(7.dp))
            Text(
                text = formatKm(product.price),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        if (showFavorite) {
            Spacer(Modifier.width(6.dp))
            FavoriteButton(
                isFavorite = isFavorite,
                onToggle = onToggleFavorite
            )
        }
    }
}

@Composable
fun SellerCard(
    seller: Seller,
    modifier: Modifier = Modifier
) {
    LoopyCard(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            LoopyAvatar(name = seller.name, size = 48.dp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = seller.name,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (seller.verified) {
                        Spacer(Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Outlined.Verified,
                            contentDescription = "Provjeren prodavac",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Spacer(Modifier.size(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = LoopyRatingGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(3.dp))
                    Text(
                        text = String.format(Locale.GERMANY, "%.1f", seller.rating) +
                            " · ${seller.reviews} ocjena",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "Član od ${seller.memberSince}. · ${seller.location}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            LoopyPill(text = "Provjeren")
        }
        Spacer(Modifier.size(12.dp))
        LoopyDivider()
        Spacer(Modifier.size(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Odgovara brzo",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocalShipping,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Šalje u 24 h",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
