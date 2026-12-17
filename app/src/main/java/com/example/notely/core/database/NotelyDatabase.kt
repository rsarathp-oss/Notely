package com.example.notely.core.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.notely.core.database.dao.NoteDao
import com.example.notely.core.database.model.NoteEntity

@Database(entities = [NoteEntity::class], version = 1, exportSchema = true)
abstract class NotelyDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}