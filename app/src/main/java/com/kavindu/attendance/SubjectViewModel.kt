package com.kavindu.attendance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class SubjectViewModel(private val repository: SubjectRepository) : ViewModel() {

    val allSubjects = repository.allSubjects.asLiveData()

    fun getSubjectById(id: Int) = repository.getSubjectById(id).asLiveData()

    fun insert(subject: Subject) = viewModelScope.launch {
        repository.insert(subject)
    }

    fun delete(subject: Subject) = viewModelScope.launch {
        repository.delete(subject)
    }
}

class SubjectViewModelFactory(private val repository: SubjectRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SubjectViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SubjectViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
