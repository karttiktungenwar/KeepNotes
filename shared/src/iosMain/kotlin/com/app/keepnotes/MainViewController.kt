package com.app.keepnotes

import androidx.compose.ui.window.ComposeUIViewController
import com.app.keepnotes.app.di.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}