package com.loopy.app.data.db

import android.database.sqlite.SQLiteConstraintException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

sealed interface AuthResult {
    data class Success(val fullName: String, val email: String) : AuthResult
    data class Failure(val message: String) : AuthResult
}

class AuthRepository(
    private val userDao: UserDao,
    private val eventDao: AuthEventDao
) {

    /** Registracija: upisuje korisnika u "users" i događaj u "auth_events". */
    suspend fun register(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        val now = System.currentTimeMillis()

        if (userDao.findByEmail(normalizedEmail) != null) {
            logEvent(null, normalizedEmail, "SIGNUP", false, "EMAIL_EXISTS", false, now)
            return AuthResult.Failure("Račun s ovom email adresom već postoji.")
        }

        val salt = PasswordHasher.newSalt()
        val hash = withContext(Dispatchers.Default) { PasswordHasher.hash(password, salt) }
        val user = UserEntity(
            firstName = firstName.trim(),
            lastName = lastName.trim(),
            email = normalizedEmail,
            passwordHash = hash,
            passwordSalt = salt,
            createdAt = now,
            lastLoginAt = now
        )

        val id = try {
            userDao.insert(user)
        } catch (e: SQLiteConstraintException) {
            logEvent(null, normalizedEmail, "SIGNUP", false, "EMAIL_EXISTS", false, now)
            return AuthResult.Failure("Račun s ovom email adresom već postoji.")
        }

        logEvent(id, normalizedEmail, "SIGNUP", true, null, false, now)
        return AuthResult.Success(user.fullName, normalizedEmail)
    }

    /** Prijava: provjerava lozinku iz baze i upisuje događaj u "auth_events". */
    suspend fun login(email: String, password: String, rememberMe: Boolean): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        val now = System.currentTimeMillis()

        val user = userDao.findByEmail(normalizedEmail)
        if (user == null) {
            logEvent(null, normalizedEmail, "LOGIN", false, "USER_NOT_FOUND", rememberMe, now)
            return AuthResult.Failure("Pogrešan email ili lozinka.")
        }

        val ok = withContext(Dispatchers.Default) {
            PasswordHasher.matches(password, user.passwordSalt, user.passwordHash)
        }
        if (!ok) {
            logEvent(user.id, normalizedEmail, "LOGIN", false, "WRONG_PASSWORD", rememberMe, now)
            return AuthResult.Failure("Pogrešan email ili lozinka.")
        }

        userDao.updateLastLogin(user.id, now)
        logEvent(user.id, normalizedEmail, "LOGIN", true, null, rememberMe, now)
        return AuthResult.Success(user.fullName, user.email)
    }

    private suspend fun logEvent(
        userId: Long?,
        email: String,
        type: String,
        success: Boolean,
        reason: String?,
        rememberMe: Boolean,
        time: Long
    ) {
        eventDao.insert(
            AuthEventEntity(
                userId = userId,
                email = email,
                type = type,
                success = success,
                reason = reason,
                rememberMe = rememberMe,
                createdAt = time
            )
        )
    }
}
