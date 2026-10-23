package com.loopy.app.ui.screens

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.loopy.app.data.SampleData
import com.loopy.app.ui.components.CategoryChip
import com.loopy.app.ui.components.EmptyState
import com.loopy.app.ui.components.LoopyIconButton
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.LoopySearchField
import com.loopy.app.ui.components.ProductRowCard
import com.loopy.app.ui.components.loopyClickable
import com.loopy.app.ui.state.LoopyState

@Composable
fun SearchScreen(
    state: LoopyState,
    onOpenProduct: (String) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf("Sve") }
    var selectedCondition by rememberSaveable { mutableStateOf("Sve") }
    var sortBy by rememberSaveable { mutableStateOf("Najnovije") }
    var showFilters by rememberSaveable { mutableStateOf(false) }
    var sortExpanded by remember { mutableStateOf(false) }

    val results = SampleData.searchProducts(
        query = query,
        category = selectedCategory,
        condition = selectedCondition,
        sort = sortBy
    )

    fun resetFilters() {
        query = ""
        selectedCategory = "Sve"
        selectedCondition = "Sve"
        sortBy = "Najnovije"
    }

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
                        text = "Pretraži",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Pronađi svoj sljedeći komad.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                LoopyIconButton(
                    icon = Icons.Outlined.Tune,
                    contentDescription = if (showFilters) "Sakrij filtere" else "Prikaži filtere",
                    onClick = { showFilters = !showFilters },
                    containerColor = if (showFilters) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    },
                    tint = if (showFilters) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }

        item(key = "search-field") {
            LoopySearchField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        item(key = "categories") {
            Spacer(Modifier.height(14.dp))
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

        if (showFilters) {
            item(key = "filters") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 14.dp)
                ) {
                    Text(
                        text = "Stanje artikla",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(SampleData.conditions, key = { it }) { condition ->
                            CategoryChip(
                                label = condition,
                                selected = selectedCondition == condition,
                                onClick = { selectedCondition = condition }
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Aktivni filteri se primjenjuju odmah. Očisti ih ako želiš novi početak.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp),
                        horizontalArrangement = Arrangement.End
                    ) {
                        LoopyPill(
                            text = "Očisti filtere",
                            modifier = Modifier.loopyClickable(onClick = { resetFilters() })
                        )
                    }
                }
            }
        }

        item(key = "results-header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${
                        when {
                            results.size == 1 -> "1 artikal"
                            results.size in 2..4 -> "${results.size} artikla"
                            else -> "${results.size} artikala"
                        }
                    } pronađeno",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Box {
                    Row(
                        modifier = Modifier
                            .loopyClickable { sortExpanded = true },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = sortBy,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.width(2.dp))
                        Icon(
                            imageVector = Icons.Outlined.KeyboardArrowDown,
                            contentDescription = "Sortiraj",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    DropdownMenu(
                        expanded = sortExpanded,
                        onDismissRequest = { sortExpanded = false }
                    ) {
                        SampleData.sortOptions.forEach { option ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                },
                                onClick = {
                                    sortBy = option
                                    sortExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        if (results.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    icon = Icons.Outlined.SearchOff,
                    title = "Nema rezultata",
                    message = "Pokušaj promijeniti pretragu, kategoriju ili stanje artikla.",
                    actionText = "Očisti filtere",
                    onAction = { resetFilters() }
                )
            }
        } else {
            items(results, key = { it.id }) { product ->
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
