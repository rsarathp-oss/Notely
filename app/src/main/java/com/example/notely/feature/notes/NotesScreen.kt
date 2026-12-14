package com.example.notely.feature.notes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.notely.core.designsystems.theme.NotelyTheme
import com.example.notely.core.model.Note
import java.time.Instant

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(
    state: NotesUiState,
    onAddNote: () -> Unit,
    onNoteClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Notely") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddNote) {
                Icon(Icons.Default.Add, contentDescription = "Add note")
            }
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (state) {
                NotesUiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is NotesUiState.Error -> Text(state.message, Modifier.align(Alignment.Center))
                is NotesUiState.Success ->
                    if (state.notes.isEmpty()) {
                        Text("No notes yet. Tap + to add one.", Modifier.align(Alignment.Center))
                    } else {
                        NotesList(state.notes, onNoteClick)
                    }
            }
        }
    }
}

@Composable
private fun NotesList(notes: List<Note>, onNoteClick: (String) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(items = notes, key = { it.id }) { note ->
            NoteItem(note, onClick = { onNoteClick(note.id) })
        }
    }
}

@Composable
private fun NoteItem(note: Note, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp)) {
            Text(note.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(note.body, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

private val sampleNotes = listOf(
    Note("1", "Groceries", "Milk, eggs, bread", Instant.EPOCH, isPinned = true),
    Note("2", "Interview prep", "Coroutines, Flow, Compose recomposition", Instant.EPOCH),
)

@Preview(showBackground = true)
@Composable
private fun SuccessPreview() = NotelyTheme { NotesScreen(NotesUiState.Success(sampleNotes), {}, {}) }

@Preview(showBackground = true)
@Composable
private fun EmptyPreview() = NotelyTheme { NotesScreen(NotesUiState.Success(emptyList()), {}, {}) }

@Preview(showBackground = true)
@Composable
private fun LoadingPreview() = NotelyTheme { NotesScreen(NotesUiState.Loading, {}, {}) }