package com.kavindu.attendance

import kotlinx.coroutines.flow.Flow

class SubjectRepository(private val subjectDao: SubjectDao) {

    val allSubjects: Flow<List<Subject>> = subjectDao.getAllSubjects()

    fun getSubjectById(id: Int): Flow<Subject> {
        return subjectDao.getSubjectById(id)
    }

    suspend fun insert(subject: Subject) {
        subjectDao.upsertSubject(subject)
    }

    suspend fun delete(subject: Subject) {
        subjectDao.deleteSubject(subject)
    }
}
