package com.shilpakala.showcase.domain.model

import com.google.firebase.firestore.PropertyName

data class Favorite(
    @get:PropertyName("favorite_id") @set:PropertyName("favorite_id")
    var favoriteId: String = "",
    @get:PropertyName("user_id") @set:PropertyName("user_id")
    var userId: String = "",
    @get:PropertyName("sculpture_id") @set:PropertyName("sculpture_id")
    var sculptureId: String = "",
    @get:PropertyName("created_at") @set:PropertyName("created_at")
    var createdAt: Long = System.currentTimeMillis()
)
