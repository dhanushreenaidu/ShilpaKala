package com.shilpakala.showcase.domain.model

import com.google.firebase.firestore.PropertyName

data class Inquiry(
    val id: String = "",
    @get:PropertyName("sculpture_id") @set:PropertyName("sculpture_id")
    var sculptureId: String = "",
    @get:PropertyName("artist_id") @set:PropertyName("artist_id")
    var artistId: String = "",
    @get:PropertyName("buyer_id") @set:PropertyName("buyer_id")
    var buyerId: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "PENDING"
)
