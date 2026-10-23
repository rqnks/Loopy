package com.loopy.app.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue

data class Seller(
    val id: String,
    val name: String,
    val initials: String,
    val rating: Float,
    val reviews: Int,
    val memberSince: String,
    val location: String,
    val verified: Boolean = true
)

data class Product(
    val id: String,
    val title: String,
    val brand: String,
    val price: Double,
    val size: String,
    val condition: String,
    val category: String,
    val audience: String,
    val description: String,
    val seller: Seller,
    val location: String,
    val postedAgo: String,
    val artStyle: Int,
    val iconKey: String,
    val material: String,
    val colorName: String
)

data class Category(
    val id: String,
    val label: String
)

data class UserProfile(
    val fullName: String,
    val email: String,
    val city: String,
    val memberSince: String,
    val sales: Int,
    val rating: Float
)

data class Address(
    val fullName: String,
    val street: String,
    val city: String,
    val postalCode: String,
    val phone: String
)

data class DeliveryOption(
    val title: String,
    val description: String,
    val price: Double
)

data class PaymentOption(
    val title: String,
    val description: String,
    val iconKey: String
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isMine: Boolean,
    val time: String,
    val isOffer: Boolean = false,
    val offerAmount: Double? = null
)

class Conversation(
    val id: String,
    val participantName: String,
    val initials: String,
    val productId: String,
    val productTitle: String,
    val online: Boolean,
    initialUnread: Int = 0,
    initialMessages: List<ChatMessage> = emptyList()
) {
    var unreadCount by mutableIntStateOf(initialUnread)

    val messages = mutableStateListOf<ChatMessage>().apply {
        addAll(initialMessages)
    }

    val lastMessage: String
        get() = messages.lastOrNull()?.text ?: "Započni razgovor"

    val lastTime: String
        get() = messages.lastOrNull()?.time.orEmpty()
}

enum class OfferStatus(val label: String) {
    PENDING("Na čekanju"),
    ACCEPTED("Prihvaćena"),
    DECLINED("Odbijena"),
    WITHDRAWN("Povučena")
}

enum class OfferDirection(val label: String) {
    SENT("Poslane"),
    RECEIVED("Primljene")
}

data class Offer(
    val id: String,
    val productId: String,
    val productTitle: String,
    val listPrice: Double,
    val amount: Double,
    val senderName: String,
    val receiverName: String,
    val message: String,
    val createdAt: String,
    val direction: OfferDirection,
    val status: OfferStatus
)
