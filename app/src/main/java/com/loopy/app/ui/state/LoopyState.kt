package com.loopy.app.ui.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.loopy.app.data.Address
import com.loopy.app.data.ChatMessage
import com.loopy.app.data.Conversation
import com.loopy.app.data.Offer
import com.loopy.app.data.OfferDirection
import com.loopy.app.data.OfferStatus
import com.loopy.app.data.Product
import com.loopy.app.data.SampleData
import com.loopy.app.data.UserProfile
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

enum class AuthMode {
    LOGIN,
    REGISTER
}

class LoopyState {

    var currentUser by mutableStateOf(
        UserProfile(
            fullName = "Sanjin Lugić",
            email = "sanjin.lugic@gmail.com",
            city = "Sarajevo",
            memberSince = "2021",
            sales = 28,
            rating = 4.9f
        )
    )

    var deliveryAddress by mutableStateOf(
        Address(
            fullName = "Sanjin Lugić",
            street = "Zmaja od Bosne 12",
            city = "Sarajevo",
            postalCode = "71000",
            phone = "061 835 666"
        )
    )

    var isLoggedIn by mutableStateOf(false)
    var authMode by mutableStateOf(AuthMode.REGISTER)

    var notificationsEnabled by mutableStateOf(true)
    var selectedProduct by mutableStateOf(SampleData.products.first())

    var deliveryMethod by mutableStateOf(SampleData.deliveryOptions.first().title)
    var paymentMethod by mutableStateOf(SampleData.paymentOptions.first().title)

    var lastOrderNumber by mutableStateOf("LP-2026-0412")

    val favoriteIds = mutableStateListOf("p2", "p4", "p7")
    val conversations = mutableStateListOf<Conversation>().apply {
        addAll(SampleData.initialConversations())
    }
    val offers = mutableStateListOf<Offer>().apply {
        addAll(SampleData.initialOffers)
    }

    val favoriteProducts: List<Product>
        get() = favoriteIds.mapNotNull { SampleData.productById(it) }

    val pendingReceivedOffers: Int
        get() = offers.count {
            it.direction == OfferDirection.RECEIVED && it.status == OfferStatus.PENDING
        }

    fun isFavorite(productId: String): Boolean = favoriteIds.contains(productId)

    fun toggleFavorite(productId: String) {
        if (favoriteIds.contains(productId)) {
            favoriteIds.remove(productId)
        } else {
            favoriteIds.add(0, productId)
        }
    }

    fun markRead(conversationId: String) {
        conversations.firstOrNull { it.id == conversationId }?.unreadCount = 0
    }

    fun sendMessage(conversationId: String, text: String) {
        val conversation = conversations.firstOrNull { it.id == conversationId } ?: return
        if (text.isBlank()) return
        conversation.messages.add(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = text.trim(),
                isMine = true,
                time = currentTime()
            )
        )
        conversation.unreadCount = 0
    }

    fun receiveMessage(conversationId: String, text: String) {
        val conversation = conversations.firstOrNull { it.id == conversationId } ?: return
        conversation.messages.add(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = text,
                isMine = false,
                time = currentTime()
            )
        )
    }

    fun openConversationWith(participantName: String, product: Product): String {
        conversations.firstOrNull {
            it.participantName == participantName && it.productId == product.id
        }?.let { return it.id }

        val id = "conv-${UUID.randomUUID()}"
        conversations.add(
            0,
            Conversation(
                id = id,
                participantName = participantName,
                initials = initialsOf(participantName),
                productId = product.id,
                productTitle = product.title,
                online = false
            )
        )
        return id
    }

    fun createOffer(product: Product, amount: Double, message: String): Offer {
        val note = message.ifBlank { "Zanima me ovaj komad, nudim svoju cijenu." }
        val offer = Offer(
            id = "offer-${UUID.randomUUID()}",
            productId = product.id,
            productTitle = product.title,
            listPrice = product.price,
            amount = amount,
            senderName = currentUser.fullName,
            receiverName = product.seller.name,
            message = note,
            createdAt = "Upravo sada",
            direction = OfferDirection.SENT,
            status = OfferStatus.PENDING
        )
        offers.add(0, offer)

        val conversationId = openConversationWith(product.seller.name, product)
        conversations.firstOrNull { it.id == conversationId }?.messages?.add(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = note,
                isMine = true,
                time = currentTime(),
                isOffer = true,
                offerAmount = amount
            )
        )
        return offer
    }

    fun updateOfferStatus(offerId: String, status: OfferStatus) {
        val index = offers.indexOfFirst { it.id == offerId }
        if (index != -1) {
            offers[index] = offers[index].copy(status = status)
        }
    }

    fun deliveryFee(): Double =
        SampleData.deliveryOptions.firstOrNull { it.title == deliveryMethod }?.price ?: 0.0

    fun orderTotal(): Double = selectedProduct.price + deliveryFee()

    fun newOrderNumber(): String {
        lastOrderNumber = "LP-2026-${(1000..9999).random()}"
        return lastOrderNumber
    }

    private fun initialsOf(name: String): String = name
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .mapNotNull { it.firstOrNull()?.uppercaseChar() }
        .joinToString("")

    private fun currentTime(): String =
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
}
