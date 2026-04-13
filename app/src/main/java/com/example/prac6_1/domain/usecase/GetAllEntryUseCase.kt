package com.example.prac6_1.domain.usecase

import com.example.prac6_1.domain.model.DiaryEntry
import com.example.prac6_1.domain.repository.DiaryRepository
import kotlinx.coroutines.flow.Flow

class GetAllEntriesUseCase(
    private val repository: DiaryRepository
) {
    operator fun invoke(): Flow<List<DiaryEntry>> = repository.getAllEntries()
}