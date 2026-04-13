package com.example.prac6_1.data.repository

import com.example.prac6_1.data.local.DiaryLocalDataSource
import com.example.prac6_1.domain.model.DiaryEntry
import com.example.prac6_1.domain.repository.DiaryRepository
import kotlinx.coroutines.flow.Flow

class DiaryRepositoryImpl(
    private val localDataSource: DiaryLocalDataSource
) : DiaryRepository {

    override fun getAllEntries(): Flow<List<DiaryEntry>> = localDataSource.observeEntries()

    override suspend fun saveEntry(filename: String?, title: String, text: String): DiaryEntry {
        return localDataSource.saveEntry(filename, title, text)
    }

    override suspend fun deleteEntry(filename: String) {
        localDataSource.deleteEntry(filename)
    }

    override suspend fun getEntryByFilename(filename: String): DiaryEntry? {
        return localDataSource.getEntryByFilename(filename)
    }
}