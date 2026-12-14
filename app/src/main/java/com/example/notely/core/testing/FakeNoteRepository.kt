package com.example.notely.core.testing



import com.example.notely.core.domain.repository.NoteRepository
import com.example.notely.core.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update

class FakeNoteRepository : NoteRepository {
    private val notes = MutableStateFlow<List<Note>>(emptyList())
    var shouldFail = false

    override fun observeNotes(): Flow<List<Note>> =
        if (shouldFail) flow { throw IllegalStateException("boom") } else notes

    override suspend fun getNote(id: String) = notes.value.firstOrNull { it.id == id }

    override suspend fun upsert(note: Note) {
        notes.update { list -> list.filterNot { it.id == note.id } + note }
    }

    override suspend fun delete(id: String) {
        notes.update { list -> list.filterNot { it.id == id } }
    }

    fun emit(list: List<Note>) { notes.value = list }
}