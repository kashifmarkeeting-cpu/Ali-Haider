package com.example.data

import com.example.R
import com.example.model.AboutPillar
import com.example.model.JourneyMilestone
import com.example.model.ProcessStep
import com.example.model.ProjectCategory
import com.example.model.ProjectItem
import com.example.model.ServiceItem
import com.example.model.SkillCapability
import com.example.model.SkillGroup
import com.example.model.SkillTier
import com.example.model.SocialLink

object PortfolioContent {

    object Hero {
        const val INTRO = "Hello, welcome to my digital world"
        const val GREETING = "Hello, I'm"
        const val BRAND = "SOLO"
        val ROLES = listOf(
            "Developer",
            "Digital Creator",
            "Designer",
            "Creative Mind",
            "Technology Enthusiast"
        )
        const val DESCRIPTION =
            "Exploring the digital world, building creative experiences, and turning ambitious ideas into reality."
        const val PRIMARY_CTA = "Explore My World"
        const val SECONDARY_CTA = "Let's Connect"
        const val STUDIO_STATUS = "Decorative Studio Status · Open for Creative Projects"
    }

    object About {
        const val HEADLINE = "Beyond the Ordinary."
        const val LEAD =
            "I craft interactive digital spaces where engineering precision meets atmospheric design."
        val PARAGRAPHS = listOf(
            "Under the identity SOLO, I explore how modern architecture, expressive typography, and responsive motion come together to shape memorable digital products.",
            "Every interface is treated as a living environment—balancing crisp usability and performance with intentional lighting, sound, and tactile micro-interactions."
        )
        val PILLARS = listOf(
            AboutPillar(
                title = "Developer Identity",
                detail = "Focused on clean typed architecture, modular UI systems, and fluid GPU-friendly animation pipelines."
            ),
            AboutPillar(
                title = "Creative Philosophy",
                detail = "Technology feels most human when every transition has purpose, rhythm, and clarity—never visual noise."
            ),
            AboutPillar(
                title = "Digital Interests",
                detail = "Generative visuals, spatial audio interfaces, adaptive design systems, and cross-platform mobile experiences."
            )
        )
    }

