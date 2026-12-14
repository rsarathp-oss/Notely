package com.example.notely.core.database.di

import android.content.Context
import androidx.room3.Room
import com.example.notely.core.database.NotelyDatabase
import com.example.notely.core.database.dao.NoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NotelyDatabase =
        Room.databaseBuilder(context, NotelyDatabase::class.java, "notely.db").build()

    @Provides
    fun provideNoteDao(db: NotelyDatabase): NoteDao = db.noteDao()
}