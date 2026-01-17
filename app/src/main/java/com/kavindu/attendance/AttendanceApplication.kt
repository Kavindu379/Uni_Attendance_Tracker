package com.kavindu.attendance

import android.app.Application

class AttendanceApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { SubjectRepository(database.dao()) }
}