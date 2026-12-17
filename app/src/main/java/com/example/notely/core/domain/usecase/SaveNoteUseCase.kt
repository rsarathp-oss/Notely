package com.example.notely.core.domain.usecase

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.notely.core.domain.repository.NoteRepository
import com.example.notely.core.model.Note
import java.time.Instant
import java.util.UUID
import javax.inject.Inject

sealed interface SaveNoteResult {
    data class Success(val id: String) : SaveNoteResult
    data object EmptyNote : SaveNoteResult
}

class SaveNoteUseCase @Inject constructor(
    private val repository: NoteRepository,
) {
    @RequiresApi(Build.VERSION_CODES.O)
    suspend operator fun invoke(
        id: String?,
        title: String,
        body: String,
        isPinned: Boolean,
    ): SaveNoteResult {
        if (title.isBlank() && body.isBlank()) return SaveNoteResult.EmptyNote

        val noteId = id ?: UUID.randomUUID().toString()
        repository.upsert(
            Note(
                id = noteId,
                title = title.trim(),
                body = body.trim(),
                updatedAt = Instant.EPOCH,   // ignored: the repository stamps the real time
                isPinned = isPinned,
            ),
        )
        return SaveNoteResult.Success(noteId)
    }
}