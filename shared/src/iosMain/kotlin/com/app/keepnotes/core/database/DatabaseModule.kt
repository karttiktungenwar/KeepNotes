package com.app.keepnotes.core.database

import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.app.keepnotes.database.NoteDatabase
import org.koin.dsl.module

actual val databaseModule = module {
    single {
        val driver = NativeSqliteDriver(NoteDatabase.Schema, "note.db")
        NoteDatabase(driver)
    }
}
