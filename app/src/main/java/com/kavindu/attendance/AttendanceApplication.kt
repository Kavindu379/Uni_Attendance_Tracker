package com.kavindu.attendance

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class AttendanceApplication : Application() {
    private val database by lazy { AppDatabase.getDatabase(this) }

    val subjectRepository by lazy { SubjectRepository(database.subjectDao()) }
    val attendanceHistoryRepository by lazy { AttendanceHistoryRepository(database.attendanceRecordDao()) }

    override fun onCreate() {
        super.onCreate()
        // Force Light Mode
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    }
}
