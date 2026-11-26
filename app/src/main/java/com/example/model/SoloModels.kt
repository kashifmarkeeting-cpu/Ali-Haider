package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

enum class ThemeId(val storageKey: String) {
    ROYAL_PURPLE("royal-purple"),
    CYBER_BLUE("cyber-blue"),
    CINEMATIC_RED("cinematic-red"),
    MATRIX_GREEN("matrix-green");

    companion object {
        fun fromKey(key: String?): ThemeId =
            entries.firstOrNull { it.storageKey == key } ?: ROYAL_PURPLE
    }
}

enum class ThemeMotif {
    CROWN_SMOKE,
    CYBER_GRID,
    CRIMSON_BEAMS,
    MATRIX_RAIN
}

data class SoloThemeConfig(
    val id: ThemeId,
    val name: String,
    val subtitle: String,
    val motif: ThemeMotif,
    val bg: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val accent: Color,
    val accentBright: Color,
    val accentMuted: Color,
    val border: Color,
    val borderSubtle: Color,
    val glow: Color,
    val text: Color,
    val textMuted: Color,
    val particleColors: List<Color>,
    val smokeColor: Color,
    val harmonicRootHz: Float,
    val swatchStart: Color,
    val swatchEnd: Color
)

data class SoundPreferences(
    val masterEnabled: Boolean = false,
    val ambientEnabled: Boolean = true,
    val sfxEnabled: Boolean = true,
    val ambientVolume: Float = 0.40f,
    val sfxVolume: Float = 0.45f
)

enum class SfxKind {
    CLICK,
    NAV,
    THEME,
    MENU_OPEN,
    MENU_CLOSE,
    SUCCESS,
    ERROR
}

enum class ProjectCategory(val label: String) {
    ALL("All"),
    INTERACTIVE("Interactive"),
    DESIGN_SYSTEMS("Design Systems"),
    SPATIAL_WEBGL("Spatial & WebGL")
}

data class ProjectItem(
    val id: String,
    val title: String,
    val category: ProjectCategory,
    val year: String,
    val summary: String,
    val description: String,
    @DrawableRes val imageRes: Int,
    val isWide: Boolean,
    val technologies: List<String>,
    val architectureNotes: List<String>,
    val deliverables: List<String>,
    val conceptStatus: String
)

enum class SkillTier(val label: String, val fraction: Float) {
    CORE_CRAFT("Core Craft", 0.88f),
    SPECIALIZED("Specialized", 0.74f),
    EXPLORATORY("Exploratory", 0.58f)
}

data class SkillCapability(
    val name: String,
    val tier: SkillTier,
    val detail: String,
    val tools: List<String>
)

data class SkillGroup(
    val id: String,
    val label: String,
    val headline: String,
    val description: String,
    val capabilities: List<SkillCapability>
)

data class ServiceItem(
    val index: String,
    val title: String,
    val description: String,
    val deliverables: List<String>
)

data class ProcessStep(
    val step: String,
    val title: String,
    val description: String,
    val outcome: String
)

data class JourneyMilestone(
    val phase: String,
    val title: String,
    val focus: String,
    val description: String
)

data class AboutPillar(
    val title: String,
    val detail: String
)

data class SocialLink(
    val label: String,
    val url: String,
    val handle: String
)

enum class PortfolioSection(val id: String, val label: String) {
    HOME("home", "Home"),
    ABOUT("about", "About"),
    PROJECTS("projects", "Projects"),
    SKILLS("skills", "Skills"),
    CONTACT("contact", "Contact")
}
