package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.model.SfxKind
import com.example.model.SoundPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.sin

/**
 * Procedural Web Audio-equivalent synthesis engine using Android AudioTrack PCM streaming.
 * Produces the 3-voice harmonic ambient pad (root, fifth, octave+ninth shimmer with LFO-modulated
 * low-pass filtering) and rate-limited interface SFX tones.
 */
class SoloSoundEngine {

    private companion object {
        const val SAMPLE_RATE = 44100
        const val TWO_PI = 2.0 * PI
        const val BUFFER_FRAMES = 1024
        const val SFX_COOLDOWN_MS = 95L
    }

    private enum class Waveform { SINE, TRIANGLE }

    private data class ActiveTone(
        val freqStart: Double,
        val freqEnd: Double,
        val durationSec: Double,
        val delaySec: Double,
        val waveform: Waveform,
        val peak: Double,
        var elapsedSec: Double = 0.0,
        var phase: Double = 0.0
    )

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var playbackJob: Job? = null

    @Volatile
    private var prefs = SoundPreferences()

    @Volatile
    private var targetRootHz: Double = 73.42

    @Volatile
    private var isAppForeground = true

    private val activeTones = CopyOnWriteArrayList<ActiveTone>()
    private val lastSfxTimes = ConcurrentHashMap<SfxKind, Long>()

    // Synth oscillator state (audio thread only)
    private var currentRootHz = 73.42
    private var phase0 = 0.0
    private var phase1 = 0.0
    private var phase2 = 0.0
    private var lfoPhase = 0.0
    private var lowPassState = 0.0
    private var smoothAmbientGain = 0.0
    private var smoothSfxGain = 0.0

    fun syncPreferences(next: SoundPreferences, rootHz: Float? = null) {
        prefs = next
        if (rootHz != null && rootHz > 20f) {
            targetRootHz = rootHz.toDouble()
        }
        updateEngineLifecycle()
    }

    fun updateAmbientRoot(rootHz: Float) {
        if (rootHz > 20f) {
            targetRootHz = rootHz.toDouble()
        }
    }

    fun setForeground(foreground: Boolean) {
        isAppForeground = foreground
        updateEngineLifecycle()
    }

    fun playSfx(kind: SfxKind) {
        val current = prefs
        if (!current.masterEnabled || !current.sfxEnabled || !isAppForeground) return

        val nowMs = System.currentTimeMillis()
        val prevMs = lastSfxTimes[kind] ?: 0L
        if (nowMs - prevMs < SFX_COOLDOWN_MS) return
        lastSfxTimes[kind] = nowMs

        when (kind) {
            SfxKind.CLICK -> enqueueTone(520.0, 340.0, 0.075, Waveform.SINE, 0.0, 0.22)
            SfxKind.NAV -> enqueueTone(440.0, 587.33, 0.11, Waveform.TRIANGLE, 0.0, 0.18)
            SfxKind.THEME -> {
                enqueueTone(293.66, 440.0, 0.22, Waveform.SINE, 0.0, 0.20)
                enqueueTone(587.33, 659.25, 0.26, Waveform.SINE, 0.06, 0.14)
            }
            SfxKind.MENU_OPEN -> enqueueTone(392.0, 523.25, 0.14, Waveform.SINE, 0.0, 0.18)
            SfxKind.MENU_CLOSE -> enqueueTone(523.25, 392.0, 0.12, Waveform.SINE, 0.0, 0.16)
            SfxKind.SUCCESS -> {
                enqueueTone(440.0, 440.0, 0.16, Waveform.SINE, 0.0, 0.20)
                enqueueTone(554.37, 554.37, 0.18, Waveform.SINE, 0.08, 0.20)
                enqueueTone(659.25, 659.25, 0.28, Waveform.SINE, 0.16, 0.22)
            }
            SfxKind.ERROR -> enqueueTone(240.0, 180.0, 0.16, Waveform.TRIANGLE, 0.0, 0.22)
        }
        updateEngineLifecycle()
    }

    private fun enqueueTone(
        freqStart: Double,
        freqEnd: Double,
        durationSec: Double,
        waveform: Waveform,
        delaySec: Double,
        peak: Double
    ) {
        activeTones.add(
            ActiveTone(
                freqStart = freqStart,
                freqEnd = max(40.0, freqEnd),
                durationSec = durationSec,
                delaySec = delaySec,
                waveform = waveform,
                peak = peak
            )
        )
    }

    @Synchronized
    private fun updateEngineLifecycle() {
        val shouldRun = isAppForeground && prefs.masterEnabled &&
            (prefs.ambientEnabled || prefs.sfxEnabled)
        if (shouldRun && playbackJob == null) {
            startStream()
        } else if (!shouldRun && playbackJob != null) {
            stopStream()
        }
    }

