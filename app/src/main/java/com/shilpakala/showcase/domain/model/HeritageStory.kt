package com.shilpakala.showcase.domain.model

import com.google.firebase.firestore.PropertyName

data class HeritageStory(
    val id: String = "",
    val title: String = "",
    val author: String = "",
    val date: String = "",
    @get:PropertyName("cover_image_url") @set:PropertyName("cover_image_url")
    var coverImageUrl: String = "",
    @get:PropertyName("content_blocks") @set:PropertyName("content_blocks")
    var contentBlocks: List<StoryBlock> = emptyList()
)

data class StoryBlock(
    val type: BlockType = BlockType.TEXT,
    val content: String = "",
    val imageUrl: String? = null
)

enum class BlockType {
    TEXT, IMAGE, QUOTE, TIMELINE_EVENT
}
