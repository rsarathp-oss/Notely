package com.example.notely.feature.notes.navigation



import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.notely.feature.notes.NotesRoute

const val NOTES_ROUTE = "notes"

fun NavController.navigateToNotes() = navigate(NOTES_ROUTE)

fun NavGraphBuilder.notesScreen(
    onAddNote: () -> Unit,
    onNoteClick: (String) -> Unit,
) {
    composable(NOTES_ROUTE) {
        NotesRoute(onAddNote = onAddNote, onNoteClick = onNoteClick)
    }
}