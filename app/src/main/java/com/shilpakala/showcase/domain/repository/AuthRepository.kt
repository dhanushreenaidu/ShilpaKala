package com.shilpakala.showcase.domain.repository

import com.shilpakala.showcase.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<User?>
    
    suspend fun login(email: String, password: String): Result<User>
    suspend fun signup(name: String, email: String, password: String, isArtist: Boolean): Result<User>
    suspend fun logout(): Result<Unit>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun signInWithGoogle(idToken: String): Result<User>
    suspend fun continueAsGuest(): Result<User>
    
    fun getSignedInUser(): User?
    suspend fun clearAllUsers(): Result<Unit>
}
