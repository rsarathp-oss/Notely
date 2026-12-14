package com.example.notely.core.database.model

import androidx.room3.PrimaryKey
import androidx.room3.Entity

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey val id: String,
    val title: String,
    val body: String,
    val updatedAt: Long,          // epoch millis
    val isPinned: Boolean,
)