    val SKILL_GROUPS: List<SkillGroup> = listOf(
        SkillGroup(
            id = "frontend",
            label = "Frontend Development",
            headline = "Resilient Architecture & Motion Code",
            description = "Building fast, accessible, component-driven applications engineered to scale cleanly across mobile and tablet.",
            capabilities = listOf(
                SkillCapability(
                    name = "Modular UI Systems",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Typed state architecture, reactive ViewModels, and modular reusable UI primitives built for longevity.",
                    tools = listOf("Kotlin & Compose", "TypeScript", "StateFlow", "Unidirectional Flow")
                ),
                SkillCapability(
                    name = "Responsive Adaptive Layouts",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Adaptive grids and flexible compositions with fluid typography scales and edge-to-edge precision.",
                    tools = listOf("Window Size Classes", "Edge-to-Edge", "Fluid Type", "Responsive Grids")
                ),
                SkillCapability(
                    name = "Performance & Accessibility",
                    tier = SkillTier.SPECIALIZED,
                    detail = "GPU-composited animations, reduced-motion compliance, lazy media loading, and semantic screen-reader navigation.",
                    tools = listOf("A11y / TalkBack", "60fps Canvas", "Device Adaptation")
                )
            )
        ),
        SkillGroup(
            id = "web-design",
            label = "Visual Design",
            headline = "Editorial Hierarchy & Visual Direction",
            description = "Designing cohesive digital surfaces where contrast, negative space, and typographic pacing guide attention effortlessly.",
            capabilities = listOf(
                SkillCapability(
                    name = "Dynamic Theme Systems",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Multi-palette token architectures that transition atmosphere seamlessly without altering structural integrity.",
                    tools = listOf("Design Tokens", "Color Contrast", "Surface Depth")
                ),
                SkillCapability(
                    name = "Kinetic Typography",
                    tier = SkillTier.SPECIALIZED,
                    detail = "Expressive display scales, staggered text reveals, and controlled transition choreography.",
                    tools = listOf("Outfit Display", "Type Scales", "Text Choreography")
                ),
                SkillCapability(
                    name = "Visual Composition",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Balancing focal anchors, asymmetric grids, and layered media framing across every viewport.",
                    tools = listOf("Bento Grids", "Editorial Splits", "Lighting Rim")
                )
            )
        ),
        SkillGroup(
            id = "ui-ux",
            label = "UI/UX Design",
            headline = "Intuitive Flows & Tactile Feedback",
            description = "Translating complex capabilities into calm, human-centered controls that respond within milliseconds.",
            capabilities = listOf(
                SkillCapability(
                    name = "Interaction Design",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Sub-200ms state settling, spring affordances, and clear feedback across touch screens and pointers.",
                    tools = listOf("Micro-interactions", "Touch Targets", "Focus States")
                ),
                SkillCapability(
                    name = "Design Systems",
                    tier = SkillTier.SPECIALIZED,
                    detail = "Unified spacing, radius scales, and reusable component contracts tailored for native mobile and web.",
                    tools = listOf("Component Tokens", "Navigation Patterns", "Modals")
                ),
                SkillCapability(
                    name = "Usability & Clarity",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Clear visual hierarchy, validated forms, and graceful error states that never leave users guessing.",
                    tools = listOf("Form Validation", "Offline UX", "Information Flow")
                )
            )
        ),
        SkillGroup(
            id = "creative-dev",
            label = "Creative Development",
            headline = "Atmospheric Motion & Procedural Audio",
            description = "Bridging visual art and engineering with real-time canvas environments and gentle procedural soundscapes.",
            capabilities = listOf(
                SkillCapability(
                    name = "Interactive Canvas Worlds",
                    tier = SkillTier.SPECIALIZED,
                    detail = "Lightweight Compose Canvas particle fields, grids, and atmospheric lighting tuned to frame budgets.",
                    tools = listOf("Compose Canvas", "Parallax Layers", "Particle Physics")
                ),
                SkillCapability(
                    name = "Motion Choreography",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Scroll-linked reveals, spring physics, and smooth layout transitions across themes and modals.",
                    tools = listOf("Spring Physics", "Animated Visibility", "Color Interpolation")
                ),
                SkillCapability(
                    name = "Procedural Audio Synthesis",
                    tier = SkillTier.EXPLORATORY,
                    detail = "Zero-dependency procedural ambient pads and subtle interface audio cues with independent user controls.",
                    tools = listOf("PCM AudioTrack", "Ambient Pads", "UI Sound Design")
                )
            )
        ),
        SkillGroup(
            id = "interactive",
            label = "Interactive Experiences",
            headline = "Immersive Storytelling on Mobile",
            description = "Crafting portfolio experiences, launch showcases, and digital exhibitions that invite active exploration.",
            capabilities = listOf(
                SkillCapability(
                    name = "Touch & Gesture Reactivity",
                    tier = SkillTier.SPECIALIZED,
                    detail = "Subtle parallax depth, touch-reactive atmospheric halos, and responsive gesture handling.",
                    tools = listOf("Pointer Tracking", "Touch Parallax", "Depth Layers")
                ),
                SkillCapability(
                    name = "Offline-First Architecture",
                    tier = SkillTier.SPECIALIZED,
                    detail = "Zero-network bundled media, local DataStore preference persistence, and instant launch readiness.",
                    tools = listOf("DataStore", "Bundled Assets", "Native Shell")
                ),
                SkillCapability(
                    name = "Modular Storytelling",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Cohesive multi-section pacing with smooth navigation, progress indicators, and deep-dive project sheets.",
                    tools = listOf("Detail Modals", "Scroll Spy", "Section Rhythm")
                )
            )
        ),
        SkillGroup(
            id = "digital-creativity",
            label = "Digital Creativity",
            headline = "Concept Direction & Future Exploration",
            description = "Exploring emerging creative workflows from spatial interfaces to brand identity systems.",
            capabilities = listOf(
                SkillCapability(
                    name = "Brand Identity & Art Direction",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Distinctive wordmarks, symbolic geometry, and cohesive atmosphere across visuals and copy.",
                    tools = listOf("Identity Marks", "Mood Systems", "Visual Tone")
                ),
                SkillCapability(
                    name = "Rapid Interactive Prototyping",
                    tier = SkillTier.CORE_CRAFT,
                    detail = "Turning rough sparks into testable, animated prototypes quickly to validate feel and flow.",
                    tools = listOf("Interactive Demos", "Rapid Iteration", "UI Labs")
                ),
                SkillCapability(
                    name = "Cross-Platform Thinking",
                    tier = SkillTier.EXPLORATORY,
                    detail = "Designing shared logic and responsive interfaces that move seamlessly between web and native Android.",
                    tools = listOf("Shared Logic", "Mobile UX", "Material 3")
                )
            )
        )
    )

