package com.kavindu.attendance

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AttendanceRecordDao {
    @Insert
    suspend fun insertRecord(record: AttendanceRecord)

    @Delete
    suspend fun deleteRecord(record: AttendanceRecord)

    @Transaction
    @Query("SELECT * FROM attendance_records WHERE subjectId = :subjectId ORDER BY date DESC")
    fun getRecordsWithSubjectForSubject(subjectId: Int): Flow<List<AttendanceRecordWithSubject>>

    @Transaction
    @Query("SELECT * FROM attendance_records ORDER BY date DESC")
    fun getAllRecordsWithSubject(): Flow<List<AttendanceRecordWithSubject>>
}
