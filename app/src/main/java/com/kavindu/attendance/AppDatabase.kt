package com.kavindu.attendance

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kavindu.attendance.Subject
import com.kavindu.attendance.SubjectDao

// FIX: Add "exportSchema = false" to stop the warning/error
@Database(entities = [Subject::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): SubjectDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "attendance_db"
                )
                    .fallbackToDestructiveMigration() // OPTIONAL: Helps prevent crashes if you change columns later
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}