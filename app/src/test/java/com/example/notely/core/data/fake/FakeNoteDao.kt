package com.example.notely.core.data.fake


import com.example.notely.core.database.dao.NoteDao
import com.example.notely.core.database.model.NoteEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
class FakeNoteDao : NoteDao {
    private val store = MutableStateFlow<Map<String, NoteEntity>>(emptyMap())

    override fun observeAll() = store.map { it.values.toList() }
    override suspend fun getById(id: String) = store.value[id]
    override suspend fun upsert(entity: NoteEntity) { store.update { it + (entity.id to entity) } }
    override suspend fun deleteById(id: String) { store.update { it - id } }
}