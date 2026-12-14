package com.example.notely.core.data.mapper


import com.example.notely.core.model.Note
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant

import com.example.notely.core.database.model.NoteEntity



internal fun NoteEntity.toModel(): Note = Note(
    id = id,
    title = title,
    body = body,
    updatedAt = Instant.ofEpochMilli(updatedAt),
    isPinned = isPinned,
)

internal fun Note.toEntity(): NoteEntity = NoteEntity(
    id = id,
    title = title,
    body = body,
    updatedAt = updatedAt.toEpochMilli(),
    isPinned = isPinned,
)

internal fun List<NoteEntity>.toModels(): List<Note> = map(NoteEntity::toModel)