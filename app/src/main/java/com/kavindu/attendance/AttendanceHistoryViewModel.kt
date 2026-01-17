package com.kavindu.attendance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class AttendanceHistoryViewModel(private val repository: AttendanceHistoryRepository) : ViewModel() {

    fun getRecordsForSubject(subjectId: Int) = repository.getRecordsForSubject(subjectId).asLiveData()

    fun getAllRecords() = repository.getAllRecords().asLiveData()

    fun insert(record: AttendanceRecord) = viewModelScope.launch {
        repository.insertRecord(record)
    }

    fun delete(record: AttendanceRecord) = viewModelScope.launch {
        repository.deleteRecord(record)
    }
}

class AttendanceHistoryViewModelFactory(private val repository: AttendanceHistoryRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AttendanceHistoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AttendanceHistoryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
