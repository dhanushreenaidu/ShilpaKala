package com.shilpakala.showcase.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.shilpakala.showcase.data.local.converter.Converters
import com.shilpakala.showcase.data.local.dao.ArtistDao
import com.shilpakala.showcase.data.local.dao.SculptureDao
import com.shilpakala.showcase.data.local.entity.ArtistEntity
import com.shilpakala.showcase.data.local.entity.SculptureEntity

@Database(
    entities = [SculptureEntity::class, ArtistEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ShilpaKalaDatabase : RoomDatabase() {
    abstract fun sculptureDao(): SculptureDao
    abstract fun artistDao(): ArtistDao

    companion object {
        const val DATABASE_NAME = "shilpakala_db"
    }
}
