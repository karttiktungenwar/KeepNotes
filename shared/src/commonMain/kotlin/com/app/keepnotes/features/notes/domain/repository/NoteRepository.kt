package com.app.keepnotes.features.notes.domain.repository

import com.app.keepnotes.features.notes.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getNotes(): Flow<List<Note>>
    suspend fun getNoteById(id: Long): Note?
    suspend fun upsertNote(note: Note)
    suspend fun deleteNote(id: Long)
    suspend fun logout()
}
