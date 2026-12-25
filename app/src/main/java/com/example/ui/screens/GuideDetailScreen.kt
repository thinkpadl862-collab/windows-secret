package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.GuideItem
import com.example.ui.components.CommandCodeBox
import com.example.ui.components.StatusPillBadge
import com.example.ui.components.toImageVector
import com.example.ui.theme.CrimsonBorder
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.CrimsonSoftContainer
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.MutedSilver
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.StatusWarn
import com.example.ui.theme.StatusWarnBg
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated

@Composable
fun GuideDetailScreen(
    item: GuideItem,
    onBack: () -> Unit,
    onCopied: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
    ) {
        // Sticky clean header with RTL-aware back button
        Surface(
            color = SurfaceDark,
            border = BorderStroke(1.dp, HairlineBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "رجوع",
                        tint = PureWhite
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.category.titleAr,
                        style = MaterialTheme.typography.labelSmall,
                        color = CrimsonBright
                    )
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = PureWhite,
                        maxLines = 1
                    )
                }
                StatusPillBadge(
                    text = item.difficultyLabel,
                    textColor = MutedSilver,
                    backgroundColor = SurfaceElevated,
                    borderColor = HairlineBorder,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Title Hero Card
            item(key = "detail_hero") {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = SurfaceDark,
                    border = BorderStroke(1.dp, CrimsonBorder.copy(alpha = 0.7f))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(CrimsonSoftContainer)
                                    .border(1.dp, CrimsonBorder, RoundedCornerShape(16.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.iconType.toImageVector(),
                                    contentDescription = null,
                                    tint = CrimsonBright,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    StatusPillBadge(
                                        text = item.shortcutGroup?.let { "اختصار • ${it.labelAr}" }
                                            ?: item.category.titleAr,
                                        textColor = CrimsonBright,
                                        backgroundColor = CrimsonSoftContainer,
                                        borderColor = CrimsonBorder
                                    )
                                    if (!item.badge.isNullOrBlank()) {
                                        StatusPillBadge(
                                            text = item.badge,
                                            textColor = PureWhite,
                                            backgroundColor = CrimsonPrimary,
                                            borderColor = CrimsonBright
                                        )
                                    }
                                }
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = PureWhite
                                )
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = null,
                                tint = MutedSilver,
                                modifier = Modifier
                                    .padding(top = 3.dp)
                                    .size(18.dp)
                            )
                            Text(
                                text = item.description,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MutedSilver
                            )
                        }
                    }
                }
            }

            // Copyable Command / Shortcut Box
            item(key = "detail_command") {
                CommandCodeBox(
                    commandText = item.commandOrShortcut,
                    hint = item.commandHint,
                    onCopied = onCopied,
                    modifier = Modifier.widthIn(max = 720.dp),
                    buttonTestTag = "detail_copy_button"
                )
            }

            // Step-by-step numbered instructions
            item(key = "detail_steps") {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = SurfaceDark,
                    border = BorderStroke(1.dp, HairlineBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.FormatListNumbered,
                                contentDescription = null,
                                tint = CrimsonBright,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "الخطوات العملية",
                                style = MaterialTheme.typography.titleLarge,
                                color = PureWhite
                            )
                        }

                        item.steps.forEachIndexed { index, stepText ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(CrimsonSoftContainer)
                                        .border(1.dp, CrimsonPrimary, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${index + 1}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = PureWhite
                                    )
                                }
                                Text(
                                    text = stepText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = PureWhite,
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Safety Warning Card
            item(key = "detail_safety") {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = StatusWarnBg,
                    border = BorderStroke(1.dp, StatusWarn.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(StatusWarn.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WarningAmber,
                                contentDescription = "تنبيه أمان",
                                tint = StatusWarn,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "تنبيه أمان",
                                style = MaterialTheme.typography.titleSmall,
                                color = StatusWarn
                            )
                            Text(
                                text = item.safetyNote,
                                style = MaterialTheme.typography.bodyMedium,
                                color = PureWhite.copy(alpha = 0.92f)
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
