package com.example.notely.feature.editor.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.notely.feature.editor.EditorRoute

const val NOTE_ID_ARG = "noteId"
const val EDITOR_ROUTE = "editor"
private const val EDITOR_ROUTE_PATTERN = "$EDITOR_ROUTE?$NOTE_ID_ARG={$NOTE_ID_ARG}"

fun NavController.navigateToEditor(noteId: String? = null) {
    val route = if (noteId == null) EDITOR_ROUTE else "$EDITOR_ROUTE?$NOTE_ID_ARG=$noteId"
    navigate(route)
}

fun NavGraphBuilder.editorScreen(onBack: () -> Unit) {
    composable(
        route = EDITOR_ROUTE_PATTERN,
        arguments = listOf(
            navArgument(NOTE_ID_ARG) {
                type = NavType.StringType
                nullable = true
                defaultValue = null
            },
        ),
    ) {
        EditorRoute(onBack = onBack)
    }
}