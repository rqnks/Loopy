package com.loopy.app.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.loopy.app.data.SampleData
import com.loopy.app.ui.components.CategoryChip
import com.loopy.app.ui.components.HangerMark
import com.loopy.app.ui.components.LoopyAvatar
import com.loopy.app.ui.components.LoopyIconButton
import com.loopy.app.ui.components.LoopyLogoSmall
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.LoopySearchBarButton
import com.loopy.app.ui.components.ProductCard
import com.loopy.app.ui.components.SectionHeader
import com.loopy.app.ui.components.loopyClickable
import com.loopy.app.ui.state.LoopyState

@Composable
fun HomeScreen(
    state: LoopyState,
    onOpenSearch: () -> Unit,
    onOpenMessages: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenProduct: (String) -> Unit
) {
    var selectedCategory by rememberSaveable { mutableStateOf("Sve") }
    val filteredProducts = SampleData.productsForCategory(selectedCategory)
    val newProducts = filteredProducts.take(6)
    val recommended = filteredProducts.reversed()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        item(key = "header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                LoopyLogoSmall()
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LoopyIconButton(
                        icon = Icons.Outlined.Notifications,
                        contentDescription = "Poruke i obavještenja",
                        onClick = onOpenMessages
                    )
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .loopyClickable(onClick = onOpenProfile)
                    ) {
                        LoopyAvatar(
                            name = state.currentUser.fullName,
                            size = 38.dp
                        )
                    }
                }
            }
        }

        item(key = "greeting") {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Spacer(Modifier.height(14.dp))
                Text(
                    text = "Zdravo, ${state.currentUser.fullName.substringBefore(" ")}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Pronađi svoj sljedeći omiljeni komad.",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Provjereni komadi, nove priče i moda koja ne završava u ormaru.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item(key = "search") {
            Spacer(Modifier.height(18.dp))
            LoopySearchBarButton(
                placeholder = "Pretraži artikle, brendove, boje...",
                onClick = onOpenSearch,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        item(key = "categories") {
            Spacer(Modifier.height(18.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(SampleData.categories, key = { it.id }) { category ->
                    CategoryChip(
                        label = category.label,
                        selected = selectedCategory == category.label,
                        onClick = { selectedCategory = category.label }
                    )
                }
            }
        }

        item(key = "banner") {
            Spacer(Modifier.height(22.dp))
            HomeBanner(
                onClick = { selectedCategory = "Jakne" },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        item(key = "new-title") {
            Spacer(Modifier.height(26.dp))
            SectionHeader(
                title = "Novo na Loopy",
                action = "Prikaži sve",
                onAction = onOpenSearch,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        item(key = "new-products") {
            Spacer(Modifier.height(12.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(newProducts, key = { it.id }) { product ->
                    ProductCard(
                        product = product,
                        isFavorite = state.isFavorite(product.id),
                        onClick = { onOpenProduct(product.id) },
                        onToggleFavorite = { state.toggleFavorite(product.id) },
                        modifier = Modifier.width(172.dp)
                    )
                }
            }
        }

        item(key = "recommended-title") {
            Spacer(Modifier.height(28.dp))
            SectionHeader(
                title = "Preporučeno za tebe",
                action = if (selectedCategory == "Sve") null else "Sve",
                onAction = if (selectedCategory == "Sve") null else {
                    { selectedCategory = "Sve" }
                },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        items(
            items = recommended.chunked(2),
            key = { row -> "recommended-${row.first().id}" }
        ) { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                row.forEach { product ->
                    ProductCard(
                        product = product,
                        isFavorite = state.isFavorite(product.id),
                        onClick = { onOpenProduct(product.id) },
                        onToggleFavorite = { state.toggleFavorite(product.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (row.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        item(key = "footer") {
            Spacer(Modifier.height(20.dp))
            Text(
                text = "Malo je bolje kad je i malo kružno.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
private fun HomeBanner(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.secondaryContainer
                    )
                )
            )
            .loopyClickable(onClick = onClick)
            .padding(20.dp)
    ) {
        HangerMark(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(104.dp)
                .graphicsLayer { alpha = 0.28f }
        )
        Column(modifier = Modifier.fillMaxWidth(0.74f)) {
            LoopyPill(
                text = "Sezona slojeva",
                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                contentColor = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Jakne koje pričaju tvoju priču.",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Stari komadi, novi početak. Pronađi svoj sloj za hladne dane.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.72f)
            )
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Pogledaj jakne",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
