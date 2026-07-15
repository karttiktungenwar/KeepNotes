package com.app.keepnotes.features.notes.domain.model

data class Note(
    val id: Long?,
    val title: String,
    val content: String,
    val createdAt: Long
)
