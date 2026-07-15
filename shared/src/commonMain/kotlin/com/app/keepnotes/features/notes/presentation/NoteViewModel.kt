package com.app.keepnotes.features.notes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.keepnotes.core.error.LogoutResult
import com.app.keepnotes.core.error.Result
import com.app.keepnotes.features.notes.domain.model.Note
import com.app.keepnotes.features.notes.domain.use_case.DeleteNoteUseCase
import com.app.keepnotes.features.notes.domain.use_case.GetNotesUseCase
import com.app.keepnotes.features.notes.domain.use_case.LogoutUseCase
import com.app.keepnotes.features.notes.domain.use_case.UpsertNoteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.ExperimentalTime

class NoteViewModel(
    private val getNotesUseCase: GetNotesUseCase,
    private val upsertNoteUseCase: UpsertNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)
    private val _notes = getNotesUseCase()

    val state: StateFlow<NoteUiState> = combine(_notes, _isLoading, _error) { notes, isLoading, error ->
        NoteUiState(
            notes = notes,
            isLoading = isLoading,
            error = error
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NoteUiState())

    @OptIn(ExperimentalTime::class)
    fun onSaveNote(id: Long?, title: String, content: String) {
        viewModelScope.launch {
            _error.update { null }
            val note = Note(
                id = id,
                title = title,
                content = content,
                createdAt = kotlin.time.Clock.System.now().toEpochMilliseconds()
            )
            val result = upsertNoteUseCase(note)
            if (result is Result.Error) {
                _error.update { result.error.message }
            }
        }
    }

    fun onDeleteNote(id: Long) {
        viewModelScope.launch {
            _error.update { null }
            val result = deleteNoteUseCase(id)
            if (result is Result.Error) {
                _error.update { result.error.message }
            }
        }
    }

    suspend fun logout(): LogoutResult {
        return when (val result = logoutUseCase()) {
            is Result.Success -> LogoutResult.Success
            is Result.Error -> LogoutResult.Error(result.error.message)
        }
    }
}
