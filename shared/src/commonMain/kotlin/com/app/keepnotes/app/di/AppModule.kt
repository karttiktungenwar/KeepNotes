package com.app.keepnotes.app.di

import com.app.keepnotes.core.database.databaseModule
import com.app.keepnotes.core.network.createHttpClient
import com.app.keepnotes.core.storage.LocalStorage
import com.app.keepnotes.features.login.data.dataSource.remote.LoginAuthApi
import com.app.keepnotes.features.login.data.repository.LoginAuthRespiratoryImpl
import com.app.keepnotes.features.login.domain.useCase.LoginAuthUseCase
import com.app.keepnotes.features.login.domain.useCase.SaveAuthTokenUseCase
import com.app.keepnotes.features.login.domain.respiratory.LoginAuthRespiratory
import com.app.keepnotes.features.login.presentation.LoginAuthViewModel
import com.app.keepnotes.features.notes.data.repository.NoteRepositoryImpl
import com.app.keepnotes.features.notes.domain.repository.NoteRepository
import com.app.keepnotes.features.notes.domain.use_case.DeleteNoteUseCase
import com.app.keepnotes.features.notes.domain.use_case.GetNotesUseCase
import com.app.keepnotes.features.notes.domain.use_case.LogoutUseCase
import com.app.keepnotes.features.notes.domain.use_case.UpsertNoteUseCase
import com.app.keepnotes.features.notes.presentation.NoteViewModel
import com.app.keepnotes.features.splashscreen.data.repository.SplashRespiratoryImpl
import com.app.keepnotes.features.splashscreen.domain.repository.SplashRespiratory
import com.app.keepnotes.features.splashscreen.domain.useCase.GetAuthTokenUseCase
import com.app.keepnotes.features.splashscreen.presentation.SplashViewModel
import io.github.alexandereggers.ksecurestorage.IKSecureStorage
import io.github.alexandereggers.ksecurestorage.KSecureStorage
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.bind
import org.koin.dsl.module

private var isKoinInitialized = false

fun initKoin(appDeclaration: KoinAppDeclaration = {}) {
    if (isKoinInitialized) return
    startKoin {
        appDeclaration()
        modules(appModule, databaseModule, notesModule)
    }
    isKoinInitialized = true
}

val appModule = module {
    single<IKSecureStorage> { KSecureStorage() }
    single { createHttpClient() }
    single { LocalStorage(get()) }

    singleOf(::LoginAuthApi)
    singleOf(::LoginAuthRespiratoryImpl) bind LoginAuthRespiratory::class
    singleOf(::LoginAuthUseCase)
    singleOf(::SaveAuthTokenUseCase)
    singleOf(::SplashRespiratoryImpl) bind SplashRespiratory::class
    singleOf(::GetAuthTokenUseCase)

    viewModelOf(::LoginAuthViewModel)
    viewModelOf(::SplashViewModel)
}

val notesModule = module {
    singleOf(::NoteRepositoryImpl) bind NoteRepository::class
    singleOf(::GetNotesUseCase)
    singleOf(::UpsertNoteUseCase)
    singleOf(::DeleteNoteUseCase)
    singleOf(::LogoutUseCase)
    viewModelOf(::NoteViewModel)
}
