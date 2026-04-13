package com.example.prac6_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.prac6_1.data.local.DiaryLocalDataSource
import com.example.prac6_1.data.repository.DiaryRepositoryImpl
import com.example.prac6_1.domain.model.DiaryEntry
import com.example.prac6_1.domain.usecase.*
import com.example.prac6_1.presentation.ui.screens.EditorScreen
import com.example.prac6_1.presentation.ui.screens.ListScreen
import com.example.prac6_1.presentation.ui.theme.DiaryTheme
import com.example.prac6_1.presentation.viewmodel.DiaryViewModel
import androidx.compose.runtime.Composable
import kotlinx.coroutines.flow.MutableStateFlow

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: DiaryViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel = createDiaryViewModel()

        setContent {
            DiaryTheme {
                DiaryApp(viewModel)
            }
        }
    }

    private fun createDiaryViewModel(): DiaryViewModel {
        val localDataSource = DiaryLocalDataSource(this)
        val repository = DiaryRepositoryImpl(localDataSource)

        val currentEntryState = MutableStateFlow<DiaryEntry?>(null)
        val isEditingState = MutableStateFlow(false)

        return DiaryViewModel(
            getAllEntriesUseCase = GetAllEntriesUseCase(repository),
            createNewEntryUseCase = CreateNewEntryUseCase(currentEntryState, isEditingState),
            editEntryUseCase = EditEntryUseCase(currentEntryState, isEditingState),
            saveEntryUseCase = SaveEntryUseCase(repository, currentEntryState, isEditingState),
            deleteEntryUseCase = DeleteEntryUseCase(repository),
            closeEditorUseCase = CloseEditorUseCase(currentEntryState, isEditingState)
        )
    }
}

@Composable
fun DiaryApp(viewModel: DiaryViewModel) {
    val isEditing by viewModel.isEditing.collectAsState()
    val entries by viewModel.entries.collectAsState()
    val currentEntry by viewModel.currentEntry.collectAsState()

    if (isEditing) {
        EditorScreen(
            currentEntry = currentEntry,
            onClose = { viewModel.closeEditor() },
            onSave = { title, text -> viewModel.saveEntry(title, text) }
        )
    } else {
        ListScreen(
            entries = entries,
            onCreateNewEntry = { viewModel.createNewEntry() },
            onEditEntry = { viewModel.editEntry(it) },
            onDeleteEntry = { viewModel.deleteEntry(it) }
        )
    }
}