package com.example.notely.feature.notes

import app.cash.turbine.test
import com.example.notely.core.domain.usecase.GetNotesUseCase
import com.example.notely.core.model.Note
import com.example.notely.core.testing.FakeNoteRepository
import com.example.notely.core.testing.MainDispatcherRule
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import java.time.Instant
import kotlin.test.assertEquals

class NotesViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repo = FakeNoteRepository()

    private fun viewModel() = NotesViewModel(GetNotesUseCase(repo))

    @Test
    fun uiState_startsLoading_thenShowsNotes() = runTest {
        val note = Note("1", "t", "b", Instant.EPOCH)

        viewModel().uiState.test {
            assertEquals(NotesUiState.Loading, awaitItem())
            assertEquals(NotesUiState.Success(emptyList()), awaitItem())

            repo.emit(listOf(note))
            assertEquals(NotesUiState.Success(listOf(note)), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun uiState_whenRepositoryFails_emitsError() = runTest {
        repo.shouldFail = true

        viewModel().uiState.test {
            assertEquals(NotesUiState.Loading, awaitItem())
            assertTrue(awaitItem() is NotesUiState.Error)
            cancelAndIgnoreRemainingEvents()
        }
    }
}