    val PROJECTS: List<ProjectItem> = listOf(
        ProjectItem(
            id = "aurora-spatial",
            title = "Aurora Spatial Synthesizer",
            category = ProjectCategory.INTERACTIVE,
            year = "2026",
            summary = "Interactive ambient sound workstation combining real-time waveform geometry with tactile hardware-inspired dials.",
            description = "A concept exploration in tactile audio design. Built to prove that native real-time synthesis can feel physical, calm, and visually atmospheric without heavy plugin downloads.",
            imageRes = R.drawable.project_aurora_spatial,
            isWide = true,
            technologies = listOf("Kotlin", "PCM Audio", "Compose Canvas", "Motion"),
            architectureNotes = listOf(
                "Zero-dependency procedural polyphonic pad engine with soft resonant filtering.",
                "60fps harmonic visualizer decoupled from UI recompositions via dedicated state.",
                "Touch-friendly gesture controls supporting smooth continuous modulation."
            ),
            deliverables = listOf(
                "Interactive Audio Prototype",
                "Waveform Visualizer Engine",
                "Custom Hardware-Inspired UI Kit"
            ),
            conceptStatus = "Showcase Concept · Placeholder Portfolio Entry"
        ),
        ProjectItem(
            id = "kinetic-monolith",
            title = "Monolith Kinetic Exhibition",
            category = ProjectCategory.DESIGN_SYSTEMS,
            year = "2026",
            summary = "Editorial exhibition pairing architectural monochrome photography with sculptural typographic pacing and fluid transitions.",
            description = "An editorial digital gallery experiment focused on negative space, measured contrast scrims, and seamless transition choreography between curated spatial works.",
            imageRes = R.drawable.project_kinetic_type,
            isWide = false,
            technologies = listOf("Jetpack Compose", "Material 3", "Outfit Type", "Fluid Scale"),
            architectureNotes = listOf(
                "Dynamic typographic scale calibrated across compact phones and wide tablets.",
                "GPU-composited image reveals avoiding layout shift or paint thrashing.",
                "Accessible detail viewer with smooth back-gesture dismissal."
            ),
            deliverables = listOf(
                "Editorial Layout System",
                "Kinetic Type Primitives",
                "Responsive Gallery Lightbox"
            ),
            conceptStatus = "Showcase Concept · Placeholder Portfolio Entry"
        ),
        ProjectItem(
            id = "nebula-prism",
            title = "Prism Light Field Lab",
            category = ProjectCategory.SPATIAL_WEBGL,
            year = "2025",
            summary = "Atmospheric particle and light-refraction study translating touch movement into layered rim lighting and volumetric depth.",
            description = "A visual laboratory studying how minimal dark surfaces come alive with subtle directional lighting, particle drift, and adaptive performance scaling for mobile devices.",
            imageRes = R.drawable.project_nebula_engine,
            isWide = false,
            technologies = listOf("Compose Canvas", "Kotlin Coroutines", "Design Tokens", "A11y"),
            architectureNotes = listOf(
                "Frame-paced particle simulation tuned to preserve battery and thermal headroom.",
                "Full reduced-motion fallback rendering static atmospheric gradients.",
                "Synchronized color token architecture supporting instant palette transitions."
            ),
            deliverables = listOf(
                "Adaptive Particle Engine",
                "Multi-Theme Token Pipeline",
                "Touch Parallax System"
            ),
            conceptStatus = "Showcase Concept · Placeholder Portfolio Entry"
        ),
        ProjectItem(
            id = "solo-mobile-os",
            title = "Continuum Cross-Device Shell",
            category = ProjectCategory.DESIGN_SYSTEMS,
            year = "2026",
            summary = "Unified progressive web and native mobile application shell designed for seamless handoff between desktop workspaces and pocket screens.",
            description = "An architectural blueprint for converting rich interactive web experiences into native Android applications with persistent state, procedural sound, and adaptive layouts.",
            imageRes = R.drawable.project_monolith_os,
            isWide = true,
            technologies = listOf("Jetpack Compose", "DataStore", "AudioTrack", "Adaptive UI"),
            architectureNotes = listOf(
                "Platform-native storage and audio interfaces matching the original architecture.",
                "Zero-network bundled asset pipeline with instant startup readiness.",
                "Thumb-reachable navigation drawer respecting edge-to-edge system bars."
            ),
            deliverables = listOf(
                "Offline-Ready Native Shell",
                "Responsive Navigation System",
                "Shared Preference Store"
            ),
            conceptStatus = "Showcase Concept · Placeholder Portfolio Entry"
        )
    )