    private fun startStream() {
        playbackJob = scope.launch {
            val minBufBytes = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            val bufferBytes = max(minBufBytes, BUFFER_FRAMES * 2)
            val track = runCatching {
                AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .build()
                    )
                    .setBufferSizeInBytes(bufferBytes)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
            }.getOrNull() ?: return@launch

            val pcm = ShortArray(BUFFER_FRAMES)
            val dt = 1.0 / SAMPLE_RATE

            try {
                track.play()
                while (isActive) {
                    val snapshot = prefs
                    val targetAmbient = if (snapshot.masterEnabled && snapshot.ambientEnabled) {
                        snapshot.ambientVolume * 0.22
                    } else {
                        0.0
                    }
                    val targetSfx = if (snapshot.masterEnabled && snapshot.sfxEnabled) {
                        snapshot.sfxVolume * 0.42
                    } else {
                        0.0
                    }

                    val desiredRoot = targetRootHz

                    for (i in 0 until BUFFER_FRAMES) {
                        // Smooth parameter interpolation
                        smoothAmbientGain += (targetAmbient - smoothAmbientGain) * 0.0008
                        smoothSfxGain += (targetSfx - smoothSfxGain) * 0.004
                        currentRootHz += (desiredRoot - currentRootHz) * 0.00015

                        // Ambient 3-voice harmonic pad
                        var ambientSample = 0.0
                        if (smoothAmbientGain > 0.0001) {
                            val f0 = currentRootHz * 0.9977 // slight detune (-4 cents)
                            val f1 = currentRootHz * 1.5
                            val f2 = currentRootHz * 2.25 * 1.0023 // slight detune (+4 cents)

                            phase0 = (phase0 + TWO_PI * f0 * dt) % TWO_PI
                            phase1 = (phase1 + TWO_PI * f1 * dt) % TWO_PI
                            phase2 = (phase2 + TWO_PI * f2 * dt) % TWO_PI
                            lfoPhase = (lfoPhase + TWO_PI * 0.08 * dt) % TWO_PI

                            val v0 = sin(phase0) * 0.50
                            val v1 = triangle(phase1) * 0.26
                            val v2 = sin(phase2) * 0.12
                            val rawPad = v0 + v1 + v2

                            // LFO-modulated one-pole low-pass filter (280Hz..560Hz)
                            val cutoffHz = 420.0 + sin(lfoPhase) * 140.0
                            val rc = 1.0 / (TWO_PI * cutoffHz)
                            val alpha = dt / (rc + dt)
                            lowPassState += alpha * (rawPad - lowPassState)
                            ambientSample = lowPassState * smoothAmbientGain
                        }

                        // Procedural SFX voices
                        var sfxSample = 0.0
                        if (activeTones.isNotEmpty()) {
                            val toRemove = mutableListOf<ActiveTone>()
                            for (tone in activeTones) {
                                tone.elapsedSec += dt
                                val tActive = tone.elapsedSec - tone.delaySec
                                if (tActive < 0.0) continue
                                if (tActive >= tone.durationSec) {
                                    toRemove.add(tone)
                                    continue
                                }
                                val progress = (tActive / tone.durationSec).coerceIn(0.0, 1.0)
                                val freq = tone.freqStart * (tone.freqEnd / tone.freqStart).pow(progress)
                                tone.phase = (tone.phase + TWO_PI * freq * dt) % TWO_PI

                                val env = if (tActive < 0.015) {
                                    tActive / 0.015
                                } else {
                                    val decayProgress = (tActive - 0.015) / max(0.001, tone.durationSec - 0.015)
                                    exp(ln(0.001) * decayProgress)
                                }

                                val osc = when (tone.waveform) {
                                    Waveform.SINE -> sin(tone.phase)
                                    Waveform.TRIANGLE -> triangle(tone.phase)
                                }
                                sfxSample += osc * env * tone.peak
                            }
                            if (toRemove.isNotEmpty()) {
                                activeTones.removeAll(toRemove)
                            }
                            sfxSample *= smoothSfxGain
                        }

                        val mixed = (ambientSample + sfxSample).coerceIn(-0.95, 0.95)
                        pcm[i] = (mixed * Short.MAX_VALUE).toInt().toShort()
                    }

                    track.write(pcm, 0, pcm.size)
                }
            } catch (_: Throwable) {
                // Ignore AudioTrack interruptions
            } finally {
                runCatching {
                    track.pause()
                    track.flush()
                    track.release()
                }
            }
        }
    }

    @Synchronized
    private fun stopStream() {
        playbackJob?.cancel()
        playbackJob = null
        activeTones.clear()
        smoothAmbientGain = 0.0
    }

    fun release() {
        stopStream()
        scope.cancel()
    }

    private fun triangle(phase: Double): Double {
        val norm = phase / TWO_PI
        return 1.0 - 4.0 * abs(norm - 0.5)
    }
}
