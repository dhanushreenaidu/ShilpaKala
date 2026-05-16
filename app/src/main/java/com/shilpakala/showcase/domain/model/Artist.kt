package com.shilpakala.showcase.domain.model

import com.google.firebase.firestore.PropertyName
import kotlinx.serialization.Serializable

@Serializable
data class Artist(
    val id: String = "",
    val name: String = "",
    // userId links the artist profile to the Firebase Auth user
    @get:PropertyName("user_id") @set:PropertyName("user_id")
    var userId: String = "",
    @get:PropertyName("photo_url") @set:PropertyName("photo_url")
    var photoUrl: String = "",
    val biography: String = "",
    @get:PropertyName("years_of_experience") @set:PropertyName("years_of_experience")
    var yearsOfExperience: Int = 0,
    @get:PropertyName("specialty_styles") @set:PropertyName("specialty_styles")
    var specialtyStyles: List<String> = emptyList(),
    @get:PropertyName("workshop_location") @set:PropertyName("workshop_location")
    var workshopLocation: String = "",
    @get:PropertyName("contact_number") @set:PropertyName("contact_number")
    var contactNumber: String = "",
    @get:PropertyName("social_links") @set:PropertyName("social_links")
    var socialLinks: Map<String, String> = emptyMap(),
    @get:PropertyName("is_featured") @set:PropertyName("is_featured")
    var isFeatured: Boolean = false,
    @get:PropertyName("portfolio_stats") @set:PropertyName("portfolio_stats")
    var portfolioStats: Map<String, String> = emptyMap(),
    @get:PropertyName("is_verified") @set:PropertyName("is_verified")
    var isVerified: Boolean = false
)
