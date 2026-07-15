package com.app.keepnotes.features.notes.data.repository

import com.app.keepnotes.database.NoteDatabase
import com.app.keepnotes.features.notes.data.mapper.toNote
import com.app.keepnotes.features.notes.data.mapper.toNoteEntity
import com.app.keepnotes.features.notes.domain.model.Note
import com.app.keepnotes.features.notes.domain.repository.NoteRepository
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.app.keepnotes.core.error.Result
import com.app.keepnotes.core.error.safeDbCall
import com.app.keepnotes.core.error.safeStorageCall
import com.app.keepnotes.core.storage.LocalStorage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class NoteRepositoryImpl(
    db: NoteDatabase,
    private val localStorage: LocalStorage
) : NoteRepository {

    private val queries = db.noteQueries

    override fun getNotes(): Flow<List<Note>> {
        return queries.getAllNotes()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { entities ->
                entities.map { it.toNote() }
            }
    }

    override suspend fun getNoteById(id: Long): Result<Note?> {
        return safeDbCall {
            withContext(Dispatchers.IO) {
                queries.getNoteById(id).executeAsOneOrNull()?.toNote()
            }
        }
    }

    override suspend fun upsertNote(note: Note): Result<Unit> {
        return safeDbCall {
            withContext(Dispatchers.IO) {
                queries.insertNote(
                    id = note.id,
                    title = note.title,
                    content = note.content,
                    createdAt = note.createdAt
                )
            }
        }
    }

    override suspend fun deleteNote(id: Long): Result<Unit> {
        return safeDbCall {
            withContext(Dispatchers.IO) {
                queries.deleteNote(id)
            }
        }
    }

    override suspend fun logout(): Result<Unit> {
        return safeStorageCall {
            localStorage.clearAll()
        }
    }
}
