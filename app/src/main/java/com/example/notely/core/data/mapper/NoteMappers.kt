package com.example.notely.core.data.mapper


import android.os.Build
import androidx.annotation.RequiresApi
import com.example.notely.core.database.model.NoteEntity
import com.example.notely.core.model.Note
import java.time.Instant

@RequiresApi(Build.VERSION_CODES.O)
internal fun NoteEntity.toModel() = Note(
    id = id, title = title, body = body,
    updatedAt = Instant.ofEpochMilli(updatedAt), isPinned = isPinned,
)

@RequiresApi(Build.VERSION_CODES.O)
internal fun Note.toEntity() = NoteEntity(
    id = id, title = title, body = body,
    updatedAt = updatedAt.toEpochMilli(), isPinned = isPinned,
)