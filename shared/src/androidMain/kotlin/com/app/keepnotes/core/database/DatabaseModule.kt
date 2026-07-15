package com.app.keepnotes.core.database

import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.app.keepnotes.database.NoteDatabase
import org.koin.dsl.module

actual val databaseModule = module {
    single {
        val driver = AndroidSqliteDriver(NoteDatabase.Schema, get(), "note.db")
        NoteDatabase(driver)
    }
}
