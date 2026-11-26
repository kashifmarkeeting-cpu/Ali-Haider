package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.PortfolioSection
import com.example.model.SfxKind
import com.example.ui.components.AmbientCanvas
import com.example.ui.components.SoloTopBar
import com.example.ui.components.SplashScreen
import com.example.ui.components.StudioDrawerSheet
import com.example.ui.sections.AboutSection
import com.example.ui.sections.ContactSection
import com.example.ui.sections.HeroSection
import com.example.ui.sections.NotFoundView
import com.example.ui.sections.ProcessAndJourneySection
import com.example.ui.sections.ProjectsSection
import com.example.ui.sections.SkillsSection
import com.example.ui.sections.SoloFooter
import com.example.ui.theme.SoloAppTheme
import com.example.viewmodel.SoloViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: SoloViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb())
        )

        setContent {
            val state by viewModel.uiState.collectAsStateWithLifecycle()

            SoloAppTheme(themeConfig = state.theme) {
                SoloRootScreen(
                    viewModel = viewModel
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        viewModel.setAppForeground(true)
    }

    override fun onStop() {
        super.onStop()
        viewModel.setAppForeground(false)
    }
}

@Composable
private fun SoloRootScreen(viewModel: SoloViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    var pointerNormalized by remember { mutableStateOf(Offset(0.5f, 0.35f)) }
    var rootSize by remember { mutableStateOf(IntSize(1, 1)) }

    // Scroll-spy for top navigation highlight
    val firstVisibleItem by remember { derivedStateOf { listState.firstVisibleItemIndex } }
    LaunchedEffect(firstVisibleItem, state.isNotFoundView) {
        if (!state.isNotFoundView) {
            val mappedSection = when (firstVisibleItem) {
                0 -> PortfolioSection.HOME
                1 -> PortfolioSection.ABOUT
                2 -> PortfolioSection.PROJECTS
                3 -> PortfolioSection.SKILLS
                4 -> PortfolioSection.SKILLS
                else -> PortfolioSection.CONTACT
            }
            viewModel.setActiveSection(mappedSection)
        }
    }

    val isScrolled by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 36
        }
    }

    val scrollProgress by remember {
        derivedStateOf {
            val totalItems = 7
            val indexProgress = listState.firstVisibleItemIndex.toFloat() / (totalItems - 1).coerceAtLeast(1)
            val offsetBoost = (listState.firstVisibleItemScrollOffset.toFloat() / 900f).coerceIn(0f, 0.16f)
            (indexProgress + offsetBoost).coerceIn(0f, 1f)
        }
    }

    fun scrollToSection(section: PortfolioSection) {
        viewModel.playSfx(SfxKind.NAV)
        viewModel.setMobileNavOpen(false)
        if (state.isNotFoundView) {
            viewModel.showNotFoundView(false)
        }
        val targetIndex = when (section) {
            PortfolioSection.HOME -> 0
            PortfolioSection.ABOUT -> 1
            PortfolioSection.PROJECTS -> 2
            PortfolioSection.SKILLS -> 3
            PortfolioSection.CONTACT -> 5
        }
        coroutineScope.launch {
            listState.animateScrollToItem(targetIndex)
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .onSizeChanged { rootSize = it }
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        if (event.type == PointerEventType.Move || event.type == PointerEventType.Press) {
                            val pos = event.changes.firstOrNull()?.position
                            if (pos != null && rootSize.width > 0 && rootSize.height > 0) {
                                pointerNormalized = Offset(
                                    (pos.x / rootSize.width).coerceIn(0f, 1f),
                                    (pos.y / rootSize.height).coerceIn(0f, 1f)
                                )
                            }
                        }
                    }
                }
            }
    ) {
        val isWideScreen = maxWidth >= 840.dp

        AmbientCanvas(
            isReducedMotion = state.isReducedMotion,
            pointerNormalized = pointerNormalized
        )

        if (state.isNotFoundView) {
            NotFoundView(
                onReturnHome = {
                    viewModel.showNotFoundView(false)
                    coroutineScope.launch { listState.scrollToItem(0) }
                }
            )
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 0.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item(key = "hero") {
                    SectionContainer(isWideScreen = isWideScreen) {
                        HeroSection(
                            themeId = state.themeId,
                            autoRotate = state.autoRotate,
                            secondsRemaining = state.secondsRemaining,
                            localTime = state.localTime,
                            isReducedMotion = state.isReducedMotion,
                            isWideScreen = isWideScreen,
                            onSelectTheme = { viewModel.setTheme(it, userInitiated = true) },
                            onExploreClick = { scrollToSection(PortfolioSection.PROJECTS) },
                            onConnectClick = { scrollToSection(PortfolioSection.CONTACT) },
                            onScrollToAbout = { scrollToSection(PortfolioSection.ABOUT) },
                            onSocialClick = { viewModel.playSfx(SfxKind.CLICK) }
                        )
                    }
                }

                item(key = "about") {
                    SectionContainer(isWideScreen = isWideScreen) {
                        AboutSection(
                            selectedPillarIndex = state.selectedPillarIndex,
                            isReducedMotion = state.isReducedMotion,
                            isWideScreen = isWideScreen,
                            onSelectPillar = viewModel::selectPillar
                        )
                    }
                }

                item(key = "projects") {
                    SectionContainer(isWideScreen = isWideScreen) {
                        ProjectsSection(
                            activeFilter = state.projectFilter,
                            selectedProject = state.selectedProject,
                            isWideScreen = isWideScreen,
                            onSelectFilter = viewModel::setProjectFilter,
                            onOpenProject = viewModel::openProject,
                            onCloseProject = viewModel::closeProject,
                            onDiscussSimilarWork = { scrollToSection(PortfolioSection.CONTACT) }
                        )
                    }
                }

                item(key = "skills") {
                    SectionContainer(isWideScreen = isWideScreen) {
                        SkillsSection(
                            selectedSkillGroupId = state.selectedSkillGroupId,
                            isWideScreen = isWideScreen,
                            onSelectGroup = viewModel::selectSkillGroup
                        )
                    }
                }

                item(key = "process_journey") {
                    SectionContainer(isWideScreen = isWideScreen) {
                        ProcessAndJourneySection(
                            activeProcessStepIndex = state.activeProcessStepIndex,
                            isWideScreen = isWideScreen,
                            onSelectProcessStep = viewModel::selectProcessStep
                        )
                    }
                }

                item(key = "contact") {
                    SectionContainer(isWideScreen = isWideScreen) {
                        ContactSection(
                            localTime = state.localTime,
                            formState = state.contactForm,
                            isWideScreen = isWideScreen,
                            onNameChange = viewModel::updateContactName,
                            onEmailChange = viewModel::updateContactEmail,
                            onSubjectChange = viewModel::updateContactSubject,
                            onMessageChange = viewModel::updateContactMessage,
                            onSubmit = viewModel::submitContactForm,
                            onSummaryCopied = viewModel::markSummaryCopied,
                            onSocialClick = { viewModel.playSfx(SfxKind.CLICK) }
                        )
                    }
                }

                item(key = "footer") {
                    SoloFooter(
                        onNavigateSection = ::scrollToSection,
                        onShowNotFound = { viewModel.showNotFoundView(true) }
                    )
                }
            }

            // Sticky top bar
            SoloTopBar(
                scrollProgress = scrollProgress,
                isScrolled = isScrolled,
                isWideScreen = isWideScreen,
                activeSection = state.activeSection,
                soundMasterEnabled = state.soundPrefs.masterEnabled,
                mobileNavOpen = state.isMobileNavOpen,
                onNavigateSection = ::scrollToSection,
                onToggleSound = viewModel::toggleMasterSound,
                onOpenStudio = {
                    viewModel.setMobileNavOpen(false)
                    viewModel.setStudioDrawerOpen(true)
                },
                onToggleMobileNav = {
                    viewModel.setMobileNavOpen(!state.isMobileNavOpen)
                }
            )
        }

        StudioDrawerSheet(
            open = state.isStudioDrawerOpen,
            themeId = state.themeId,
            autoRotate = state.autoRotate,
            rotationIntervalSec = state.rotationIntervalSec,
            secondsRemaining = state.secondsRemaining,
            soundPrefs = state.soundPrefs,
            localTime = state.localTime,
            onDismiss = { viewModel.setStudioDrawerOpen(false) },
            onSelectTheme = { viewModel.setTheme(it, userInitiated = true) },
            onToggleAutoRotate = viewModel::toggleAutoRotate,
            onSetRotationInterval = viewModel::setRotationIntervalSec,
            onToggleMasterSound = viewModel::toggleMasterSound,
            onToggleAmbient = viewModel::toggleAmbient,
            onToggleSfx = viewModel::toggleSfx,
            onSetAmbientVolume = viewModel::setAmbientVolume,
            onSetSfxVolume = viewModel::setSfxVolume
        )

        if (!state.splashDone) {
            SplashScreen(
                isReducedMotion = state.isReducedMotion,
                onComplete = viewModel::completeSplash
            )
        }
    }
}

@Composable
private fun SectionContainer(
    isWideScreen: Boolean,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = if (isWideScreen) 32.dp else 18.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 1140.dp)
        ) {
            content()
        }
    }
}
