package com.kavindu.attendance

import androidx.room.Embedded
import androidx.room.Relation

data class AttendanceRecordWithSubject(
    @Embedded val attendanceRecord: AttendanceRecord,
    @Relation(
        parentColumn = "subjectId",
        entityColumn = "id"
    )
    val subject: Subject
)
