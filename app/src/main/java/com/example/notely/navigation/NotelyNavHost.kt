package com.example.notely.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.notely.feature.notes.navigation.NOTES_ROUTE
import com.example.notely.feature.notes.navigation.notesScreen


import com.example.notely.feature.editor.navigation.editorScreen
import com.example.notely.feature.editor.navigation.navigateToEditor
@Composable
fun NotelyNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = NOTES_ROUTE) {
        notesScreen(
            onAddNote = { navController.navigateToEditor() },
            onNoteClick = { id -> navController.navigateToEditor(id) },
        )
        editorScreen(onBack = { navController.popBackStack() })
    }
}