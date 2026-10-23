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
import androidx.compose.foundation.layout.imePadding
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
import androidx.compose.material.icons.automirrored.outlined.Undo
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.loopy.app.data.Offer
import com.loopy.app.data.OfferDirection
import com.loopy.app.data.OfferStatus
import com.loopy.app.data.Product
import com.loopy.app.data.SampleData
import com.loopy.app.ui.components.EmptyState
import com.loopy.app.ui.components.GhostTextButton
import com.loopy.app.ui.components.LoopyAvatar
import com.loopy.app.ui.components.LoopyCard
import com.loopy.app.ui.components.LoopyDivider
import com.loopy.app.ui.components.LoopyOutlinedField
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.LoopyTabs
import com.loopy.app.ui.components.LoopyTopBar
import com.loopy.app.ui.components.PrimaryButton
import com.loopy.app.ui.components.ProductArtwork
import com.loopy.app.ui.components.SecondaryButton
import com.loopy.app.ui.components.formatKm
import com.loopy.app.ui.components.formatKmShort
import com.loopy.app.ui.components.loopyClickable
import com.loopy.app.ui.state.LoopyState
import kotlin.math.roundToInt

private data class StatusVisual(
    val icon: ImageVector,
    val container: Color,
    val content: Color,
    val description: String
)

private data class OfferActionSet(
    val primaryText: String,
    val primaryAction: () -> Unit,
    val secondaryText: String?,
    val secondaryAction: (() -> Unit)?
)

@Composable
private fun statusVisual(status: OfferStatus): StatusVisual = when (status) {
    OfferStatus.PENDING -> StatusVisual(
        icon = Icons.Outlined.Schedule,
        container = MaterialTheme.colorScheme.secondaryContainer,
        content = MaterialTheme.colorScheme.onSecondaryContainer,
        description = "Ponuda je poslana i čeka odgovor. Vrijedi 48 sati."
    )
    OfferStatus.ACCEPTED -> StatusVisual(
        icon = Icons.Outlined.CheckCircle,
        container = MaterialTheme.colorScheme.primaryContainer,
        content = MaterialTheme.colorScheme.onPrimaryContainer,
        description = "Ponuda je prihvaćena. Dogovor je spreman za sljedeći korak."
    )
    OfferStatus.DECLINED -> StatusVisual(
        icon = Icons.Outlined.Cancel,
        container = MaterialTheme.colorScheme.errorContainer,
        content = MaterialTheme.colorScheme.onErrorContainer,
        description = "Ponuda je odbijena. Pošalji novu ili se javi prodavcu."
    )
    OfferStatus.WITHDRAWN -> StatusVisual(
        icon = Icons.AutoMirrored.Outlined.Undo,
        container = MaterialTheme.colorScheme.surfaceVariant,
        content = MaterialTheme.colorScheme.onSurfaceVariant,
        description = "Ponuda je povučena. Možeš poslati novu kad god želiš."
    )
}

