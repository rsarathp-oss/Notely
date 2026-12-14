package com.example.notely.core.domain.usecase



import com.example.notely.core.domain.repository.NoteRepository
import com.example.notely.core.model.Note
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNotesUseCase @Inject constructor(
    private val repository: NoteRepository,
) {
    operator fun invoke(): Flow<List<Note>> = repository.observeNotes()
}