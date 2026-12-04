package id.itera.myprofile

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ProfileViewModelTest {
    @Test
    fun savingAnEditUpdatesProfileAndInitials() {
        val viewModel = ProfileViewModel()
        viewModel.beginEditing()
        viewModel.updateDraft(viewModel.uiState.draftProfile.copy(name = "Ayu Putri"))

        viewModel.saveProfile()

        assertEquals("Ayu Putri", viewModel.uiState.profile.name)
        assertEquals("AP", viewModel.uiState.profile.initials)
        assertFalse(viewModel.uiState.isEditing)
    }

    @Test
    fun cancellingAnEditDiscardsTheDraft() {
        val viewModel = ProfileViewModel()
        viewModel.beginEditing()
        viewModel.updateDraft(viewModel.uiState.draftProfile.copy(name = "Nama Sementara"))

        viewModel.cancelEditing()

        assertEquals(sampleProfile, viewModel.uiState.profile)
        assertEquals(sampleProfile, viewModel.uiState.draftProfile)
        assertFalse(viewModel.uiState.isEditing)
    }

    @Test
    fun darkModePreferenceLivesInUiState() {
        val viewModel = ProfileViewModel()

        viewModel.toggleDarkMode()
        assertTrue(viewModel.uiState.isDarkMode)

        viewModel.toggleDarkMode()
        assertFalse(viewModel.uiState.isDarkMode)
    }
}
