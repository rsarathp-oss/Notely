package com.example.notely.core.domain.usecase

import com.example.notely.core.domain.repository.NoteRepository
import com.example.notely.core.model.Note
import javax.inject.Inject

class GetNoteUseCase @Inject constructor(private val repository: NoteRepository) {
    suspend operator fun invoke(id: String): Note? = repository.getNote(id)
}

class DeleteNoteUseCase @Inject constructor(private val repository: NoteRepository) {
    suspend operator fun invoke(id: String) = repository.delete(id)
}