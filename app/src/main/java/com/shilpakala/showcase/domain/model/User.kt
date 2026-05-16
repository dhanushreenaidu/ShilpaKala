package com.shilpakala.showcase.domain.model

import com.google.firebase.firestore.PropertyName

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val role: Role = Role.VISITOR,
    @get:PropertyName("photo_url") @set:PropertyName("photo_url")
    var photoUrl: String = "",
    @get:PropertyName("created_at") @set:PropertyName("created_at")
    var createdAt: Long = System.currentTimeMillis()
)

enum class Role {
    VISITOR,
    ARTIST,
    ADMIN
}
