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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.loopy.app.data.SampleData
import com.loopy.app.data.UserProfile
import com.loopy.app.ui.components.GhostTextButton
import com.loopy.app.ui.components.LoopyAvatar
import com.loopy.app.ui.components.LoopyCard
import com.loopy.app.ui.components.LoopyDivider
import com.loopy.app.ui.components.LoopyOutlinedField
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.LoopySwitchRow
import com.loopy.app.ui.components.SectionHeader
import com.loopy.app.ui.components.loopyClickable
import com.loopy.app.ui.state.LoopyState
import java.util.Locale

@Composable
fun ProfileScreen(
    state: LoopyState,
    onOpenOffers: () -> Unit,
    onOpenFavorites: () -> Unit,
    onOpenMessages: () -> Unit,
    onOpenAddress: () -> Unit,
    onLogout: () -> Unit
) {
    var showEditDialog by remember { mutableStateOf(false) }
    var showPaymentDialog by remember { mutableStateOf(false) }
    var showSupportDialog by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }
    val unreadMessages = state.conversations.sumOf { it.unreadCount }
    val pendingOffers = state.pendingReceivedOffers
    val pendingOffersSubtitle = when {
        pendingOffers == 0 -> "Prati poslane i primljene ponude"
        pendingOffers == 1 -> "1 ponuda čeka tvoj odgovor"
        pendingOffers in 2..4 -> "$pendingOffers ponude čekaju tvoj odgovor"
        else -> "$pendingOffers ponuda čeka tvoj odgovor"
    }
    val unreadMessagesSubtitle = when {
        unreadMessages == 0 -> "Svi razgovori su pročitani"
        unreadMessages == 1 -> "1 nepročitana poruka"
        unreadMessages in 2..4 -> "$unreadMessages nepročitane poruke"
        else -> "$unreadMessages nepročitanih poruka"
    }
    val favoriteCountLabel = if (state.favoriteIds.size == 1) {
        "1 komad u tvom izboru"
    } else {
        "${state.favoriteIds.size} komada u tvom izboru"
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
                        text = "Profil",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Tvoj loopy kutak.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                LoopyPill(
                    text = "Aktivan",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        item(key = "user-card") {
            LoopyCard(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                contentPadding = PaddingValues(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LoopyAvatar(
                        name = state.currentUser.fullName,
                        size = 68.dp
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = state.currentUser.fullName,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = state.currentUser.email,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "${state.currentUser.city} · Član od ${state.currentUser.memberSince}.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LoopyPill(
                        text = "Provjeren prodavac",
                        leadingIcon = Icons.Outlined.Verified,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(Modifier.weight(1f))
                    GhostTextButton(
                        text = "Uredi profil",
                        onClick = { showEditDialog = true }
                    )
                }
                Spacer(Modifier.height(14.dp))
                LoopyDivider()
                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ProfileStat(
                        value = state.currentUser.sales.toString(),
                        label = "Prodaja",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStat(
                        value = String.format(
                            Locale.GERMANY,
                            "%.1f",
                            state.currentUser.rating
                        ),
                        label = "Ocjena",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStat(
                        value = state.favoriteIds.size.toString(),
                        label = "Sačuvano",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item(key = "activity-title") {
            Spacer(Modifier.height(14.dp))
            SectionHeader(
                title = "Moje aktivnosti",
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
            )
        }

        item(key = "activity-menu") {
            LoopyCard(
                modifier = Modifier.padding(horizontal = 20.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                ProfileMenuRow(
                    icon = Icons.Outlined.LocalOffer,
                    title = "Ponude",
                    subtitle = pendingOffersSubtitle,
                    badge = pendingOffers.takeIf { it > 0 }?.toString(),
                    onClick = onOpenOffers
                )
                LoopyDivider(modifier = Modifier.padding(start = 64.dp))
                ProfileMenuRow(
                    icon = Icons.Outlined.FavoriteBorder,
                    title = "Sačuvano",
                    subtitle = favoriteCountLabel,
                    onClick = onOpenFavorites
                )
                LoopyDivider(modifier = Modifier.padding(start = 64.dp))
                ProfileMenuRow(
                    icon = Icons.Outlined.ChatBubbleOutline,
                    title = "Poruke",
                    subtitle = unreadMessagesSubtitle,
                    badge = unreadMessages.takeIf { it > 0 }?.toString(),
                    onClick = onOpenMessages
                )
                LoopyDivider(modifier = Modifier.padding(start = 64.dp))
                ProfileMenuRow(
                    icon = Icons.Outlined.LocationOn,
                    title = "Adresa dostave",
                    subtitle = "${state.deliveryAddress.street}, ${state.deliveryAddress.city}",
                    onClick = onOpenAddress
                )
            }
        }

        item(key = "settings-title") {
            Spacer(Modifier.height(18.dp))
            SectionHeader(
                title = "Postavke",
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
            )
        }

        item(key = "settings-menu") {
            LoopyCard(
                modifier = Modifier.padding(horizontal = 20.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                LoopySwitchRow(
                    title = "Obavještenja",
                    description = "Primaj novosti o ponudama i porukama.",
                    checked = state.notificationsEnabled,
                    onCheckedChange = { state.notificationsEnabled = it },
                    leadingIcon = Icons.Outlined.Notifications
                )
                LoopyDivider(modifier = Modifier.padding(start = 64.dp))
                ProfileMenuRow(
                    icon = Icons.Outlined.CreditCard,
                    title = "Način plaćanja",
                    subtitle = state.paymentMethod,
                    onClick = { showPaymentDialog = true }
                )
                LoopyDivider(modifier = Modifier.padding(start = 64.dp))
                ProfileMenuRow(
                    icon = Icons.AutoMirrored.Outlined.HelpOutline,
                    title = "Podrška",
                    subtitle = "Tu smo za svako pitanje",
                    onClick = { showSupportDialog = true }
                )
            }
        }

        item(key = "logout") {
            Spacer(Modifier.height(18.dp))
            LoopyCard(
                modifier = Modifier.padding(horizontal = 20.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                ProfileMenuRow(
                    icon = Icons.AutoMirrored.Outlined.Logout,
                    title = "Odjavi se",
                    iconTint = MaterialTheme.colorScheme.error,
                    iconContainer = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.error,
                    showChevron = false,
                    onClick = { showLogoutDialog = true }
                )
            }
        }

        item(key = "version") {
            Spacer(Modifier.height(20.dp))
            Text(
                text = "Loopy 1.0.0 · Napravljeno u Sarajevu",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )
        }
    }

    if (showEditDialog) {
        EditProfileDialog(
            user = state.currentUser,
            onDismiss = { showEditDialog = false },
            onSave = { name, email ->
                state.currentUser = state.currentUser.copy(
                    fullName = name,
                    email = email
                )
                showEditDialog = false
            }
        )
    }

    if (showPaymentDialog) {
        PaymentMethodDialog(
            currentMethod = state.paymentMethod,
            onDismiss = { showPaymentDialog = false },
            onSave = { method ->
                state.paymentMethod = method
                showPaymentDialog = false
            }
        )
    }

    if (showSupportDialog) {
        AlertDialog(
            onDismissRequest = { showSupportDialog = false },
            title = {
                Text(
                    text = "Podrška",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = "Piši nam na podrska@loopy.ba ili pozovi 061 835 666. Tu smo svaki radni dan od 9 do 17 h.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                TextButton(onClick = { showSupportDialog = false }) {
                    Text("U redu")
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(24.dp)
        )
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = {
                Text(
                    text = "Odjava",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = "Sigurno se želiš odjaviti? Tvoji sačuvani komadi ostat će tu za sljedeći put.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text(
                        text = "Odjavi se",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Otkaži")
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(24.dp)
        )
    }
}

@Composable
private fun ProfileStat(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    badge: String? = null,
    showChevron: Boolean = true,
    iconTint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    iconContainer: Color = MaterialTheme.colorScheme.surfaceVariant,
    contentColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .loopyClickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(19.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = contentColor
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (badge != null) {
            LoopyPill(
                text = badge,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(Modifier.width(4.dp))
        }
        if (showChevron) {
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun EditProfileDialog(
    user: UserProfile,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var name by remember(user.fullName) { mutableStateOf(user.fullName) }
    var email by remember(user.email) { mutableStateOf(user.email) }
    val emailValid = email.contains("@") && email.substringAfter("@").contains(".")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Uredi profil",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column {
                LoopyOutlinedField(
                    value = name,
                    onValueChange = { name = it },
                    label = "Ime i prezime",
                    error = if (name.isBlank()) "Ime ne može biti prazno." else null
                )
                Spacer(Modifier.height(12.dp))
                LoopyOutlinedField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Email adresa",
                    error = if (!emailValid) "Provjeri email adresu." else null
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(name.trim(), email.trim()) },
                enabled = name.isNotBlank() && emailValid
            ) {
                Text("Sačuvaj")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Otkaži")
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
private fun PaymentMethodDialog(
    currentMethod: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var selected by remember(currentMethod) { mutableStateOf(currentMethod) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Način plaćanja",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column {
                SampleData.paymentOptions.forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .loopyClickable { selected = option.title }
                            .padding(vertical = 4.dp, horizontal = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selected == option.title,
                            onClick = { selected = option.title },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = MaterialTheme.colorScheme.primary,
                                unselectedColor = MaterialTheme.colorScheme.outline
                            )
                        )
                        Column {
                            Text(
                                text = option.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = option.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onSave(selected) }) {
                Text("Sačuvaj")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Otkaži")
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp)
    )
}
