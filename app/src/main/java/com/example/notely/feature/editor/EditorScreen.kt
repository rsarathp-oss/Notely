package com.example.notely.feature.editor



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.notely.core.designsystems.theme.NotelyTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorScreen(
    state: EditorUiState,
    snackbarHostState: SnackbarHostState,
    onTitleChange: (String) -> Unit,
    onBodyChange: (String) -> Unit,
    onPinToggle: () -> Unit,
    onSave: () -> Unit,
    onDelete: () -> Unit,
    onDeleteConfirm: () -> Unit,
    onDeleteDismiss: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(if (state.isNewNote) "New note" else "Edit note") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onPinToggle) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = if (state.isPinned) "Unpin" else "Pin",
                            tint = if (state.isPinned) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (!state.isNewNote) {
                        IconButton(onClick = onDelete) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete")
                        }
                    }
                    IconButton(onClick = onSave) {
                        Icon(Icons.Filled.Check, contentDescription = "Save")
                    }
                },
            )
        },
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = state.title,
                    onValueChange = onTitleChange,
                    label = { Text("Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = state.body,
                    onValueChange = onBodyChange,
                    label = { Text("Note") },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 200.dp),
                )
            }
        }

        if (state.showDeleteDialog) {
            AlertDialog(
                onDismissRequest = onDeleteDismiss,
                title = { Text("Delete note?") },
                text = { Text("This cannot be undone.") },
                confirmButton = { TextButton(onClick = onDeleteConfirm) { Text("Delete") } },
                dismissButton = { TextButton(onClick = onDeleteDismiss) { Text("Cancel") } },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NewNotePreview() = NotelyTheme {
    EditorScreen(EditorUiState(), SnackbarHostState(), {}, {}, {}, {}, {}, {}, {}, {})
}

@Preview(showBackground = true)
@Composable
private fun EditPreview() = NotelyTheme {
    EditorScreen(
        EditorUiState(title = "Groceries", body = "Milk, eggs", isPinned = true, isNewNote = false),
        SnackbarHostState(), {}, {}, {}, {}, {}, {}, {}, {},
    )
}

@Preview(showBackground = true)
@Composable
private fun DeleteDialogPreview() = NotelyTheme {
    EditorScreen(
        EditorUiState(title = "Groceries", isNewNote = false, showDeleteDialog = true),
        SnackbarHostState(), {}, {}, {}, {}, {}, {}, {}, {},
    )
}