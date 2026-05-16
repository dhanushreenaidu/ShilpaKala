package com.shilpakala.showcase.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.shilpakala.showcase.domain.model.Artist

@Entity(tableName = "artists")
data class ArtistEntity(
    @PrimaryKey val id: String,
    val name: String,
    val userId: String,
    val photoUrl: String,
    val biography: String,
    val yearsOfExperience: Int,
    val specialtyStyles: List<String>,
    val workshopLocation: String,
    val contactNumber: String,
    val socialLinks: Map<String, String>,
    val isFeatured: Boolean,
    val portfolioStats: Map<String, String>,
    val isVerified: Boolean
) {
    fun toDomainModel(): Artist = Artist(
        id = id,
        name = name,
        userId = userId,
        photoUrl = photoUrl,
        biography = biography,
        yearsOfExperience = yearsOfExperience,
        specialtyStyles = specialtyStyles,
        workshopLocation = workshopLocation,
        contactNumber = contactNumber,
        socialLinks = socialLinks,
        isFeatured = isFeatured,
        portfolioStats = portfolioStats,
        isVerified = isVerified
    )

    companion object {
        fun fromDomainModel(artist: Artist): ArtistEntity = ArtistEntity(
            id = artist.id,
            name = artist.name,
            userId = artist.userId,
            photoUrl = artist.photoUrl,
            biography = artist.biography,
            yearsOfExperience = artist.yearsOfExperience,
            specialtyStyles = artist.specialtyStyles,
            workshopLocation = artist.workshopLocation,
            contactNumber = artist.contactNumber,
            socialLinks = artist.socialLinks,
            isFeatured = artist.isFeatured,
            portfolioStats = artist.portfolioStats,
            isVerified = artist.isVerified
        )
    }
}
