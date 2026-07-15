package com.app.keepnotes.features.notes.domain.repository

import com.app.keepnotes.core.error.Result
import com.app.keepnotes.features.notes.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getNotes(): Flow<List<Note>>
    suspend fun getNoteById(id: Long): Result<Note?>
    suspend fun upsertNote(note: Note): Result<Unit>
    suspend fun deleteNote(id: Long): Result<Unit>
    suspend fun logout(): Result<Unit>
}
