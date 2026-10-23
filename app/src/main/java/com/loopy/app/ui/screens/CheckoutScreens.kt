package com.loopy.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.loopy.app.data.Address
import com.loopy.app.data.SampleData
import com.loopy.app.ui.components.GhostTextButton
import com.loopy.app.ui.components.LoopyCard
import com.loopy.app.ui.components.LoopyDivider
import com.loopy.app.ui.components.LoopyOutlinedField
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.LoopyTopBar
import com.loopy.app.ui.components.PrimaryButton
import com.loopy.app.ui.components.ProductArtwork
import com.loopy.app.ui.components.SecondaryButton
import com.loopy.app.ui.components.SelectionOption
import com.loopy.app.ui.components.formatKm
import com.loopy.app.ui.state.LoopyState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun CheckoutScreen(
    state: LoopyState,
    onBack: () -> Unit,
    onEditAddress: () -> Unit,
    onContinue: () -> Unit
) {
    val product = state.selectedProduct

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LoopyTopBar(
            title = "Plaćanje i dostava",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            item(key = "steps") {
                CheckoutSteps(activeStep = 0)
            }

            item(key = "product") {
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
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
                                text = "Prodavac: ${product.seller.name}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = formatKm(product.price),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item(key = "address-title") {
                SectionTitle(text = "Adresa dostave")
            }

            item(key = "address") {
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.LocationOn,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = state.deliveryAddress.fullName,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = state.deliveryAddress.street,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${state.deliveryAddress.postalCode} ${state.deliveryAddress.city}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        GhostTextButton(
                            text = "Promijeni",
                            onClick = onEditAddress
                        )
                    }
                }
            }

            item(key = "delivery-title") {
                SectionTitle(text = "Način dostave")
            }

            items(SampleData.deliveryOptions, key = { it.title }) { option ->
                SelectionOption(
                    title = option.title,
                    description = option.description,
                    selected = state.deliveryMethod == option.title,
                    onClick = { state.deliveryMethod = option.title },
                    trailingText = if (option.price == 0.0) "Besplatno" else formatKm(option.price),
                    leadingIcon = Icons.Outlined.Home,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }

            item(key = "payment-title") {
                SectionTitle(text = "Način plaćanja")
            }

            items(SampleData.paymentOptions, key = { it.title }) { option ->
                SelectionOption(
                    title = option.title,
                    description = option.description,
                    selected = state.paymentMethod == option.title,
                    onClick = { state.paymentMethod = option.title },
                    leadingIcon = paymentIcon(option.iconKey),
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }

            item(key = "summary") {
                SectionTitle(text = "Sažetak")
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    CheckoutSummaryRow(
                        label = "Cijena artikla",
                        value = formatKm(product.price)
                    )
                    LoopyDivider()
                    CheckoutSummaryRow(
                        label = "Dostava",
                        value = if (state.deliveryFee() == 0.0) {
                            "Besplatno"
                        } else {
                            formatKm(state.deliveryFee())
                        }
                    )
                    LoopyDivider()
                    CheckoutSummaryRow(
                        label = "Zaštita kupca",
                        value = "Uključeno"
                    )
                    LoopyDivider()
                    CheckoutSummaryRow(
                        label = "Ukupno",
                        value = formatKm(state.orderTotal()),
                        emphasise = true
                    )
                }
            }

            item(key = "trust") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Security,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Podaci su zaštićeni. Plaćanje se obrađuje sigurno.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Ukupno",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = formatKm(state.orderTotal()),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(Modifier.height(10.dp))
                PrimaryButton(
                    text = "Nastavi na plaćanje",
                    onClick = onContinue
                )
            }
        }
    }
}

