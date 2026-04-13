package com.example.prac6_1.domain.usecase

import com.example.prac6_1.domain.model.DiaryEntry
import kotlinx.coroutines.flow.MutableStateFlow

class CreateNewEntryUseCase(
    private val currentEntryState: MutableStateFlow<DiaryEntry?>,
    private val isEditingState: MutableStateFlow<Boolean>
) {
    operator fun invoke() {
        currentEntryState.value = null
        isEditingState.value = true
    }
}