package com.app.keepnotes

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.keepnotes.app.di.initKoin
import com.app.keepnotes.features.login.presentation.LoginAuthScreen
import com.app.keepnotes.features.splashscreen.presentation.SplashScreen
import com.app.keepnotes.features.notes.presentation.NoteScreen
import com.app.keepnotes.features.notes.presentation.AddNoteScreen
import com.app.keepnotes.features.notes.presentation.NoteViewModel
import com.app.keepnotes.theme.KeepNoteTheme
import kotlinx.serialization.Serializable
import org.koin.compose.KoinContext
import org.koin.compose.viewmodel.koinViewModel
import androidx.navigation.toRoute
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Serializable
object LoginAuthRoute
@Serializable
object SplashRoute
@Serializable
object NoteRoute
@Serializable
data class AddNoteRoute(val id: Long? = null)
@Composable
@Preview
fun App() {
    KoinContext {
        KeepNoteTheme {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = SplashRoute,
            ) {
                composable<SplashRoute> {
                    SplashScreen(navController = navController)
                }
                composable<LoginAuthRoute> {
                    LoginAuthScreen(navController = navController)
                }
                composable<NoteRoute> {
                    NoteScreen(
                        navController = navController,
                        onAddNote = {
                            navController.navigate(AddNoteRoute())
                        },
                        onNoteClick = { note ->
                            navController.navigate(AddNoteRoute(id = note.id))
                        }
                    )
                }
                composable<AddNoteRoute> { backStackEntry ->
                    val route: AddNoteRoute = backStackEntry.toRoute()
                    val viewModel: NoteViewModel = koinViewModel()
                    val state by viewModel.state.collectAsState()
                    val note = state.notes.find { it.id == route.id }

                    AddNoteScreen(
                        note = note,
                        navController = navController,
                        onSave = { title, content ->
                            viewModel.onSaveNote(route.id, title, content)
                        }
                    )
                }
            }
        }
    }
}


