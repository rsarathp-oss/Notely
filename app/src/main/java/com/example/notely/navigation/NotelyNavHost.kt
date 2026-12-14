package com.example.notely.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.notely.feature.notes.navigation.NOTES_ROUTE
import com.example.notely.feature.notes.navigation.notesScreen

@Composable
fun NotelyNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = NOTES_ROUTE) {
        notesScreen(
            onAddNote = { /* Phase 3: navigate to editor */ },
            onNoteClick = { /* Phase 3: navigate to editor(id) */ },
        )
    }
}