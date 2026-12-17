package com.example.notely.feature.editor

data class EditorUiState(
    val title: String = "",
    val body: String = "",
    val isPinned: Boolean = false,
    val isNewNote: Boolean = true,
    val isLoading: Boolean = false,
    val showDeleteDialog: Boolean = false,
)