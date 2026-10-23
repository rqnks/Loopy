package com.loopy.app.data.db

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** Tabela "users" - jedan red po registrovanom korisniku. */
@Entity(
    tableName = "users",
    indices = [Index(value = ["email"], unique = true)]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val firstName: String,
    val lastName: String,
    val email: String,
    val passwordHash: String,
    val passwordSalt: String,
    val createdAt: Long,
    val lastLoginAt: Long? = null
) {
    val fullName: String
        get() = "$firstName $lastName".trim()
}