@Composable
fun OffersScreen(
    state: LoopyState,
    onBack: () -> Unit,
    onOpenOffer: (String) -> Unit
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val direction = if (selectedTab == 0) OfferDirection.SENT else OfferDirection.RECEIVED
    val sentCount = state.offers.count { it.direction == OfferDirection.SENT }
    val receivedCount = state.offers.count { it.direction == OfferDirection.RECEIVED }
    val visibleOffers = state.offers.filter { it.direction == direction }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        item(key = "top-bar") {
            LoopyTopBar(
                title = "Ponude",
                onBack = onBack
            )
        }

        item(key = "intro") {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                Text(
                    text = "Tvoje ponude, na jednom mjestu.",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Prati odgovore, pregovaraj i završi kupovinu bez stresa.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item(key = "tabs") {
            LoopyTabs(
                items = listOf(
                    "Poslane ($sentCount)",
                    "Primljene ($receivedCount)"
                ),
                selectedIndex = selectedTab,
                onSelect = { selectedTab = it },
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
            )
        }

        if (visibleOffers.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    icon = Icons.Outlined.LocalOffer,
                    title = if (selectedTab == 0) "Nema poslanih ponuda" else "Nema primljenih ponuda",
                    message = if (selectedTab == 0) {
                        "Kada pronađeš komad, pošalji ponudu i prati odgovor prodavca ovdje."
                    } else {
                        "Kada neko pošalje ponudu za tvoj artikal, pojavit će se ovdje."
                    }
                )
            }
        } else {
            items(visibleOffers, key = { it.id }) { offer ->
                val product = SampleData.productById(offer.productId)
                OfferCard(
                    offer = offer,
                    product = product,
                    onClick = { onOpenOffer(offer.id) },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun OfferCard(
    offer: Offer,
    product: Product?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val status = statusVisual(offer.status)
    LoopyCard(
        modifier = modifier.loopyClickable(onClick = onClick),
        contentPadding = PaddingValues(14.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            if (product != null) {
                ProductArtwork(
                    product = product,
                    modifier = Modifier.size(64.dp),
                    cornerRadius = 14.dp,
                    iconSize = 26.dp,
                    showBrand = false
                )
                Spacer(Modifier.width(12.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (offer.direction == OfferDirection.SENT) {
                            "Za: ${offer.receiverName}"
                        } else {
                            "Od: ${offer.senderName}"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    LoopyPill(
                        text = offer.status.label,
                        leadingIcon = status.icon,
                        containerColor = status.container,
                        contentColor = status.content
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = offer.productTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = formatKm(offer.amount),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "od ${formatKm(offer.listPrice)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = offer.createdAt,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun OfferDetailScreen(
    offerId: String,
    state: LoopyState,
    onBack: () -> Unit,
    onOpenChat: (String) -> Unit,
    onOpenProduct: (String) -> Unit,
    onCreateOffer: (String) -> Unit,
    onCheckout: (Product) -> Unit
) {
    val offer = state.offers.firstOrNull { it.id == offerId }
    val product = offer?.let { SampleData.productById(it.productId) }

    if (offer == null || product == null) {
        Column(modifier = Modifier.fillMaxSize()) {
            LoopyTopBar(title = "Detalji ponude", onBack = onBack)
            EmptyState(
                icon = Icons.Outlined.LocalOffer,
                title = "Ponuda nije pronađena",
                message = "Ova ponuda više nije dostupna.",
                actionText = "Nazad na ponude",
                onAction = onBack
            )
        }
        return
    }

    val status = statusVisual(offer.status)

    fun openChat() {
        val otherName = if (offer.direction == OfferDirection.SENT) {
            offer.receiverName
        } else {
            offer.senderName
        }
        val conversationId = state.openConversationWith(otherName, product)
        onOpenChat(conversationId)
    }

    val actions = when {
        offer.direction == OfferDirection.RECEIVED && offer.status == OfferStatus.PENDING -> {
            OfferActionSet(
                primaryText = "Prihvati ponudu",
                primaryAction = { state.updateOfferStatus(offer.id, OfferStatus.ACCEPTED) },
                secondaryText = "Odbij ponudu",
                secondaryAction = { state.updateOfferStatus(offer.id, OfferStatus.DECLINED) }
            )
        }
        offer.direction == OfferDirection.SENT && offer.status == OfferStatus.PENDING -> {
            OfferActionSet(
                primaryText = "Pošalji poruku",
                primaryAction = { openChat() },
                secondaryText = "Povuci ponudu",
                secondaryAction = { state.updateOfferStatus(offer.id, OfferStatus.WITHDRAWN) }
            )
        }
        offer.status == OfferStatus.ACCEPTED && offer.direction == OfferDirection.SENT -> {
            OfferActionSet(
                primaryText = "Nastavi na plaćanje",
                primaryAction = { onCheckout(product) },
                secondaryText = "Pošalji poruku",
                secondaryAction = { openChat() }
            )
        }
        offer.status == OfferStatus.ACCEPTED && offer.direction == OfferDirection.RECEIVED -> {
            OfferActionSet(
                primaryText = "Pošalji poruku",
                primaryAction = { openChat() },
                secondaryText = null,
                secondaryAction = null
            )
        }
        else -> {
            OfferActionSet(
                primaryText = "Pošalji novu ponudu",
                primaryAction = { onCreateOffer(product.id) },
                secondaryText = "Pošalji poruku",
                secondaryAction = { openChat() }
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 118.dp)
        ) {
            item(key = "top-bar") {
                LoopyTopBar(
                    title = "Detalji ponude",
                    onBack = onBack
                )
            }

            item(key = "status") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(status.container)
                        .padding(18.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.65f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = status.icon,
                                contentDescription = null,
                                tint = status.content,
                                modifier = Modifier.size(23.dp)
                            )
                        }
                        Spacer(Modifier.width(13.dp))
                        Column {
                            Text(
                                text = offer.status.label,
                                style = MaterialTheme.typography.titleLarge,
                                color = status.content
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = status.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = status.content.copy(alpha = 0.78f)
                            )
                        }
                    }
                }
            }

            item(key = "product") {
                LoopyCard(
                    modifier = Modifier
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                        .loopyClickable { onOpenProduct(product.id) },
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ProductArtwork(
                            product = product,
                            modifier = Modifier.size(64.dp),
                            cornerRadius = 14.dp,
                            iconSize = 26.dp,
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
                            Text(
                                text = "${product.size} · ${product.condition} · ${product.brand}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = formatKm(product.price),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            item(key = "amounts") {
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "Sažetak ponude",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(10.dp))
                    SummaryRow(
                        label = "Iznos ponude",
                        value = formatKm(offer.amount),
                        emphasise = true
                    )
                    LoopyDivider()
                    SummaryRow(
                        label = "Cijena artikla",
                        value = formatKm(offer.listPrice)
                    )
                    LoopyDivider()
                    SummaryRow(
                        label = "Razlika",
                        value = formatKm((offer.listPrice - offer.amount).coerceAtLeast(0.0))
                    )
                }
            }

            item(key = "message") {
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "Poruka uz ponudu",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "„${offer.message}“",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = offer.createdAt,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item(key = "participants") {
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "Učesnici",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(12.dp))
                    ParticipantRow(
                        label = "Pošiljalac",
                        name = offer.senderName
                    )
                    Spacer(Modifier.height(10.dp))
                    ParticipantRow(
                        label = "Primalac",
                        name = offer.receiverName
                    )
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
                val secondaryAction = actions.secondaryAction
                val secondaryText = actions.secondaryText
                if (secondaryText != null && secondaryAction != null) {
                    SecondaryButton(
                        text = secondaryText,
                        onClick = secondaryAction,
                        modifier = Modifier.weight(1f)
                    )
                }
                PrimaryButton(
                    text = actions.primaryText,
                    onClick = actions.primaryAction,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SummaryRow(
    label: String,
    value: String,
    emphasise: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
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
            style = if (emphasise) {
                MaterialTheme.typography.titleMedium
            } else {
                MaterialTheme.typography.labelLarge
            },
            fontWeight = if (emphasise) FontWeight.Bold else FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun ParticipantRow(
    label: String,
    name: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        LoopyAvatar(name = name, size = 34.dp)
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = name,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun CreateOfferScreen(
    product: Product,
    state: LoopyState,
    onBack: () -> Unit,
    onSent: (String) -> Unit
) {
    var amountText by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    var attempted by remember { mutableStateOf(false) }
    val amount = amountText.replace(',', '.').toDoubleOrNull()
    val amountValid = amount != null && amount > 0.0 && amount <= product.price
    val amountError = when {
        !attempted -> null
        amount == null -> "Unesi iznos ponude."
        amount <= 0.0 -> "Iznos mora biti veći od nule."
        amount > product.price -> "Ponuda ne može biti veća od cijene artikla."
        else -> null
    }
    val suggestions = remember(product.id) {
        listOf(0.9, 0.8, 0.7)
            .map { (product.price * it).roundToInt().toDouble() }
            .distinct()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        item(key = "top-bar") {
            LoopyTopBar(
                title = "Pošalji ponudu",
                onBack = onBack
            )
        }

        item(key = "intro") {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                Text(
                    text = "Dogovori se direktno.",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Predloži cijenu koja ti odgovara. Prodavac može prihvatiti, odbiti ili poslati protuponudu.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item(key = "product") {
            LoopyCard(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                contentPadding = PaddingValues(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ProductArtwork(
                        product = product,
                        modifier = Modifier.size(66.dp),
                        cornerRadius = 14.dp,
                        iconSize = 26.dp,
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
                        Text(
                            text = "${product.size} · ${product.condition} · ${product.seller.name}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = formatKm(product.price),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        item(key = "amount") {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                LoopyOutlinedField(
                    value = amountText,
                    onValueChange = { newValue ->
                        amountText = newValue
                            .filter { it.isDigit() || it == ',' || it == '.' }
                            .take(8)
                    },
                    label = "Tvoja ponuda",
                    placeholder = "npr. 100",
                    leadingIcon = Icons.Outlined.LocalOffer,
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Next,
                    error = amountError
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Cijena artikla: ${formatKm(product.price)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Brzi izbor",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(suggestions, key = { it }) { suggestion ->
                        LoopyPill(
                            text = formatKmShort(suggestion),
                            containerColor = if (amount == suggestion) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            contentColor = if (amount == suggestion) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.loopyClickable {
                                amountText = suggestion.roundToInt().toString()
                            }
                        )
                    }
                }
            }
        }

        item(key = "message") {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                LoopyOutlinedField(
                    value = message,
                    onValueChange = { message = it },
                    label = "Poruka prodavcu (opcionalno)",
                    placeholder = "Npr. Mogu preuzeti sutra u centru.",
                    singleLine = false,
                    minLines = 3,
                    imeAction = ImeAction.Done
                )
            }
        }

        item(key = "info") {
            LoopyCard(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                contentPadding = PaddingValues(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = "Ponuda vrijedi 48 sati. Ako bude prihvaćena, obje strane dobijaju obavještenje.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item(key = "submit") {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                PrimaryButton(
                    text = "Pošalji ponudu",
                    onClick = {
                        attempted = true
                        if (amount != null && amountValid) {
                            val offer = state.createOffer(
                                product = product,
                                amount = amount,
                                message = message
                            )
                            onSent(offer.id)
                        }
                    }
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    GhostTextButton(
                        text = "Odustani",
                        onClick = onBack
                    )
                }
            }
        }
    }
}
