package com.example.notely.core.database

@Database(entities = [NoteEntity::class], version = 1, exportSchema = true)
abstract class NotelyDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}