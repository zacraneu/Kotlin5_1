package com.example.prac6_1.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prac6_1.domain.model.DiaryEntry
import com.example.prac6_1.domain.usecase.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DiaryViewModel(
    private val getAllEntriesUseCase: GetAllEntriesUseCase,
    private val createNewEntryUseCase: CreateNewEntryUseCase,
    private val editEntryUseCase: EditEntryUseCase,
    private val saveEntryUseCase: SaveEntryUseCase,
    private val deleteEntryUseCase: DeleteEntryUseCase,
    private val closeEditorUseCase: CloseEditorUseCase
) : ViewModel() {

    private val _entries = MutableStateFlow<List<DiaryEntry>>(emptyList())
    val entries: StateFlow<List<DiaryEntry>> = _entries.asStateFlow()

    private val _currentEntry = MutableStateFlow<DiaryEntry?>(null)
    val currentEntry: StateFlow<DiaryEntry?> = _currentEntry.asStateFlow()

    private val _isEditing = MutableStateFlow(false)
    val isEditing: StateFlow<Boolean> = _isEditing.asStateFlow()

    init {
        loadEntries()
    }

    private fun loadEntries() {
        viewModelScope.launch {
            getAllEntriesUseCase().collect { entryList ->
                _entries.value = entryList
            }
        }
    }

    fun createNewEntry() {
        createNewEntryUseCase()
        _isEditing.value = true
        _currentEntry.value = null
    }

    fun editEntry(entry: DiaryEntry) {
        editEntryUseCase(entry)
        _isEditing.value = true
        _currentEntry.value = entry
    }

    fun saveEntry(title: String, text: String) {
        viewModelScope.launch {
            val savedEntry = saveEntryUseCase.invokeAndReturn(title, text)

            if (_currentEntry.value == null) {
                _entries.value = listOf(savedEntry) + _entries.value
            } else {
                _entries.value = _entries.value.map { entry ->
                    if (entry.filename == savedEntry.filename) savedEntry else entry
                }.sortedByDescending { it.timestamp }
            }

            _isEditing.value = false
            _currentEntry.value = null
        }
    }

    fun deleteEntry(filename: String) {
        viewModelScope.launch {
            deleteEntryUseCase(filename)
            _entries.value = _entries.value.filter { it.filename != filename }
        }
    }

    fun closeEditor() {
        closeEditorUseCase()
        _isEditing.value = false
        _currentEntry.value = null
    }
}