@Composable
private fun CheckoutSteps(activeStep: Int) {
    val steps = listOf("Adresa", "Dostava", "Plaćanje")
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        steps.forEachIndexed { index, label ->
            val isActive = index == activeStep
            val isDone = index < activeStep
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(50))
                    .background(
                        when {
                            isActive -> MaterialTheme.colorScheme.primaryContainer
                            isDone -> MaterialTheme.colorScheme.surface
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                    )
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(
                            if (isActive) {
                                MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.14f)
                            } else {
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${index + 1}",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isActive) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
                Spacer(Modifier.width(5.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isActive) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
    )
}

@Composable
private fun CheckoutSummaryRow(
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
fun AddressScreen(
    initialAddress: Address,
    onBack: () -> Unit,
    onSaved: (Address) -> Unit
) {
    var fullName by rememberSaveable { mutableStateOf(initialAddress.fullName) }
    var street by rememberSaveable { mutableStateOf(initialAddress.street) }
    var city by rememberSaveable { mutableStateOf(initialAddress.city) }
    var postalCode by rememberSaveable { mutableStateOf(initialAddress.postalCode) }
    var phone by rememberSaveable { mutableStateOf(initialAddress.phone) }
    var attempted by remember { mutableStateOf(false) }

    fun save() {
        attempted = true
        if (
            fullName.isNotBlank() &&
            street.isNotBlank() &&
            city.isNotBlank() &&
            postalCode.isNotBlank() &&
            phone.isNotBlank()
        ) {
            onSaved(
                Address(
                    fullName = fullName.trim(),
                    street = street.trim(),
                    city = city.trim(),
                    postalCode = postalCode.trim(),
                    phone = phone.trim()
                )
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LoopyTopBar(
            title = "Adresa dostave",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
        ) {
            item(key = "intro") {
                Text(
                    text = "Gdje da dostavimo tvoj novi komad?",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Adresa se koristi samo za dostavu i dijeli se isključivo sa prodavcem.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(16.dp))
            }

            item(key = "full-name") {
                LoopyOutlinedField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = "Ime i prezime",
                    placeholder = "npr. Sanjin Lugić",
                    leadingIcon = Icons.Outlined.Person,
                    error = if (attempted && fullName.isBlank()) "Unesi ime i prezime." else null
                )
                Spacer(Modifier.height(12.dp))
            }

            item(key = "street") {
                LoopyOutlinedField(
                    value = street,
                    onValueChange = { street = it },
                    label = "Adresa",
                    placeholder = "Ulica i broj",
                    leadingIcon = Icons.Outlined.Home,
                    error = if (attempted && street.isBlank()) "Unesi ulicu i broj." else null
                )
                Spacer(Modifier.height(12.dp))
            }

            item(key = "city") {
                LoopyOutlinedField(
                    value = city,
                    onValueChange = { city = it },
                    label = "Grad",
                    placeholder = "npr. Sarajevo",
                    leadingIcon = Icons.Outlined.LocationOn,
                    error = if (attempted && city.isBlank()) "Unesi grad." else null
                )
                Spacer(Modifier.height(12.dp))
            }

            item(key = "postal") {
                LoopyOutlinedField(
                    value = postalCode,
                    onValueChange = { postalCode = it.filter { char -> char.isDigit() }.take(5) },
                    label = "Poštanski broj",
                    placeholder = "npr. 71000",
                    keyboardType = KeyboardType.Number,
                    error = if (attempted && postalCode.isBlank()) "Unesi poštanski broj." else null
                )
                Spacer(Modifier.height(12.dp))
            }

            item(key = "phone") {
                LoopyOutlinedField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = "Telefon",
                    placeholder = "npr. 061 123 456",
                    leadingIcon = Icons.Outlined.Phone,
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Done,
                    error = if (attempted && phone.isBlank()) "Unesi broj telefona." else null
                )
                Spacer(Modifier.height(16.dp))
            }

            item(key = "note") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Security,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Tvoji podaci ostaju privatni.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(8.dp))
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp
        ) {
            PrimaryButton(
                text = "Sačuvaj adresu",
                onClick = { save() },
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun PaymentScreen(
    state: LoopyState,
    onBack: () -> Unit,
    onPaid: () -> Unit
) {
    var processing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val product = state.selectedProduct
    val total = state.orderTotal()

    BackHandler(enabled = processing) { }

    fun pay() {
        if (processing) return
        processing = true
        scope.launch {
            delay(1300)
            state.newOrderNumber()
            onPaid()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LoopyTopBar(
            title = "Plaćanje",
            onBack = {
                if (!processing) onBack()
            }
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            item(key = "steps") {
                CheckoutSteps(activeStep = 2)
            }

            item(key = "intro") {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                    Text(
                        text = "Posljednji korak.",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Provjeri podatke i potvrdi svoju kupovinu.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item(key = "method-title") {
                SectionTitle(text = "Odabrani način plaćanja")
            }

            item(key = "methods") {
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = paymentIcon(
                                    SampleData.paymentOptions
                                        .firstOrNull { it.title == state.paymentMethod }
                                        ?.iconKey
                                        ?: "card"
                                ),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(21.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (state.paymentMethod) {
                                    "Kartica" -> "Visa •••• 4242"
                                    "PayPal" -> "PayPal · ${state.currentUser.email}"
                                    else -> "Plaćanje pri dostavi"
                                },
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = when (state.paymentMethod) {
                                    "Kartica" -> "Ističe 12/28 · Sačuvana kartica"
                                    "PayPal" -> "Sigurno plaćanje online"
                                    else -> "Pripremi tačan iznos pri preuzimanju"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        LoopyPill(
                            text = "Sigurno",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            item(key = "change-title") {
                SectionTitle(text = "Promijeni način plaćanja")
            }

            items(SampleData.paymentOptions, key = { it.title }) { option ->
                SelectionOption(
                    title = option.title,
                    description = option.description,
                    selected = state.paymentMethod == option.title,
                    onClick = { state.paymentMethod = option.title },
                    leadingIcon = paymentIcon(option.iconKey),
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }

            item(key = "summary") {
                SectionTitle(text = "Sažetak narudžbe")
                LoopyCard(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    CheckoutSummaryRow(
                        label = product.title,
                        value = formatKm(product.price)
                    )
                    LoopyDivider()
                    CheckoutSummaryRow(
                        label = "Dostava · ${state.deliveryMethod}",
                        value = if (state.deliveryFee() == 0.0) {
                            "Besplatno"
                        } else {
                            formatKm(state.deliveryFee())
                        }
                    )
                    LoopyDivider()
                    CheckoutSummaryRow(
                        label = "Ukupno",
                        value = formatKm(total),
                        emphasise = true
                    )
                }
            }

            item(key = "address") {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Dostava na adresu",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "${state.deliveryAddress.fullName}, ${state.deliveryAddress.street}, " +
                            "${state.deliveryAddress.postalCode} ${state.deliveryAddress.city}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            item(key = "secure-note") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Security,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Kupovina je zaštićena do trenutka dostave.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Ukupno",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = formatKm(total),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(Modifier.height(10.dp))
                if (processing) {
                    Button(
                        onClick = {},
                        enabled = false,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            disabledContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            disabledContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(19.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(Modifier.width(9.dp))
                        Text(
                            text = "Obrađujem plaćanje...",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                } else {
                    PrimaryButton(
                        text = if (state.paymentMethod == "Pouzećem") {
                            "Potvrdi narudžbu"
                        } else {
                            "Plati ${formatKm(total)}"
                        },
                        onClick = { pay() }
                    )
                }
            }
        }
    }
}

@Composable
fun OrderSuccessScreen(
    state: LoopyState,
    onContinueShopping: () -> Unit,
    onOpenMessages: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }
    val checkScale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.55f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "successScale"
    )
    val product = state.selectedProduct

    BackHandler(onBack = onContinueShopping)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item(key = "icon") {
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .graphicsLayer {
                        scaleX = checkScale
                        scaleY = checkScale
                    }
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(54.dp)
                )
            }
        }

        item(key = "title") {
            Spacer(Modifier.height(22.dp))
            Text(
                text = "Hvala na kupovini!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Tvoja narudžba je potvrđena. Prodavac je obaviješten i javit će se u vezi sa dostavom.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(12.dp))
            LoopyPill(
                text = "Broj narudžbe ${state.lastOrderNumber}",
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        item(key = "product") {
            Spacer(Modifier.height(24.dp))
            LoopyCard(contentPadding = PaddingValues(12.dp)) {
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
                            text = "${product.brand} · ${product.size}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = formatKm(product.price),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item(key = "details") {
            Spacer(Modifier.height(12.dp))
            LoopyCard(contentPadding = PaddingValues(16.dp)) {
                CheckoutSummaryRow(
                    label = "Dostava",
                    value = state.deliveryMethod
                )
                LoopyDivider()
                CheckoutSummaryRow(
                    label = "Plaćanje",
                    value = state.paymentMethod
                )
                LoopyDivider()
                CheckoutSummaryRow(
                    label = "Ukupno",
                    value = formatKm(state.orderTotal()),
                    emphasise = true
                )
                LoopyDivider()
                Text(
                    text = "${state.deliveryAddress.street}, ${state.deliveryAddress.postalCode} ${state.deliveryAddress.city}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
        }

        item(key = "buttons") {
            Spacer(Modifier.height(24.dp))
            PrimaryButton(
                text = "Nastavi kupovinu",
                onClick = onContinueShopping
            )
            Spacer(Modifier.height(10.dp))
            SecondaryButton(
                text = "Vidi poruke",
                onClick = onOpenMessages
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Potvrda narudžbe poslana je na ${state.currentUser.email}.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(12.dp))
        }
    }
}

private fun paymentIcon(iconKey: String): ImageVector = when (iconKey) {
    "cash" -> Icons.Outlined.Payments
    "paypal" -> Icons.Outlined.AccountBalanceWallet
    else -> Icons.Outlined.CreditCard
}
