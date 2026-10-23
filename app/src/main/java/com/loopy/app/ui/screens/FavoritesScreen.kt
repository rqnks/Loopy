package com.loopy.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.loopy.app.ui.components.EmptyState
import com.loopy.app.ui.components.GhostTextButton
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.ProductRowCard
import com.loopy.app.ui.state.LoopyState

@Composable
fun FavoritesScreen(
    state: LoopyState,
    onOpenProduct: (String) -> Unit,
    onOpenSearch: () -> Unit
) {
    val favorites = state.favoriteProducts

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        item(key = "header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Sačuvano",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Komadi koji su ti zapeli za oko.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                LoopyPill(
                    text = when (favorites.size) {
                        1 -> "1 komad"
                        in 2..4 -> "${favorites.size} komada"
                        else -> "${favorites.size} komada"
                    }
                )
            }
        }

        if (favorites.isEmpty()) {
            item(key = "empty") {
                Spacer(Modifier.width(1.dp))
                EmptyState(
                    icon = Icons.Outlined.FavoriteBorder,
                    title = "Još nema sačuvanih komada",
                    message = "Dodirni srce na artiklu koji ti se sviđa i pronađi ga ovdje kasnije.",
                    actionText = "Istraži artikle",
                    onAction = onOpenSearch
                )
            }
        } else {
            item(key = "actions") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Tvoj izbor, sačuvan na jednom mjestu.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    GhostTextButton(
                        text = "Očisti sve",
                        onClick = { state.favoriteIds.clear() }
                    )
                }
            }

            items(favorites, key = { it.id }) { product ->
                ProductRowCard(
                    product = product,
                    isFavorite = state.isFavorite(product.id),
                    onClick = { onOpenProduct(product.id) },
                    onToggleFavorite = { state.toggleFavorite(product.id) },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
            }
        }
    }
}
