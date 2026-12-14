package com.example.notely.core.domain.repository

import com.example.notely.core.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun observeNotes(): Flow<List<Note>>
    suspend fun getNote(id: String): Note?
    suspend fun upsert(note: Note)
    suspend fun delete(id: String)
}