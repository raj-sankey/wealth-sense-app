package com.example.wealthsense.presentation.screens.settings

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

enum class AudioDiversionMode {
    SPEAKER,
    EARPIECE
}

data class SoundSettingsState(
    val isSystemSoundEnabled: Boolean = true,
    val soundLevel: Float = 50f,
    val isWiredEarphoneControlsEnabled: Boolean = false,
    val diversionMode: AudioDiversionMode = AudioDiversionMode.SPEAKER
)

@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {

    private val _soundState = MutableStateFlow(SoundSettingsState())
    val soundState: StateFlow<SoundSettingsState> = _soundState.asStateFlow()

    fun toggleSystemSound(enabled: Boolean) {
        _soundState.update { it.copy(isSystemSoundEnabled = enabled) }
    }

    fun updateSoundLevel(level: Float) {
        _soundState.update { it.copy(soundLevel = level) }
    }

    fun toggleWiredEarphoneControls(enabled: Boolean) {
        _soundState.update { it.copy(isWiredEarphoneControlsEnabled = enabled) }
    }

    fun updateDiversionMode(mode: AudioDiversionMode) {
        _soundState.update { it.copy(diversionMode = mode) }
    }
}
