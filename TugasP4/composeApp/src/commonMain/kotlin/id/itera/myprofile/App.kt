package id.itera.myprofile

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel

private val LightColors = lightColorScheme(
    primary = Color(0xFF53634A),
    onPrimary = Color.White,
    secondary = Color(0xFF7D8B6F),
    background = Color(0xFFF5F6F1),
    surface = Color.White,
    onSurface = Color(0xFF20251E),
    onSurfaceVariant = Color(0xFF697064),
    surfaceVariant = Color(0xFFE9EDE3),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB8CCA9),
    onPrimary = Color(0xFF26311F),
    secondary = Color(0xFFCFDCC3),
    background = Color(0xFF141712),
    surface = Color(0xFF20241E),
    onSurface = Color(0xFFE5E9E0),
    onSurfaceVariant = Color(0xFFB9C1B2),
    surfaceVariant = Color(0xFF343B30),
)

@Composable
fun App() {
    val profileViewModel: ProfileViewModel = viewModel { ProfileViewModel() }
    val uiState = profileViewModel.uiState

    MaterialTheme(colorScheme = if (uiState.isDarkMode) DarkColors else LightColors) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            ProfileScreen(
                uiState = uiState,
                onToggleDarkMode = profileViewModel::toggleDarkMode,
                onBeginEditing = profileViewModel::beginEditing,
                onDraftChange = profileViewModel::updateDraft,
                onSaveProfile = profileViewModel::saveProfile,
                onCancelEditing = profileViewModel::cancelEditing,
                onToggleEmail = profileViewModel::toggleEmailVisibility,
            )
        }
    }
}
