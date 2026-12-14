package com.example.notely.core.data.repository



import app.cash.turbine.test
import com.example.notely.core.data.fake.FakeNoteDao
import com.example.notely.core.model.Note
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
class NoteRepositoryImplTest {

    private val fixed = Instant.parse("2026-01-01T00:00:00Z")
    private val clock = Clock.fixed(fixed, ZoneOffset.UTC)
    private val repo = NoteRepositoryImpl(FakeNoteDao(), clock)

    @Test
    fun upsert_stampsUpdatedAtFromClock() = runTest {
        repo.upsert(Note("1", "t", "b", Instant.EPOCH))

        assertEquals(fixed, repo.getNote("1")?.updatedAt)
    }

    @Test
    fun observeNotes_emitsMappedModels() = runTest {
        repo.upsert(Note("1", "t", "b", Instant.EPOCH, isPinned = true))

        repo.observeNotes().test {
            val note = awaitItem().single()
            assertEquals("t", note.title)
            assertTrue(note.isPinned)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun delete_removesNote() = runTest {
        repo.upsert(Note("1", "t", "b", Instant.EPOCH))

        repo.delete("1")

        assertNull(repo.getNote("1"))
    }
}