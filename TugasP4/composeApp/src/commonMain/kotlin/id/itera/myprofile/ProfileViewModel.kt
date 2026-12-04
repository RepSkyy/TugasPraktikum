package id.itera.myprofile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class ProfileUiState(
    val profile: ProfileData = sampleProfile,
    val draftProfile: ProfileData = profile,
    val isEditing: Boolean = false,
    val isDarkMode: Boolean = false,
    val isEmailVisible: Boolean = false,
)

class ProfileViewModel : ViewModel() {
    var uiState by mutableStateOf(ProfileUiState())
        private set

    fun beginEditing() {
        uiState = uiState.copy(
            draftProfile = uiState.profile,
            isEditing = true,
            isEmailVisible = false,
        )
    }

    fun updateDraft(profile: ProfileData) {
        if (!uiState.isEditing) return

        uiState = uiState.copy(
            draftProfile = profile.copy(initials = initialsFrom(profile.name)),
        )
    }

    fun saveProfile() {
        if (!uiState.isEditing) return

        uiState = uiState.copy(
            profile = uiState.draftProfile,
            isEditing = false,
            isEmailVisible = false,
        )
    }

    fun cancelEditing() {
        uiState = uiState.copy(
            draftProfile = uiState.profile,
            isEditing = false,
        )
    }

    fun toggleDarkMode() {
        uiState = uiState.copy(isDarkMode = !uiState.isDarkMode)
    }

    fun toggleEmailVisibility() {
        uiState = uiState.copy(isEmailVisible = !uiState.isEmailVisible)
    }

    private fun initialsFrom(name: String): String = name
        .trim()
        .split(Regex("\\s+"))
        .filter(String::isNotBlank)
        .take(2)
        .mapNotNull { it.firstOrNull()?.uppercase() }
        .joinToString("")
        .ifBlank { "NK" }
}
