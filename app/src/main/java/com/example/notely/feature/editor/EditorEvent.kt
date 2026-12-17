package com.example.notely.feature.editor

sealed interface EditorEvent {
    data object NavigateBack : EditorEvent
    data class ShowMessage(val text: String) : EditorEvent
}