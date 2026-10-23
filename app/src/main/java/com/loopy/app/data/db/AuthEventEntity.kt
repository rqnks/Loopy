package com.loopy.app.data.db

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Tabela "auth_events" - zapis svakog pokušaja prijave i registracije
 * (uspješnog i neuspješnog), sa vremenom i razlogom.
 */
@Entity(
    tableName = "auth_events",
    indices = [Index(value = ["userId"]), Index(value = ["email"])]
)
data class AuthEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long?,
    val email: String,
    val type: String,        // "SIGNUP" ili "LOGIN"
    val success: Boolean,
    val reason: String?,     // npr. "EMAIL_EXISTS", "WRONG_PASSWORD", "USER_NOT_FOUND"
    val rememberMe: Boolean,
    val createdAt: Long
)
