package com.shilpakala.showcase.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.model.TimelineStage

@Entity(tableName = "sculptures")
data class SculptureEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artistId: String,
    val images: List<String>,
    val category: String,
    val material: String,
    val description: String,
    val dimensions: String,
    val weight: String,
    val price: Double,
    val story: String,
    val heritageStyle: String,
    val availability: Boolean,
    val timelineStages: List<TimelineStage>,
    val tags: List<String>,
    val isFeatured: Boolean,
    val viewCount: Int,
    val createdAt: Long,
    val updatedAt: Long
) {
    fun toDomainModel(): Sculpture = Sculpture(
        id = id,
        title = title,
        artistId = artistId,
        images = images,
        category = category,
        material = material,
        description = description,
        dimensions = dimensions,
        weight = weight,
        price = price,
        story = story,
        heritageStyle = heritageStyle,
        availability = availability,
        timelineStages = timelineStages,
        tags = tags,
        isFeatured = isFeatured,
        viewCount = viewCount,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    companion object {
        fun fromDomainModel(sculpture: Sculpture): SculptureEntity = SculptureEntity(
            id = sculpture.id,
            title = sculpture.title,
            artistId = sculpture.artistId,
            images = sculpture.images,
            category = sculpture.category,
            material = sculpture.material,
            description = sculpture.description,
            dimensions = sculpture.dimensions,
            weight = sculpture.weight,
            price = sculpture.price,
            story = sculpture.story,
            heritageStyle = sculpture.heritageStyle,
            availability = sculpture.availability,
            timelineStages = sculpture.timelineStages,
            tags = sculpture.tags,
            isFeatured = sculpture.isFeatured,
            viewCount = sculpture.viewCount,
            createdAt = sculpture.createdAt,
            updatedAt = sculpture.updatedAt
        )
    }
}
