package com.example.notely.feature.notes



import androidx.compose.runtime.Immutable
import com.example.notely.core.model.Note

sealed interface NotesUiState {
    data object Loading : NotesUiState

    @Immutable
    data class Success(val notes: List<Note>) : NotesUiState

    data class Error(val message: String) : NotesUiState
}