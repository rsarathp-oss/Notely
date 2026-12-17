package com.example.notely.core.domain.usecase



import com.example.notely.core.testing.FakeNoteRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class SaveNoteUseCaseTest {
    private val repo = FakeNoteRepository()
    private val useCase = SaveNoteUseCase(repo)

    @Test
    fun blankTitleAndBody_returnsEmptyNote_andSavesNothing() = runTest {
        val result = useCase(id = null, title = "  ", body = "", isPinned = false)

        assertEquals(SaveNoteResult.EmptyNote, result)
        assertTrue(repo.observeNotes().first().isEmpty())
    }

    @Test
    fun newNote_generatesId_andTrimsText() = runTest {
        val result = useCase(null, "  Title ", " Body ", true) as SaveNoteResult.Success

        val saved = repo.getNote(result.id)!!
        assertTrue(result.id.isNotBlank())
        assertEquals("Title", saved.title)
        assertEquals("Body", saved.body)
        assertTrue(saved.isPinned)
    }

    @Test
    fun existingId_updatesInsteadOfCreating() = runTest {
        val first = useCase(null, "A", "", false) as SaveNoteResult.Success
        useCase(first.id, "B", "", false)

        val all = repo.observeNotes().first()
        assertEquals(1, all.size)
        assertEquals("B", all.single().title)
    }
}