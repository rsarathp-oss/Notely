package com.example.notely.core.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import  com.example.notely.core.data.mapper.toEntity
import  com.example.notely.core.data.mapper.toModel
import com.example.notely.core.database.dao.NoteDao
import com.example.notely.core.database.model.NoteEntity
import com.example.notely.core.domain.repository.NoteRepository
import com.example.notely.core.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Clock
import javax.inject.Inject

internal class NoteRepositoryImpl
@RequiresApi(Build.VERSION_CODES.O)
@Inject constructor(
    private val dao: NoteDao,
    private val clock: Clock,
) : NoteRepository {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeNotes(): Flow<List<Note>> =
        dao.observeAll().map { list -> list.map(NoteEntity::toModel) }


    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getNote(id: String): Note? = dao.getById(id)?.toModel()


    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun upsert(note: Note) {
        dao.upsert(note.copy(updatedAt = clock.instant()).toEntity())
    }

    override suspend fun delete(id: String) = dao.deleteById(id)
}

