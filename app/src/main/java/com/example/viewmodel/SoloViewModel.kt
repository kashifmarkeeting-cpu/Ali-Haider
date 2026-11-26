package com.example.viewmodel

import android.app.Application
import android.provider.Settings
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoloSoundEngine
import com.example.data.PortfolioContent
import com.example.data.PreferencesRepository
import com.example.data.SoloThemes
import com.example.model.PortfolioSection
import com.example.model.ProjectCategory
import com.example.model.ProjectItem
import com.example.model.SfxKind
import com.example.model.SoloThemeConfig
import com.example.model.SoundPreferences
import com.example.model.ThemeId
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class ContactSubmissionStatus {
    IDLE,
    SUBMITTING,
    SUCCESS,
    ERROR
}

data class ContactFormState(
    val name: String = "",
    val email: String = "",
    val subject: String = "",
    val message: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val subjectError: String? = null,
    val messageError: String? = null,
    val status: ContactSubmissionStatus = ContactSubmissionStatus.IDLE,
    val statusMessage: String = "",
    val copiedSummary: Boolean = false
)

data class SoloUiState(
    val splashDone: Boolean = false,
    val themeId: ThemeId = ThemeId.ROYAL_PURPLE,
    val autoRotate: Boolean = false,
    val rotationIntervalSec: Int = 40,
    val secondsRemaining: Int = 40,
    val soundPrefs: SoundPreferences = SoundPreferences(),
    val isReducedMotion: Boolean = false,
    val activeSection: PortfolioSection = PortfolioSection.HOME,
    val selectedPillarIndex: Int = 0,
    val projectFilter: ProjectCategory = ProjectCategory.ALL,
    val selectedProject: ProjectItem? = null,
    val selectedSkillGroupId: String = PortfolioContent.SKILL_GROUPS.first().id,
    val activeProcessStepIndex: Int = 0,
    val isStudioDrawerOpen: Boolean = false,
    val isMobileNavOpen: Boolean = false,
    val isNotFoundView: Boolean = false,
    val localTime: String = "",
    val contactForm: ContactFormState = ContactFormState()
) {
    val theme: SoloThemeConfig
        get() = SoloThemes.get(themeId)
}

class SoloViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = PreferencesRepository(application.applicationContext)
    private val soundEngine = SoloSoundEngine()

    private val timeFormatter = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    private val mountTimestampMs = System.currentTimeMillis()

    private val _uiState = MutableStateFlow(
        SoloUiState(
            localTime = timeFormatter.format(Date()),
            isReducedMotion = checkSystemReducedMotion(application)
        )
    )
    val uiState: StateFlow<SoloUiState> = _uiState.asStateFlow()

    private var rotationJob: Job? = null

    init {
        loadInitialPreferences()
        startClockTicker()
    }

    private fun checkSystemReducedMotion(app: Application): Boolean {
        return runCatching {
            val scale = Settings.Global.getFloat(
                app.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1.0f
            )
            scale == 0f
        }.getOrDefault(false)
    }

    private fun loadInitialPreferences() {
        viewModelScope.launch {
            val saved = prefsRepo.settingsFlow.first()
            _uiState.update { state ->
                state.copy(
                    themeId = saved.themeId,
                    autoRotate = saved.autoRotate,
                    rotationIntervalSec = saved.rotationIntervalSec,
                    secondsRemaining = saved.rotationIntervalSec,
                    soundPrefs = saved.soundPrefs
                )
            }
            soundEngine.syncPreferences(
                saved.soundPrefs,
                SoloThemes.get(saved.themeId).harmonicRootHz
            )
            restartAutoRotateTickerIfNeeded()
        }
    }

    private fun startClockTicker() {
        viewModelScope.launch {
            while (isActive) {
                _uiState.update { it.copy(localTime = timeFormatter.format(Date())) }
                delay(1000L)
            }
        }
    }

    private fun restartAutoRotateTickerIfNeeded() {
        rotationJob?.cancel()
        val state = _uiState.value
        if (!state.autoRotate) {
            _uiState.update { it.copy(secondsRemaining = it.rotationIntervalSec) }
            return
        }
        rotationJob = viewModelScope.launch {
            while (isActive) {
                delay(1000L)
                val current = _uiState.value
                if (!current.autoRotate) break
                if (current.secondsRemaining <= 1) {
                    val idx = SoloThemes.THEME_ORDER.indexOf(current.themeId)
                    val nextId = SoloThemes.THEME_ORDER[(idx + 1) % SoloThemes.THEME_ORDER.size]
                    _uiState.update {
                        it.copy(
                            themeId = nextId,
                            secondsRemaining = it.rotationIntervalSec
                        )
                    }
                    soundEngine.updateAmbientRoot(SoloThemes.get(nextId).harmonicRootHz)
                    prefsRepo.saveThemeId(nextId)
                } else {
                    _uiState.update { it.copy(secondsRemaining = it.secondsRemaining - 1) }
                }
            }
        }
    }

    fun completeSplash() {
        _uiState.update { it.copy(splashDone = true) }
    }

    fun setTheme(id: ThemeId, userInitiated: Boolean = true) {
        val current = _uiState.value
        _uiState.update {
            it.copy(
                themeId = id,
                secondsRemaining = it.rotationIntervalSec
            )
        }
        soundEngine.updateAmbientRoot(SoloThemes.get(id).harmonicRootHz)
        if (userInitiated) {
            soundEngine.playSfx(SfxKind.THEME)
        }
        viewModelScope.launch { prefsRepo.saveThemeId(id) }
        if (current.autoRotate) {
            restartAutoRotateTickerIfNeeded()
        }
    }

    fun toggleAutoRotate() {
        val next = !_uiState.value.autoRotate
        _uiState.update {
            it.copy(
                autoRotate = next,
                secondsRemaining = it.rotationIntervalSec
            )
        }
        soundEngine.playSfx(SfxKind.CLICK)
        viewModelScope.launch { prefsRepo.saveAutoRotate(next) }
        restartAutoRotateTickerIfNeeded()
    }

    fun setRotationIntervalSec(seconds: Int) {
        val clamped = seconds.coerceIn(30, 60)
        _uiState.update {
            it.copy(
                rotationIntervalSec = clamped,
                secondsRemaining = clamped
            )
        }
        viewModelScope.launch { prefsRepo.saveRotationInterval(clamped) }
        restartAutoRotateTickerIfNeeded()
    }

    fun toggleMasterSound() {
        val prev = _uiState.value.soundPrefs
        val enabling = !prev.masterEnabled
        val next = prev.copy(masterEnabled = enabling)
        _uiState.update { it.copy(soundPrefs = next) }
        soundEngine.syncPreferences(next, _uiState.value.theme.harmonicRootHz)
        if (enabling) {
            viewModelScope.launch {
                delay(40L)
                soundEngine.playSfx(SfxKind.MENU_OPEN)
            }
        }
        viewModelScope.launch { prefsRepo.saveSoundPreferences(next) }
    }

    fun toggleAmbient() {
        val prev = _uiState.value.soundPrefs
        val next = prev.copy(ambientEnabled = !prev.ambientEnabled)
        _uiState.update { it.copy(soundPrefs = next) }
        soundEngine.syncPreferences(next, _uiState.value.theme.harmonicRootHz)
        soundEngine.playSfx(SfxKind.CLICK)
        viewModelScope.launch { prefsRepo.saveSoundPreferences(next) }
    }

    fun toggleSfx() {
        val prev = _uiState.value.soundPrefs
        val next = prev.copy(sfxEnabled = !prev.sfxEnabled)
        _uiState.update { it.copy(soundPrefs = next) }
        soundEngine.syncPreferences(next, _uiState.value.theme.harmonicRootHz)
        if (next.sfxEnabled) {
            soundEngine.playSfx(SfxKind.CLICK)
        }
        viewModelScope.launch { prefsRepo.saveSoundPreferences(next) }
    }

    fun setAmbientVolume(volume: Float) {
        val clamped = volume.coerceIn(0f, 1f)
        val next = _uiState.value.soundPrefs.copy(ambientVolume = clamped)
        _uiState.update { it.copy(soundPrefs = next) }
        soundEngine.syncPreferences(next, _uiState.value.theme.harmonicRootHz)
        viewModelScope.launch { prefsRepo.saveSoundPreferences(next) }
    }

    fun setSfxVolume(volume: Float) {
        val clamped = volume.coerceIn(0f, 1f)
        val next = _uiState.value.soundPrefs.copy(sfxVolume = clamped)
        _uiState.update { it.copy(soundPrefs = next) }
        soundEngine.syncPreferences(next, _uiState.value.theme.harmonicRootHz)
        viewModelScope.launch { prefsRepo.saveSoundPreferences(next) }
    }

    fun playSfx(kind: SfxKind) {
        soundEngine.playSfx(kind)
    }

    fun setActiveSection(section: PortfolioSection) {
        if (_uiState.value.activeSection != section) {
            _uiState.update { it.copy(activeSection = section) }
        }
    }

    fun selectPillar(index: Int) {
        soundEngine.playSfx(SfxKind.CLICK)
        _uiState.update { it.copy(selectedPillarIndex = index) }
    }

    fun setProjectFilter(category: ProjectCategory) {
        soundEngine.playSfx(SfxKind.CLICK)
        _uiState.update { it.copy(projectFilter = category) }
    }

    fun openProject(project: ProjectItem) {
        soundEngine.playSfx(SfxKind.MENU_OPEN)
        _uiState.update { it.copy(selectedProject = project) }
    }

    fun closeProject() {
        soundEngine.playSfx(SfxKind.MENU_CLOSE)
        _uiState.update { it.copy(selectedProject = null) }
    }

    fun selectSkillGroup(groupId: String) {
        soundEngine.playSfx(SfxKind.CLICK)
        _uiState.update { it.copy(selectedSkillGroupId = groupId) }
    }

    fun selectProcessStep(index: Int) {
        soundEngine.playSfx(SfxKind.CLICK)
        _uiState.update { it.copy(activeProcessStepIndex = index) }
    }

    fun setStudioDrawerOpen(open: Boolean) {
        soundEngine.playSfx(if (open) SfxKind.MENU_OPEN else SfxKind.MENU_CLOSE)
        _uiState.update { it.copy(isStudioDrawerOpen = open) }
    }

    fun setMobileNavOpen(open: Boolean) {
        soundEngine.playSfx(if (open) SfxKind.MENU_OPEN else SfxKind.MENU_CLOSE)
        _uiState.update { it.copy(isMobileNavOpen = open) }
    }

    fun showNotFoundView(show: Boolean) {
        soundEngine.playSfx(if (show) SfxKind.CLICK else SfxKind.NAV)
        _uiState.update { it.copy(isNotFoundView = show, isMobileNavOpen = false) }
    }

    // Contact form handlers
    fun updateContactName(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    name = value,
                    nameError = null
                )
            )
        }
    }

    fun updateContactEmail(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    email = value,
                    emailError = null
                )
            )
        }
    }

    fun updateContactSubject(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    subject = value,
                    subjectError = null
                )
            )
        }
    }

    fun updateContactMessage(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    message = value,
                    messageError = null
                )
            )
        }
    }

    fun submitContactForm() {
        val form = _uiState.value.contactForm
        if (System.currentTimeMillis() - mountTimestampMs < 1500L) {
            soundEngine.playSfx(SfxKind.ERROR)
            _uiState.update {
                it.copy(
                    contactForm = it.contactForm.copy(
                        status = ContactSubmissionStatus.ERROR,
                        statusMessage = "Please take a moment before submitting the form."
                    )
                )
            }
            return
        }

        val nameErr = if (form.name.trim().length < 2) {
            "Please enter your name (at least 2 characters)."
        } else null

        val emailRegex = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
        val emailErr = if (!emailRegex.matches(form.email.trim())) {
            "Please provide a valid email address."
        } else null

        val subjectErr = if (form.subject.trim().length < 3) {
            "Please add a short subject for your inquiry."
        } else null

        val messageErr = if (form.message.trim().length < 15) {
            "Please share a bit more detail (at least 15 characters)."
        } else null

        if (nameErr != null || emailErr != null || subjectErr != null || messageErr != null) {
            soundEngine.playSfx(SfxKind.ERROR)
            _uiState.update {
                it.copy(
                    contactForm = it.contactForm.copy(
                        nameError = nameErr,
                        emailError = emailErr,
                        subjectError = subjectErr,
                        messageError = messageErr,
                        status = ContactSubmissionStatus.ERROR,
                        statusMessage = "Please review the highlighted fields below."
                    )
                )
            }
            return
        }

        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    status = ContactSubmissionStatus.SUBMITTING
                )
            )
        }

        viewModelScope.launch {
            delay(450L)
            soundEngine.playSfx(SfxKind.SUCCESS)
            val trimmedName = _uiState.value.contactForm.name.trim()
            _uiState.update {
                it.copy(
                    contactForm = it.contactForm.copy(
                        status = ContactSubmissionStatus.SUCCESS,
                        statusMessage = "Thank you, $trimmedName. Your message has been validated and prepared."
                    )
                )
            }
        }
    }

    fun markSummaryCopied() {
        soundEngine.playSfx(SfxKind.CLICK)
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(copiedSummary = true))
        }
        viewModelScope.launch {
            delay(2400L)
            _uiState.update {
                it.copy(contactForm = it.contactForm.copy(copiedSummary = false))
            }
        }
    }

    fun setAppForeground(foreground: Boolean) {
        soundEngine.setForeground(foreground)
    }

    override fun onCleared() {
        super.onCleared()
        soundEngine.release()
    }
}
