package com.app.keepnotes.features.notes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.keepnotes.core.error.LogoutResult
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
import kotlinx.coroutines.launch
import kotlin.time.ExperimentalTime

class NoteViewModel(
    private val getNotesUseCase: GetNotesUseCase,
    private val upsertNoteUseCase: UpsertNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    private val _notes = getNotesUseCase()

    val state: StateFlow<NoteUiState> = combine(_notes, _isLoading) { notes, isLoading ->
        NoteUiState(
            notes = notes,
            isLoading = isLoading
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NoteUiState())

    @OptIn(ExperimentalTime::class)
    fun onSaveNote(id: Long?, title: String, content: String) {
        viewModelScope.launch {
            val note = Note(
                id = id,
                title = title,
                content = content,
                createdAt = kotlin.time.Clock.System.now().toEpochMilliseconds()
            )
            upsertNoteUseCase(note)
        }
    }

    fun onDeleteNote(id: Long) {
        viewModelScope.launch {
            deleteNoteUseCase(id)
        }
    }

    suspend fun logout(): LogoutResult {
        return try {
            logoutUseCase()
            LogoutResult.Success
        } catch (e: Exception) {
            LogoutResult.Error(e.message ?: "Logout failed")
        }
    }
}
