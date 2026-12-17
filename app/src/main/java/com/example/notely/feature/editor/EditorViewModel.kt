package com.example.notely.feature.editor


import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notely.core.domain.usecase.DeleteNoteUseCase
import com.example.notely.core.domain.usecase.GetNoteUseCase
import com.example.notely.core.domain.usecase.SaveNoteResult
import com.example.notely.core.domain.usecase.SaveNoteUseCase
import com.example.notely.feature.editor.navigation.NOTE_ID_ARG
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditorViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getNote: GetNoteUseCase,
    private val saveNote: SaveNoteUseCase,
    private val deleteNote: DeleteNoteUseCase,
) : ViewModel() {

    private val noteId: String? = savedStateHandle[NOTE_ID_ARG]

    private val _uiState = MutableStateFlow(
        EditorUiState(isNewNote = noteId == null, isLoading = noteId != null),
    )
    val uiState: StateFlow<EditorUiState> = _uiState.asStateFlow()

    private val _events = Channel<EditorEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        noteId?.let(::loadNote)
    }

    private fun loadNote(id: String) = viewModelScope.launch {
        val note = getNote(id)
        if (note == null) {
            _events.send(EditorEvent.ShowMessage("Note not found"))
            _events.send(EditorEvent.NavigateBack)
        } else {
            _uiState.update {
                it.copy(title = note.title, body = note.body, isPinned = note.isPinned, isLoading = false)
            }
        }
    }

    fun onTitleChange(value: String) = _uiState.update { it.copy(title = value) }
    fun onBodyChange(value: String) = _uiState.update { it.copy(body = value) }
    fun onPinToggle() = _uiState.update { it.copy(isPinned = !it.isPinned) }

    fun onSaveClick() = viewModelScope.launch {
        val s = _uiState.value
        when (saveNote(noteId, s.title, s.body, s.isPinned)) {
            is SaveNoteResult.Success -> _events.send(EditorEvent.NavigateBack)
            SaveNoteResult.EmptyNote -> _events.send(EditorEvent.ShowMessage("Add a title or some text"))
        }
    }

    fun onDeleteClick() = _uiState.update { it.copy(showDeleteDialog = true) }
    fun onDeleteDismiss() = _uiState.update { it.copy(showDeleteDialog = false) }

    fun onDeleteConfirm() = viewModelScope.launch {
        _uiState.update { it.copy(showDeleteDialog = false) }
        noteId?.let { deleteNote(it) }
        _events.send(EditorEvent.NavigateBack)
    }
}