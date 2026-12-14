package com.example.notely.core.domain.usecase

import app.cash.turbine.test
import com.example.notely.core.model.Note
import com.example.notely.core.testing.FakeNoteRepository
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.Instant
import kotlin.test.assertEquals

class GetNotesUseCaseTest {
    private val repo = FakeNoteRepository()
    private val useCase = GetNotesUseCase(repo)

    @Test
    fun invoke_emitsRepositoryNotes() = runTest {
        val note = Note("1", "t", "b", Instant.EPOCH)
        repo.emit(listOf(note))

        useCase().test {
            assertEquals(listOf(note), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}