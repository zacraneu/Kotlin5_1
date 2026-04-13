package com.example.prac6_1.domain.usecase

import com.example.prac6_1.domain.model.DiaryEntry
import com.example.prac6_1.domain.repository.DiaryRepository
import kotlinx.coroutines.flow.MutableStateFlow

class SaveEntryUseCase(
    private val repository: DiaryRepository,
    private val currentEntryState: MutableStateFlow<DiaryEntry?>,
    private val isEditingState: MutableStateFlow<Boolean>
) {
    suspend operator fun invoke(title: String, text: String) {
        repository.saveEntry(currentEntryState.value?.filename, title, text)
        currentEntryState.value = null
        isEditingState.value = false
    }
    suspend fun invokeAndReturn(title: String, text: String): DiaryEntry {
        val savedEntry = repository.saveEntry(currentEntryState.value?.filename, title, text)
        currentEntryState.value = null
        isEditingState.value = false
        return savedEntry
    }
}