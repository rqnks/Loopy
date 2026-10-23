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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.loopy.app.data.ChatMessage
import com.loopy.app.data.SampleData
import com.loopy.app.ui.components.EmptyState
import com.loopy.app.ui.components.LoopyAvatar
import com.loopy.app.ui.components.LoopyDivider
import com.loopy.app.ui.components.LoopyIconButton
import com.loopy.app.ui.components.LoopyPill
import com.loopy.app.ui.components.LoopySearchField
import com.loopy.app.ui.components.LoopyTopBar
import com.loopy.app.ui.components.ProductArtwork
import com.loopy.app.ui.components.formatKm
import com.loopy.app.ui.components.loopyClickable
import com.loopy.app.ui.state.LoopyState
import com.loopy.app.ui.theme.LoopySuccess
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MessagesScreen(
    state: LoopyState,
    onOpenChat: (String) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    val conversations = state.conversations.filter {
        query.isBlank() ||
            it.participantName.contains(query, ignoreCase = true) ||
            it.productTitle.contains(query, ignoreCase = true)
    }
    val unread = state.conversations.sumOf { it.unreadCount }
    val unreadLabel = when {
        unread == 0 -> "Sve pročitano"
        unread == 1 -> "1 nepročitana"
        unread in 2..4 -> "$unread nepročitane"
        else -> "$unread nepročitanih"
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
                        text = "Poruke",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Razgovori sa prodavcima i kupcima.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                LoopyPill(
                    text = unreadLabel,
                    containerColor = if (unread > 0) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    },
                    contentColor = if (unread > 0) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }

        item(key = "search") {
            Spacer(Modifier.height(10.dp))
            LoopySearchField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.padding(horizontal = 20.dp),
                placeholder = "Pretraži razgovore..."
            )
            Spacer(Modifier.height(8.dp))
        }

        if (conversations.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    icon = if (query.isEmpty()) {
                        Icons.Outlined.ChatBubbleOutline
                    } else {
                        Icons.Outlined.SearchOff
                    },
                    title = if (query.isEmpty()) "Još nema razgovora" else "Nema razgovora",
                    message = if (query.isEmpty()) {
                        "Kada pronađeš komad koji ti se sviđa, pošalji poruku prodavcu i razgovor će se pojaviti ovdje."
                    } else {
                        "Nijedan razgovor ne odgovara pretrazi. Pokušaj drugu riječ."
                    }
                )
            }
        } else {
            items(conversations, key = { it.id }) { conversation ->
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .loopyClickable {
                                state.markRead(conversation.id)
                                onOpenChat(conversation.id)
                            }
                            .padding(horizontal = 20.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LoopyAvatar(
                            name = conversation.participantName,
                            size = 52.dp,
                            online = conversation.online
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = conversation.participantName,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = conversation.lastTime,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = conversation.productTitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(3.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = conversation.lastMessage,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                if (conversation.unreadCount > 0) {
                                    Spacer(Modifier.width(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .size(20.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = conversation.unreadCount.toString(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                    LoopyDivider(modifier = Modifier.padding(start = 84.dp, end = 20.dp))
                }
            }
        }
    }
}

@Composable
fun ChatScreen(
    state: LoopyState,
    conversationId: String,
    onBack: () -> Unit,
    onOpenProduct: (String) -> Unit,
    onCreateOffer: (String) -> Unit
) {
    val conversation = state.conversations.firstOrNull { it.id == conversationId }

    if (conversation == null) {
        Column(modifier = Modifier.fillMaxSize()) {
            LoopyTopBar(
                title = "Razgovor",
                onBack = onBack
            )
            EmptyState(
                icon = Icons.Outlined.ChatBubbleOutline,
                title = "Razgovor nije pronađen",
                message = "Ovaj razgovor više nije dostupan.",
                actionText = "Nazad na poruke",
                onAction = onBack
            )
        }
        return
    }

    val product = SampleData.productById(conversation.productId)
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    var input by rememberSaveable(conversation.id) { mutableStateOf("") }

    LaunchedEffect(conversation.id) {
        state.markRead(conversation.id)
    }

    LaunchedEffect(conversation.messages.size) {
        if (conversation.messages.isNotEmpty()) {
            listState.animateScrollToItem(conversation.messages.size)
        }
    }

    fun sendMessage() {
        val text = input.trim()
        if (text.isEmpty()) return
        state.sendMessage(conversation.id, text)
        input = ""
        scope.launch {
            delay(1100)
            state.receiveMessage(conversation.id, autoReplyFor(text))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LoopyIconButton(
                icon = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = "Nazad",
                onClick = onBack
            )
            Spacer(Modifier.width(8.dp))
            LoopyAvatar(
                name = conversation.participantName,
                size = 40.dp,
                online = conversation.online
            )
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = conversation.participantName,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (conversation.online) "Na mreži" else "Nedavno aktivan",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (conversation.online) {
                        LoopySuccess
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
            if (product != null) {
                LoopyIconButton(
                    icon = Icons.Outlined.Info,
                    contentDescription = "Detalji proizvoda",
                    onClick = { onOpenProduct(product.id) }
                )
            }
        }

        LoopyDivider()

        if (product != null) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .loopyClickable { onOpenProduct(product.id) }
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ProductArtwork(
                        product = product,
                        modifier = Modifier.size(46.dp),
                        cornerRadius = 12.dp,
                        iconSize = 22.dp,
                        showBrand = false
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = product.title,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = formatKm(product.price),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    LoopyPill(
                        text = "Ponuda",
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        leadingIcon = Icons.Outlined.LocalOffer,
                        modifier = Modifier.loopyClickable {
                            onCreateOffer(product.id)
                        }
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item(key = "date") {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    LoopyPill(text = "Danas")
                }
            }
            items(conversation.messages, key = { it.id }) { message ->
                MessageBubble(
                    message = message,
                    senderName = conversation.participantName
                )
            }
        }

        val quickReplies = remember {
            listOf(
                "Je li još dostupno?",
                "Koje je stanje?",
                "Može li dostava?"
            )
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(quickReplies, key = { it }) { reply ->
                LoopyPill(
                    text = reply,
                    modifier = Modifier.loopyClickable { input = reply }
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            TextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text(
                        text = "Napiši poruku...",
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                shape = RoundedCornerShape(22.dp),
                maxLines = 4,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    cursorColor = MaterialTheme.colorScheme.primary
                )
            )
            Spacer(Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(
                        if (input.isNotBlank()) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        }
                    )
                    .loopyClickable(enabled = input.isNotBlank()) {
                        sendMessage()
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Pošalji poruku",
                    tint = if (input.isNotBlank()) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    modifier = Modifier.size(21.dp)
                )
            }
        }
    }
}

@Composable
private fun MessageBubble(
    message: ChatMessage,
    senderName: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isMine) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        if (!message.isMine) {
            LoopyAvatar(name = senderName, size = 28.dp)
            Spacer(Modifier.width(8.dp))
        }
        Column(
            horizontalAlignment = if (message.isMine) Alignment.End else Alignment.Start
        ) {
            Surface(
                shape = RoundedCornerShape(
                    topStart = if (message.isMine) 18.dp else 5.dp,
                    topEnd = 18.dp,
                    bottomStart = 18.dp,
                    bottomEnd = if (message.isMine) 5.dp else 18.dp
                ),
                color = if (message.isMine) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                modifier = Modifier.widthIn(max = 290.dp)
            ) {
                if (message.isOffer && message.offerAmount != null) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.LocalOffer,
                                contentDescription = null,
                                tint = if (message.isMine) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = "Ponuda",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (message.isMine) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = formatKm(message.offerAmount),
                            style = MaterialTheme.typography.titleLarge,
                            color = if (message.isMine) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                        if (message.text.isNotBlank()) {
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = message.text,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (message.isMine) {
                                    MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                } else {
                    Text(
                        text = message.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (message.isMine) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        },
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp)
                    )
                }
            }
            Text(
                text = message.time,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 3.dp, start = 4.dp, end = 4.dp)
            )
        }
    }
}

private fun autoReplyFor(message: String): String {
    val normalized = message.lowercase()
    return when {
        "dostup" in normalized ->
            "Jest, komad je još dostupan. Mogu ti ga rezervisati do sutra."
        "dostav" in normalized ->
            "Dostava je moguća, najčešće stigne u roku od 2 do 4 dana."
        "cijen" in normalized || "ponud" in normalized ->
            "Cijena je malo fleksibilna. Pošalji ponudu pa da se dogovorimo."
        "stanje" in normalized ->
            "Stanje je tačno kao na slikama. Mogu poslati i dodatne fotografije."
        else ->
            "Hvala na poruci! Javit ću se uskoro sa više detalja."
    }
}
