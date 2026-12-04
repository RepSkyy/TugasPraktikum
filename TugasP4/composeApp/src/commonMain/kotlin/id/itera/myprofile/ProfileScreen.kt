package id.itera.myprofile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onToggleDarkMode: () -> Unit,
    onBeginEditing: () -> Unit,
    onDraftChange: (ProfileData) -> Unit,
    onSaveProfile: () -> Unit,
    onCancelEditing: () -> Unit,
    onToggleEmail: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 720.dp)
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(onClick = onToggleDarkMode) {
                    Text(if (uiState.isDarkMode) "☀ Mode terang" else "☾ Mode gelap")
                }
                Spacer(Modifier.weight(1f))
                if (!uiState.isEditing) {
                    Button(onClick = onBeginEditing) {
                        Text("Edit Profil")
                    }
                }
            }

            if (uiState.isEditing) {
                ProfileEditor(
                    profile = uiState.draftProfile,
                    onProfileChange = onDraftChange,
                    onSave = onSaveProfile,
                    onCancel = onCancelEditing,
                )
            } else {
                ProfileContent(
                    profile = uiState.profile,
                    isEmailVisible = uiState.isEmailVisible,
                    onToggleEmail = onToggleEmail,
                )
            }
        }
    }
}

@Composable
private fun ProfileContent(
    profile: ProfileData,
    isEmailVisible: Boolean,
    onToggleEmail: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        ProfileHeader(profile)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            InfoCard("PENDIDIKAN", "Teknik Informatika", Modifier.weight(1f))
            InfoCard("DOMISILI", profile.location, Modifier.weight(1f))
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SectionTitle("Tentang Saya", "Sedikit cerita tentang saya")
            Text(
                text = profile.about,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionTitle("Keahlian", "Hal yang sedang saya pelajari")
            profile.skills.chunked(3).forEach { rowSkills ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    rowSkills.forEach { skill ->
                        SkillChip(skill, Modifier.weight(1f))
                    }
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionTitle("Proyek Pilihan", "Beberapa hal yang pernah saya kerjakan")
            profile.projects.forEach { project ->
                ProjectCard(project)
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = onToggleEmail) {
                Text(if (isEmailVisible) "Sembunyikan email" else "Hubungi Saya")
            }
            if (isEmailVisible) {
                Text(
                    text = profile.email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                )
            }
            Text(
                text = "Dibuat dengan Kotlin & Compose Multiplatform",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}
