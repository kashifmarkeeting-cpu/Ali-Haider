package com.example.ui.sections

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PortfolioContent
import com.example.model.PortfolioSection
import com.example.ui.components.BrandMark
import com.example.ui.components.BrandMarkSize
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalSoloPalette
import com.example.ui.theme.OutfitFontFamily
import com.example.viewmodel.ContactFormState
import com.example.viewmodel.ContactSubmissionStatus

@Composable
fun ContactSection(
    localTime: String,
    formState: ContactFormState,
    isWideScreen: Boolean,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onSummaryCopied: () -> Unit,
    onSocialClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        if (isWideScreen) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.Top
            ) {
                ContactInfoColumn(
                    modifier = Modifier.weight(0.95f),
                    localTime = localTime,
                    onOpenUrl = { url ->
                        onSocialClick()
                        runCatching {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                    }
                )
                ContactFormCard(
                    modifier = Modifier.weight(1.25f),
                    formState = formState,
                    onNameChange = onNameChange,
                    onEmailChange = onEmailChange,
                    onSubjectChange = onSubjectChange,
                    onMessageChange = onMessageChange,
                    onSubmit = onSubmit,
                    onSummaryCopied = onSummaryCopied
                )
            }
        } else {
            ContactInfoColumn(
                modifier = Modifier.fillMaxWidth(),
                localTime = localTime,
                onOpenUrl = { url ->
                    onSocialClick()
                    runCatching {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    }
                }
            )
            ContactFormCard(
                modifier = Modifier.fillMaxWidth(),
                formState = formState,
                onNameChange = onNameChange,
                onEmailChange = onEmailChange,
                onSubjectChange = onSubjectChange,
                onMessageChange = onMessageChange,
                onSubmit = onSubmit,
                onSummaryCopied = onSummaryCopied
            )
        }
    }
}

