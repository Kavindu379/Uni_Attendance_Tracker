package com.kavindu.attendance

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface SubjectDao {
    @Query("SELECT * FROM subjects ORDER BY name ASC")
    fun getAllSubjects(): Flow<List<Subject>>

    @Upsert
    suspend fun upsertSubject(subject: Subject)

    @Delete
    suspend fun deleteSubject(subject: Subject)
}
