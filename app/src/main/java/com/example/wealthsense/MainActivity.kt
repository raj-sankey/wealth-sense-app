package com.example.wealthsense

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioManager
import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.wealthsense.presentation.common.theme.WealthSenseTheme
import com.example.wealthsense.presentation.navigation.RootNavGraph
import com.example.wealthsense.presentation.screens.settings.AudioDiversionMode
import com.example.wealthsense.presentation.screens.settings.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val settingsViewModel: SettingsViewModel by viewModels()
    private lateinit var audioManager: AudioManager

    private val noisyReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (AudioManager.ACTION_AUDIO_BECOMING_NOISY == intent?.action) {
                applyAudioRouting()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
        
        val filter = IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY)
        registerReceiver(noisyReceiver, filter)

        setContent {
            WealthSenseTheme {
                RootNavGraph(settingsViewModel = settingsViewModel)
            }
        }
    }

    private fun applyAudioRouting() {
        val mode = settingsViewModel.soundState.value.diversionMode
        when (mode) {
            AudioDiversionMode.SPEAKER -> {
                audioManager.isSpeakerphoneOn = true
            }
            AudioDiversionMode.EARPIECE -> {
                audioManager.isSpeakerphoneOn = false
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(noisyReceiver)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        val soundState = settingsViewModel.soundState.value
        if (soundState.isWiredEarphoneControlsEnabled) {
            when (keyCode) {
                KeyEvent.KEYCODE_VOLUME_UP -> {
                    val newLevel = (soundState.soundLevel + 5f).coerceAtMost(100f)
                    settingsViewModel.updateSoundLevel(newLevel)
                    return true
                }
                KeyEvent.KEYCODE_VOLUME_DOWN -> {
                    val newLevel = (soundState.soundLevel - 5f).coerceAtLeast(0f)
                    settingsViewModel.updateSoundLevel(newLevel)
                    return true
                }
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onKeyUp(keyCode: Int, event: KeyEvent?): Boolean {
        if (settingsViewModel.soundState.value.isWiredEarphoneControlsEnabled) {
            if (keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN) {
                return true
            }
        }
        return super.onKeyUp(keyCode, event)
    }
}
