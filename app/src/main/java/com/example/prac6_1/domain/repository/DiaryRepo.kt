package com.example.prac6_1.domain.repository

import com.example.prac6_1.domain.model.DiaryEntry
import kotlinx.coroutines.flow.Flow

interface DiaryRepository {
    fun getAllEntries(): Flow<List<DiaryEntry>>
    suspend fun saveEntry(filename: String?, title: String, text: String): DiaryEntry
    suspend fun deleteEntry(filename: String)
    suspend fun getEntryByFilename(filename: String): DiaryEntry?
}