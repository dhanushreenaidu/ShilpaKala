package com.shilpakala.showcase.domain.model

import com.google.firebase.firestore.PropertyName
import kotlinx.serialization.Serializable

@Serializable
data class Sculpture(
    val id: String = "",
    val title: String = "",
    @get:PropertyName("artist_id") @set:PropertyName("artist_id")
    var artistId: String = "",
    val images: List<String> = emptyList(),
    val category: String = "",
    val material: String = "",
    val description: String = "",
    val dimensions: String = "",
    val weight: String = "",
    val price: Double = 0.0,
    val story: String = "",
    @get:PropertyName("heritage_style") @set:PropertyName("heritage_style")
    var heritageStyle: String = "",
    val availability: Boolean = true,
    @get:PropertyName("timeline_stages") @set:PropertyName("timeline_stages")
    var timelineStages: List<TimelineStage> = emptyList(),
    val tags: List<String> = emptyList(),
    @get:PropertyName("is_featured") @set:PropertyName("is_featured")
    var isFeatured: Boolean = false,
    @get:PropertyName("view_count") @set:PropertyName("view_count")
    var viewCount: Int = 0,
    @get:PropertyName("created_at") @set:PropertyName("created_at")
    var createdAt: Long = System.currentTimeMillis(),
    @get:PropertyName("updated_at") @set:PropertyName("updated_at")
    var updatedAt: Long = System.currentTimeMillis()
)

@Serializable
data class TimelineStage(
    @get:PropertyName("stage_name") @set:PropertyName("stage_name")
    var stageName: String = "",
    @get:PropertyName("image_url") @set:PropertyName("image_url")
    var imageUrl: String = "",
    val date: String = "",
    val description: String = "",
    @get:PropertyName("progress_percentage") @set:PropertyName("progress_percentage")
    var progressPercentage: Int = 0
)
