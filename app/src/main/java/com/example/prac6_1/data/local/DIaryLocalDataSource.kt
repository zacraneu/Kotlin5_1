package com.example.prac6_1.data.local

import android.content.Context
import com.example.prac6_1.domain.model.DiaryEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import java.io.File

class DiaryLocalDataSource(private val context: Context) {

    suspend fun getAllEntries(): List<DiaryEntry> = withContext(Dispatchers.IO) {
        val files = context.filesDir.listFiles() ?: emptyArray()
        files
            .filter { it.isFile && it.name.endsWith(".txt") }
            .map { parseEntry(it) }
            .sortedByDescending { it.timestamp }
    }

    fun observeEntries(): Flow<List<DiaryEntry>> = flow {
        emit(getAllEntries())
    }

    suspend fun saveEntry(filename: String?, title: String, text: String): DiaryEntry = withContext(Dispatchers.IO) {
        val contentToSave = if (title.isNotEmpty()) "$title\n$text" else text
        val finalFilename = filename ?: "${System.currentTimeMillis()}_${title.take(20).replace(" ", "_")}.txt"

        val file = File(context.filesDir, finalFilename)
        file.writeText(contentToSave)

        parseEntry(file)
    }

    suspend fun deleteEntry(filename: String) = withContext(Dispatchers.IO) {
        val file = File(context.filesDir, filename)
        file.delete()
    }

    suspend fun getEntryByFilename(filename: String): DiaryEntry? = withContext(Dispatchers.IO) {
        val file = File(context.filesDir, filename)
        if (file.exists()) parseEntry(file) else null
    }

    private fun parseEntry(file: File): DiaryEntry {
        val content = file.readText()
        val lines = content.split("\n", limit = 2)
        val title = if (lines.size > 1 && lines[0].isNotEmpty()) lines[0] else "Без названия"
        val text = if (lines.size > 1) lines[1] else lines[0]
        val preview = text.take(40).replace("\n", " ")
        val timestamp = file.lastModified()

        return DiaryEntry(
            filename = file.name,
            title = title,
            text = content,
            timestamp = timestamp,
            preview = preview
        )
    }
}