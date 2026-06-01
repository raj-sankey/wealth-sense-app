package com.example.wealthsense.presentation.screens.settings

import android.media.MediaPlayer
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SoundSettingsScreen(
    navController: NavHostController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val soundState by viewModel.soundState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    
    val mediaPlayer = remember { 
        try {
            val resId = context.resources.getIdentifier("sample_sound", "raw", context.packageName)
            if (resId != 0) {
                MediaPlayer.create(context, resId)
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer?.release()
        }
    }

    LaunchedEffect(soundState.soundLevel, soundState.isSystemSoundEnabled) {
        if (soundState.isSystemSoundEnabled) {
            val volume = soundState.soundLevel / 100f
            mediaPlayer?.setVolume(volume, volume)
        } else {
            mediaPlayer?.setVolume(0f, 0f)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sound Settings") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // System Sound
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "System Sound", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = if (soundState.isSystemSoundEnabled) "Enabled" else "Disabled",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Switch(
                    checked = soundState.isSystemSoundEnabled,
                    onCheckedChange = { viewModel.toggleSystemSound(it) }
                )
            }

            HorizontalDivider()

            // App Sound Level
            Column {
                Text(text = "App Sound Level", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Slider(
                    value = soundState.soundLevel,
                    onValueChange = { viewModel.updateSoundLevel(it) },
                    valueRange = 0f..100f
                )
                Text(
                    text = "Current Level: ${(soundState.soundLevel).toInt()}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            HorizontalDivider()

            // Wired Earphone Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Wired Earphone Controls", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = if (soundState.isWiredEarphoneControlsEnabled) "Active" else "Inactive",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Switch(
                    checked = soundState.isWiredEarphoneControlsEnabled,
                    onCheckedChange = { viewModel.toggleWiredEarphoneControls(it) }
                )
            }

            HorizontalDivider()

            // Audio Diversion Section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "When Bluetooth or headphones disconnect",
                    style = MaterialTheme.typography.titleMedium
                )
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = soundState.diversionMode == AudioDiversionMode.SPEAKER,
                        onClick = { viewModel.updateDiversionMode(AudioDiversionMode.SPEAKER) }
                    )
                    Text(
                        text = "Diverted to device speaker",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = soundState.diversionMode == AudioDiversionMode.EARPIECE,
                        onClick = { viewModel.updateDiversionMode(AudioDiversionMode.EARPIECE) }
                    )
                    Text(
                        text = "Diverted to device earpiece",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = { 
                    if (mediaPlayer != null) {
                        if (mediaPlayer.isPlaying) {
                            mediaPlayer.pause()
                        } else {
                            mediaPlayer.start()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                val buttonText = if (mediaPlayer?.isPlaying == true) "Stop Verification Sound" else "Play Verification Sound"
                Text(buttonText)
            }
            
            if (mediaPlayer == null) {
                Text(
                    text = "Note: Please add 'sample_sound.mp3' to app/src/main/res/raw/ to verify sound.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}
