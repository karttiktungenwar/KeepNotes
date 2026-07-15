package com.app.keepnotes.features.notes.presentation

import com.app.keepnotes.features.notes.domain.model.Note

data class NoteUiState(
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
)
