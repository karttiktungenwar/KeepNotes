package com.app.keepnotes.features.notes.domain.use_case

import com.app.keepnotes.features.notes.domain.model.Note
import com.app.keepnotes.features.notes.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class GetNotesUseCase(private val repository: NoteRepository) {
    operator fun invoke(): Flow<List<Note>> = repository.getNotes()
}

class UpsertNoteUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(note: Note) = repository.upsertNote(note)
}

class DeleteNoteUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(id: Long) = repository.deleteNote(id)
}

class LogoutUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke() = repository.logout()
}
