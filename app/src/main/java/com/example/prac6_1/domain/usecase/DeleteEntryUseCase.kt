package com.example.prac6_1.domain.usecase

import com.example.prac6_1.domain.repository.DiaryRepository

class DeleteEntryUseCase(
    private val repository: DiaryRepository
) {
    suspend operator fun invoke(filename: String) {
        repository.deleteEntry(filename)
    }
}