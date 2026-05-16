package com.shilpakala.showcase.data.local.dao

import androidx.room.*
import com.shilpakala.showcase.data.local.entity.SculptureEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SculptureDao {
    @Query("SELECT * FROM sculptures")
    fun getAllSculptures(): Flow<List<SculptureEntity>>

    @Query("SELECT * FROM sculptures WHERE id = :id")
    suspend fun getSculptureById(id: String): SculptureEntity?

    @Query("SELECT * FROM sculptures WHERE isFeatured = 1 LIMIT 10")
    fun getFeaturedSculptures(): Flow<List<SculptureEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSculptures(sculptures: List<SculptureEntity>)

    @Query("DELETE FROM sculptures WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM sculptures")
    suspend fun clearAll()
}