    val SERVICES: List<ServiceItem> = listOf(
        ServiceItem(
            index = "01",
            title = "Interactive App Development",
            description = "Custom Kotlin, Compose, and web applications engineered for responsiveness, clean architecture, and fluid motion.",
            deliverables = listOf("Native & Web Builds", "Component Architecture", "Performance Tuning")
        ),
        ServiceItem(
            index = "02",
            title = "Creative UI & Motion Design",
            description = "Atmospheric interfaces with purposeful typography, refined dark-mode contrast, and tactile micro-interactions.",
            deliverables = listOf("Visual Direction", "Motion Systems", "Interactive Prototypes")
        ),
        ServiceItem(
            index = "03",
            title = "Multi-Theme & Design Systems",
            description = "Token-driven design systems built to stay consistent across themes, viewports, and native mobile targets.",
            deliverables = listOf("Design Tokens", "Reusable UI Kits", "Accessibility Audits")
        ),
        ServiceItem(
            index = "04",
            title = "Mobile-Ready Experiences",
            description = "Touch-first applications structured cleanly with edge-to-edge insets, offline reliability, and procedural polish.",
            deliverables = listOf("Offline Support", "Touch Navigation", "Native Android Craft")
        )
    )

    val PROCESS_STEPS: List<ProcessStep> = listOf(
        ProcessStep(
            step = "01",
            title = "Immersion & Direction",
            description = "Defining the core identity, audience context, visual tone, and interactive goals before writing a single line of layout code.",
            outcome = "Clear creative brief and visual direction"
        ),
        ProcessStep(
            step = "02",
            title = "System & Motion Architecture",
            description = "Establishing typography scales, multi-theme tokens, responsive grids, and meaningful animation rhythms.",
            outcome = "Cohesive design system and interactive flow"
        ),
        ProcessStep(
            step = "03",
            title = "Precision Engineering",
            description = "Building modular typed components, canvas/audio integrations, and accessible interactions with strict performance discipline.",
            outcome = "Production-grade, responsive codebase"
        ),
        ProcessStep(
            step = "04",
            title = "Refinement & Delivery",
            description = "Testing across viewports, themes, reduced-motion preferences, and offline states until every interaction feels effortless.",
            outcome = "Polished, resilient digital launch"
        )
    )

    val JOURNEY_MILESTONES: List<JourneyMilestone> = listOf(
        JourneyMilestone(
            phase = "Chapter 01",
            title = "Foundations in Visual Curiosity",
            focus = "Design & Digital Expression",
            description = "Started exploring how layout, typography, and digital imagery shape the emotional feel of software."
        ),
        JourneyMilestone(
            phase = "Chapter 02",
            title = "Frontend Craft & Architecture",
            focus = "Clean Code & Responsive Systems",
            description = "Focused deeply on clean component engineering, semantic architecture, and responsive precision across every screen size."
        ),
        JourneyMilestone(
            phase = "Chapter 03",
            title = "Interactive Motion & Sound",
            focus = "Creative Development & Audio",
            description = "Combined canvas atmospheres, controlled kinetic typography, and procedural audio into cohesive digital identities."
        ),
        JourneyMilestone(
            phase = "Chapter 04",
            title = "SOLO Digital Identity",
            focus = "Unified Web & Mobile Craft",
            description = "Continuing to build ambitious, human-centered experiences designed cleanly for both desktop immersion and native mobile."
        )
    )

    val TECH_STACK: List<String> = listOf(
        "Kotlin",
        "Jetpack Compose",
        "Material 3",
        "Compose Canvas",
        "PCM AudioTrack",
        "DataStore",
        "StateFlow",
        "Adaptive Layouts",
        "WCAG Accessibility"
    )

    val SOCIAL_LINKS: List<SocialLink> = listOf(
        SocialLink(label = "GitHub", url = "https://github.com", handle = "@solo-dev"),
        SocialLink(label = "X / Twitter", url = "https://x.com", handle = "@solo_creates"),
        SocialLink(label = "Instagram", url = "https://instagram.com", handle = "@solo.digital"),
        SocialLink(label = "LinkedIn", url = "https://linkedin.com", handle = "in/solo-digital")
    )
}