@Composable
private fun ContactInfoColumn(
    localTime: String,
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "LET'S CONNECT",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.4.sp,
                color = palette.accentBright
            )
            Text(
                text = "Build Something Memorable.",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                lineHeight = 38.sp,
                color = palette.text
            )
        }

        Text(
            text = "Whether you are exploring an interactive experience, a design system, or a creative collaboration, send a message and start the conversation.",
            fontSize = 15.sp,
            lineHeight = 23.sp,
            color = palette.textMuted
        )

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = palette.surface,
            border = BorderStroke(1.dp, palette.borderSubtle)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Schedule,
                            contentDescription = null,
                            tint = palette.accentBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Visitor Local Time",
                            fontSize = 13.sp,
                            color = palette.textMuted
                        )
                    }
                    Text(
                        text = localTime,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.text
                    )
                }

                HorizontalDivider(color = palette.borderSubtle)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MailOutline,
                            contentDescription = null,
                            tint = palette.accentBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Direct Channels",
                            fontSize = 13.sp,
                            color = palette.textMuted
                        )
                    }
                    Text(
                        text = "Social & Form",
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PortfolioContent.SOCIAL_LINKS.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            pair.forEach { link ->
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { onOpenUrl(link.url) }
                                        .testTag("contact_social_${link.label.lowercase().replace(" ", "_")}"),
                                    shape = RoundedCornerShape(12.dp),
                                    color = palette.bg,
                                    border = BorderStroke(1.dp, palette.borderSubtle)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        when (link.label) {
                                            "GitHub" -> Icon(
                                                imageVector = Icons.Default.Code,
                                                contentDescription = null,
                                                tint = palette.accentBright,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            "Instagram" -> Icon(
                                                imageVector = Icons.Default.PhotoCamera,
                                                contentDescription = null,
                                                tint = palette.accentBright,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            "LinkedIn" -> Icon(
                                                imageVector = Icons.Default.WorkOutline,
                                                contentDescription = null,
                                                tint = palette.accentBright,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            else -> Text(
                                                text = "𝕏",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp,
                                                color = palette.accentBright
                                            )
                                        }
                                        Text(
                                            text = link.label,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = palette.text,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactFormCard(
    formState: ContactFormState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onSummaryCopied: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = palette.text,
        unfocusedTextColor = palette.text,
        focusedContainerColor = palette.bg,
        unfocusedContainerColor = palette.bg,
        focusedBorderColor = palette.accentBright,
        unfocusedBorderColor = palette.borderSubtle,
        errorBorderColor = Color(0xFFF43F5E),
        cursorColor = palette.accentBright,
        focusedPlaceholderColor = palette.textMuted.copy(alpha = 0.6f),
        unfocusedPlaceholderColor = palette.textMuted.copy(alpha = 0.6f)
    )

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Your Name",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.text
                )
                OutlinedTextField(
                    value = formState.name,
                    onValueChange = onNameChange,
                    placeholder = { Text("Alex Mercer") },
                    isError = formState.nameError != null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_name_input")
                )
                if (formState.nameError != null) {
                    Text(
                        text = formState.nameError,
                        fontSize = 12.sp,
                        color = Color(0xFFFB7185)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Email Address",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.text
                )
                OutlinedTextField(
                    value = formState.email,
                    onValueChange = onEmailChange,
                    placeholder = { Text("you@domain.com") },
                    isError = formState.emailError != null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_email_input")
                )
                if (formState.emailError != null) {
                    Text(
                        text = formState.emailError,
                        fontSize = 12.sp,
                        color = Color(0xFFFB7185)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Subject",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.text
                )
                OutlinedTextField(
                    value = formState.subject,
                    onValueChange = onSubjectChange,
                    placeholder = { Text("Creative Collaboration or App Project") },
                    isError = formState.subjectError != null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_subject_input")
                )
                if (formState.subjectError != null) {
                    Text(
                        text = formState.subjectError,
                        fontSize = 12.sp,
                        color = Color(0xFFFB7185)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Message",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.text
                )
                OutlinedTextField(
                    value = formState.message,
                    onValueChange = onMessageChange,
                    placeholder = { Text("Tell me about your idea, timeline, or creative vision...") },
                    isError = formState.messageError != null,
                    minLines = 4,
                    maxLines = 6,
                    shape = RoundedCornerShape(12.dp),
                    colors = fieldColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_message_input")
                )
                if (formState.messageError != null) {
                    Text(
                        text = formState.messageError,
                        fontSize = 12.sp,
                        color = Color(0xFFFB7185)
                    )
                }
            }

            if (formState.status == ContactSubmissionStatus.SUCCESS ||
                formState.status == ContactSubmissionStatus.ERROR
            ) {
                val isSuccess = formState.status == ContactSubmissionStatus.SUCCESS
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSuccess) palette.accentMuted else Color(0x1FF43F5E),
                    border = BorderStroke(
                        1.dp,
                        if (isSuccess) palette.border else Color(0x59F43F5E)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = if (isSuccess) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                contentDescription = null,
                                tint = if (isSuccess) palette.accentBright else Color(0xFFFB7185),
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = formState.statusMessage,
                                fontSize = 13.sp,
                                lineHeight = 19.sp,
                                color = palette.text
                            )
                        }

                        if (isSuccess) {
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable {
                                        val summary =
                                            "Subject: ${formState.subject}\nFrom: ${formState.name} (${formState.email})\n\n${formState.message}"
                                        clipboard.setText(AnnotatedString(summary))
                                        onSummaryCopied()
                                    }
                                    .testTag("contact_copy_button"),
                                shape = RoundedCornerShape(10.dp),
                                color = palette.surface,
                                border = BorderStroke(1.dp, palette.border)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = null,
                                        tint = palette.text,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = if (formState.copiedSummary) "Copied" else "Copy Message",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = palette.text
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Protected · Instant validation",
                    fontSize = 11.sp,
                    color = palette.textMuted,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = onSubmit,
                    enabled = formState.status != ContactSubmissionStatus.SUBMITTING,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = palette.accent,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("contact_submit_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (formState.status == ContactSubmissionStatus.SUBMITTING) {
                            "Sending..."
                        } else {
                            "Send Message"
                        },
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SoloFooter(
    onNavigateSection: (PortfolioSection) -> Unit,
    onShowNotFound: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSoloPalette.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(palette.surface)
    ) {
        HorizontalDivider(color = palette.borderSubtle)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 28.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 1140.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BrandMark(size = BrandMarkSize.SM)
                    Text(
                        text = "Digital Creator · Developer · Creative Mind",
                        fontSize = 12.sp,
                        color = palette.textMuted
                    )
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PortfolioSection.entries.forEach { sec ->
                        Text(
                            text = sec.label,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = palette.textMuted,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { onNavigateSection(sec) }
                                .padding(vertical = 6.dp, horizontal = 4.dp)
                                .testTag("footer_nav_${sec.id}")
                        )
                    }
                    Text(
                        text = "404 Page",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.textMuted,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable(onClick = onShowNotFound)
                            .padding(vertical = 6.dp, horizontal = 4.dp)
                            .testTag("footer_404_button")
                    )
                }

                Text(
                    text = buildAnnotatedString {
                        append("© 2026 SOLO · Theme: ")
                        withStyle(SpanStyle(color = palette.accentBright, fontWeight = FontWeight.Medium)) {
                            append(palette.name)
                        }
                    },
                    fontSize = 12.sp,
                    color = palette.textMuted
                )
            }
        }
    }
}
