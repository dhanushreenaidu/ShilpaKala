package com.shilpakala.showcase.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.shilpakala.showcase.domain.model.Role
import com.shilpakala.showcase.domain.model.User
import com.shilpakala.showcase.domain.repository.AuthRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseAuthRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override val currentUser: Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            val firebaseUser = firebaseAuth.currentUser
            if (firebaseUser != null) {
                // Fetch extra user details from Firestore
                firestore.collection("users").document(firebaseUser.uid).get()
                    .addOnSuccessListener { document ->
                        val user = document.toObject(User::class.java)
                        if (user != null) {
                            trySend(user)
                        } else {
                            trySend(User(id = firebaseUser.uid, name = firebaseUser.displayName ?: "", email = firebaseUser.email ?: "", role = Role.VISITOR))
                        }
                    }
                    .addOnFailureListener {
                        trySend(User(id = firebaseUser.uid, name = firebaseUser.displayName ?: "", email = firebaseUser.email ?: "", role = Role.VISITOR))
                    }
            } else {
                trySend(null)
            }
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun login(email: String, password: String): Result<User> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user ?: throw Exception("Login failed")
            val userDoc = firestore.collection("users").document(firebaseUser.uid).get().await()
            val user = userDoc.toObject(User::class.java) ?: User(id = firebaseUser.uid, email = email, role = Role.VISITOR)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signup(name: String, email: String, password: String, isArtist: Boolean): Result<User> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user ?: throw Exception("Signup failed")
            
            val role = if (isArtist) Role.ARTIST else Role.VISITOR
            val newUser = User(
                id = firebaseUser.uid,
                name = name,
                email = email,
                role = role
            )
            
            firestore.collection("users").document(firebaseUser.uid).set(newUser).await()

            if (isArtist) {
                val newArtist = com.shilpakala.showcase.domain.model.Artist(
                    id = "ART_${firebaseUser.uid.substring(0, 8).uppercase()}",
                    userId = firebaseUser.uid,
                    name = name,
                    biography = "A dedicated master craftsman joining the Shilpa-Kala heritage platform.",
                    specialtyStyles = listOf("Traditional"),
                    yearsOfExperience = 0,
                    contactNumber = "",
                    photoUrl = ""
                )
                firestore.collection("artists").document(newArtist.id).set(newArtist).await()
            }
            
            Result.success(newUser)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout(): Result<Unit> {
        return try {
            auth.signOut()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signInWithGoogle(idToken: String): Result<User> {
        return try {
            val credential = GoogleAuthProvider.getCredential(idToken, null)
            val result = auth.signInWithCredential(credential).await()
            val firebaseUser = result.user ?: throw Exception("Google Sign-in failed")
            
            val userDoc = firestore.collection("users").document(firebaseUser.uid).get().await()
            val user = if (userDoc.exists()) {
                userDoc.toObject(User::class.java) ?: User(id = firebaseUser.uid, name = firebaseUser.displayName ?: "", email = firebaseUser.email ?: "", role = Role.VISITOR)
            } else {
                val newUser = User(
                    id = firebaseUser.uid,
                    name = firebaseUser.displayName ?: "",
                    email = firebaseUser.email ?: "",
                    photoUrl = firebaseUser.photoUrl?.toString() ?: "",
                    role = Role.VISITOR
                )
                firestore.collection("users").document(firebaseUser.uid).set(newUser).await()
                newUser
            }
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun continueAsGuest(): Result<User> {
        return try {
            val result = auth.signInAnonymously().await()
            val firebaseUser = result.user ?: throw Exception("Guest sign-in failed")
            val guestUser = User(
                id = firebaseUser.uid,
                name = "Guest Visitor",
                role = Role.VISITOR
            )
            Result.success(guestUser)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getSignedInUser(): User? {
        val firebaseUser = auth.currentUser ?: return null
        return User(
            id = firebaseUser.uid,
            name = firebaseUser.displayName ?: "User",
            email = firebaseUser.email ?: "",
            photoUrl = firebaseUser.photoUrl?.toString() ?: ""
        )
    }

    override suspend fun clearAllUsers(): Result<Unit> {
        return try {
            val snapshot = firestore.collection("users").get().await()
            for (doc in snapshot.documents) {
                doc.reference.delete().await()
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
