package com.shilpakala.showcase.domain.model

import com.google.firebase.firestore.PropertyName
import kotlinx.serialization.Serializable

@Serializable
data class HeritageCollection(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    @get:PropertyName("cover_image_url") @set:PropertyName("cover_image_url")
    var coverImageUrl: String = "",
    @get:PropertyName("sculpture_ids") @set:PropertyName("sculpture_ids")
    var sculptureIds: List<String> = emptyList(),
    @get:PropertyName("is_trending") @set:PropertyName("is_trending")
    var isTrending: Boolean = false,
    @get:PropertyName("created_at") @set:PropertyName("created_at")
    var createdAt: Long = System.currentTimeMillis()
)
