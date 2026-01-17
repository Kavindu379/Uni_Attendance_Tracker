package com.kavindu.attendance

import kotlinx.coroutines.flow.Flow

class AttendanceHistoryRepository(private val attendanceRecordDao: AttendanceRecordDao) {

    fun getRecordsWithSubjectForSubject(subjectId: Int): Flow<List<AttendanceRecordWithSubject>> {
        return attendanceRecordDao.getRecordsWithSubjectForSubject(subjectId)
    }

    fun getAllRecordsWithSubject(): Flow<List<AttendanceRecordWithSubject>> {
        return attendanceRecordDao.getAllRecordsWithSubject()
    }

    suspend fun insertRecord(record: AttendanceRecord) {
        attendanceRecordDao.insertRecord(record)
    }

    suspend fun deleteRecord(record: AttendanceRecord) {
        attendanceRecordDao.deleteRecord(record)
    }
}
