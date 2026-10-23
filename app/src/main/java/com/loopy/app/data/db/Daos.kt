package com.loopy.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Insert
    suspend fun insert(user: UserEntity): Long

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun findByEmail(email: String): UserEntity?

    @Query("UPDATE users SET lastLoginAt = :time WHERE id = :id")
    suspend fun updateLastLogin(id: Long, time: Long)

    @Query("SELECT * FROM users ORDER BY createdAt DESC")
    suspend fun getAll(): List<UserEntity>
}

@Dao
interface AuthEventDao {
    @Insert
    suspend fun insert(event: AuthEventEntity): Long

    @Query("SELECT * FROM auth_events ORDER BY createdAt DESC")
    suspend fun getAll(): List<AuthEventEntity>
}
