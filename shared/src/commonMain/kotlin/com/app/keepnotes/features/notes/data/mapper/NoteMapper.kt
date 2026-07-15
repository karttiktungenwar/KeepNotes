package com.app.keepnotes.features.notes.data.mapper

import com.app.keepnotes.database.NoteEntity
import com.app.keepnotes.features.notes.domain.model.Note

fun NoteEntity.toNote(): Note {
    return Note(
        id = id,
        title = title,
        content = content,
        createdAt = createdAt
    )
}

fun Note.toNoteEntity(): NoteEntity {
    return NoteEntity(
        id = id ?: 0L,
        title = title,
        content = content,
        createdAt = createdAt
    )
}
