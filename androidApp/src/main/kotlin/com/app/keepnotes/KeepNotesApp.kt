package com.app.keepnotes

import android.app.Application
import com.app.keepnotes.app.di.initKoin
import org.koin.android.ext.koin.androidContext

class KeepNotesApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@KeepNotesApp)
        }
    }
}
