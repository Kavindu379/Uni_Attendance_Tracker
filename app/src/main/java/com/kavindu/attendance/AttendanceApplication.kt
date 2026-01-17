package com.kavindu.attendance

import android.app.Application

class AttendanceApplication : Application() {
    private val database by lazy { AppDatabase.getDatabase(this) }

    val subjectRepository by lazy { SubjectRepository(database.subjectDao()) }
    val attendanceHistoryRepository by lazy { AttendanceHistoryRepository(database.attendanceRecordDao()) }
}
