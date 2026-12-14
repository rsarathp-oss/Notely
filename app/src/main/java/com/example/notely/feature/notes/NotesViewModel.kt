package com.example.notely.feature.notes



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notely.core.domain.usecase.GetNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    getNotes: GetNotesUseCase,
) : ViewModel() {

    val uiState: StateFlow<NotesUiState> = getNotes()
        .map<List<com.example.notely.core.model.Note>, NotesUiState> { NotesUiState.Success(it) }
        .catch { emit(NotesUiState.Error(it.message ?: "Something went wrong")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = NotesUiState.Loading,
        )
}