package com.kavindu.attendance

import kotlinx.coroutines.flow.Flow

class AttendanceHistoryRepository(private val attendanceRecordDao: AttendanceRecordDao) {

    fun getRecordsForSubject(subjectId: Int): Flow<List<AttendanceRecord>> {
        return attendanceRecordDao.getRecordsForSubject(subjectId)
    }

    fun getAllRecords(): Flow<List<AttendanceRecord>> {
        return attendanceRecordDao.getAllRecords()
    }

    suspend fun insertRecord(record: AttendanceRecord) {
        attendanceRecordDao.insertRecord(record)
    }

    suspend fun deleteRecord(record: AttendanceRecord) {
        attendanceRecordDao.deleteRecord(record)
    }
}
