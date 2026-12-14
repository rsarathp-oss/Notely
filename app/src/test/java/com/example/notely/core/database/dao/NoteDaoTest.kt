package com.example.notely.core.database.dao

import androidx.room3.Room
import androidx.test.core.app.ApplicationProvider
import app.cash.turbine.test
import com.example.notely.core.database.NotelyDatabase
import com.example.notely.core.database.model.NoteEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
@RunWith(RobolectricTestRunner::class)
class NoteDaoTest {
    private lateinit var db: NotelyDatabase
    private lateinit var dao: NoteDao

    @Before fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(), NotelyDatabase::class.java
        ).allowMainThreadQueries().build()
        dao = db.noteDao()
    }

    @After fun tearDown() = db.close()

    private fun entity(id: String, pinned: Boolean = false, updatedAt: Long = 0) =
        NoteEntity(id, "title-$id", "body", updatedAt, pinned)

    @Test fun observeAll_sortsPinnedFirstThenNewest() = runTest {
        dao.upsert(entity("a", updatedAt = 1))
        dao.upsert(entity("b", updatedAt = 2))
        dao.upsert(entity("c", pinned = true, updatedAt = 0))

        dao.observeAll().test {
            assertEquals(listOf("c", "b", "a"), awaitItem().map { it.id })
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test fun upsert_existingId_updatesInsteadOfDuplicating() = runTest {
        dao.upsert(entity("a"))
        dao.upsert(entity("a").copy(title = "changed"))
        assertEquals("changed", dao.getById("a")?.title)
        dao.observeAll().test { assertEquals(1, awaitItem().size); cancelAndIgnoreRemainingEvents() }
    }

    @Test fun delete_removesRow() = runTest {
        dao.upsert(entity("a"))
        dao.deleteById("a")
        assertNull(dao.getById("a"))
    }
}