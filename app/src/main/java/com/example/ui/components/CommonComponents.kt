package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.DesktopWindows
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.ScreenshotMonitor
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.GuideIconType
import com.example.model.GuideItem
import com.example.model.HealthStatus
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonBorder
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.CrimsonSoftContainer
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MutedSilver
import com.example.ui.theme.PureWhite
import com.example.ui.theme.StatusCritical
import com.example.ui.theme.StatusCriticalBg
import com.example.ui.theme.StatusGood
import com.example.ui.theme.StatusGoodBg
import com.example.ui.theme.StatusWarn
import com.example.ui.theme.StatusWarnBg
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated
import kotlinx.coroutines.delay
import java.util.Locale

fun copyTextToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText(label, text)
    clipboard.setPrimaryClip(clip)
}

fun formatBytesGb(bytes: Long): String {
    val gb = bytes.toDouble() / (1024.0 * 1024.0 * 1024.0)
    return String.format(Locale.US, "%.2f GB", gb)
}

fun formatRemainingTrialShort(remainingMs: Long): String {
    val totalMinutes = (remainingMs / 60_000L).coerceAtLeast(0L)
    val hours = totalMinutes / 60L
    val minutes = totalMinutes % 60L
    return if (hours > 0) "${hours} س ${minutes} د" else "${minutes} د"
}

fun GuideIconType.toImageVector(): ImageVector = when (this) {
    GuideIconType.POWER -> Icons.Rounded.PowerSettingsNew
    GuideIconType.ROCKET -> Icons.Rounded.RocketLaunch
    GuideIconType.BROOM -> Icons.Rounded.CleaningServices
    GuideIconType.SPEED -> Icons.Rounded.Speed
    GuideIconType.CLIPBOARD -> Icons.Rounded.ContentPaste
    GuideIconType.SETTINGS_STAR -> Icons.Rounded.AutoAwesome
    GuideIconType.HEAL -> Icons.Rounded.Build
    GuideIconType.STORAGE -> Icons.Rounded.Storage
    GuideIconType.AUDIO -> Icons.Rounded.VolumeUp
    GuideIconType.DISPLAY -> Icons.Rounded.DesktopWindows
    GuideIconType.NETWORK -> Icons.Rounded.Wifi
    GuideIconType.SHIELD -> Icons.Rounded.Shield
    GuideIconType.LOCK -> Icons.Rounded.Lock
    GuideIconType.TERMINAL -> Icons.Rounded.Terminal
    GuideIconType.WINDOW -> Icons.Rounded.GridView
    GuideIconType.BROWSER -> Icons.Rounded.Language
    GuideIconType.SCREENSHOT -> Icons.Rounded.ScreenshotMonitor
    GuideIconType.RECORD -> Icons.Rounded.Videocam
}

fun HealthStatus.colors(): Pair<Color, Color> = when (this) {
    HealthStatus.EXCELLENT, HealthStatus.GOOD -> StatusGood to StatusGoodBg
    HealthStatus.WARNING -> StatusWarn to StatusWarnBg
    HealthStatus.CRITICAL -> StatusCritical to StatusCriticalBg
}

@Composable
fun StatusPillBadge(
    text: String,
    textColor: Color,
    backgroundColor: Color,
    modifier: Modifier = Modifier,
    borderColor: Color = textColor.copy(alpha = 0.25f)
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = backgroundColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            maxLines = 1
        )
    }
}

@Composable
fun SectionHeaderRow(
    title: String,
    subtitle: String? = null,
    countBadge: String? = null,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(CrimsonSoftContainer)
                .border(1.dp, CrimsonBorder, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = CrimsonBright,
                modifier = Modifier.size(20.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = PureWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedSilver,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (!countBadge.isNullOrBlank()) {
            StatusPillBadge(
                text = countBadge,
                textColor = MutedSilver,
                backgroundColor = SurfaceElevated,
                borderColor = HairlineBorder
            )
        }
    }
}

@Composable
fun CommandCodeBox(
    commandText: String,
    hint: String? = null,
    onCopied: (String) -> Unit,
    modifier: Modifier = Modifier,
    buttonTestTag: String = "copy_command_button"
) {
    val context = LocalContext.current
    var copied by remember(commandText) { mutableStateOf(false) }

    LaunchedEffect(copied) {
        if (copied) {
            delay(2000L)
            copied = false
        }
    }

    val buttonBg by animateColorAsState(
        targetValue = if (copied) StatusGoodBg else CrimsonPrimary,
        animationSpec = tween(220),
        label = "copy_btn_bg"
    )
    val buttonContent by animateColorAsState(
        targetValue = if (copied) StatusGood else PureWhite,
        animationSpec = tween(220),
        label = "copy_btn_fg"
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceDark,
        border = BorderStroke(1.dp, if (copied) StatusGood.copy(alpha = 0.55f) else CrimsonBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(CrimsonPrimary)
                )
                Text(
                    text = "الأمر / الاختصار الجاهز",
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedSilver,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    onClick = {
                        copyTextToClipboard(context, "Windows Secrets", commandText)
                        copied = true
                        onCopied(commandText)
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag(buttonTestTag),
                    shape = RoundedCornerShape(12.dp),
                    color = buttonBg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (copied) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                            contentDescription = if (copied) "تم النسخ" else "نسخ الأمر",
                            tint = buttonContent,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (copied) "تم النسخ" else "نسخ",
                            style = MaterialTheme.typography.labelLarge,
                            color = buttonContent
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0A0A0C),
                    border = BorderStroke(1.dp, HairlineBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = ">",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = CrimsonBright,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = commandText,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Medium,
                            color = PureWhite,
                            fontSize = 14.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            if (!hint.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = hint,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedSilver
                )
            }
        }
    }
}

@Composable
fun GuideItemCard(
    item: GuideItem,
    onClick: () -> Unit,
    onQuickCopy: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var justCopied by remember(item.id) { mutableStateOf(false) }

    LaunchedEffect(justCopied) {
        if (justCopied) {
            delay(1800L)
            justCopied = false
        }
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("guide_card_${item.id}"),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceDark,
        border = BorderStroke(1.dp, HairlineBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(CrimsonSoftContainer)
                        .border(1.dp, CrimsonBorder.copy(alpha = 0.7f), RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = item.iconType.toImageVector(),
                        contentDescription = null,
                        tint = CrimsonBright,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        if (!item.badge.isNullOrBlank()) {
                            StatusPillBadge(
                                text = item.badge,
                                textColor = CrimsonBright,
                                backgroundColor = CrimsonSoftContainer,
                                borderColor = CrimsonBorder
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.shortSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSilver,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                    contentDescription = "عرض الشرح التفصيلي",
                    tint = MutedSilver,
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .size(22.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SurfaceElevated,
                        border = BorderStroke(1.dp, HairlineBorder),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = item.commandOrShortcut,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.sp,
                            color = PureWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                        )
                    }
                }

                if (onQuickCopy != null) {
                    val copyBg by animateColorAsState(
                        targetValue = if (justCopied) StatusGoodBg else SurfaceElevated,
                        animationSpec = tween(200),
                        label = "quick_copy_bg"
                    )
                    val copyFg by animateColorAsState(
                        targetValue = if (justCopied) StatusGood else PureWhite,
                        animationSpec = tween(200),
                        label = "quick_copy_fg"
                    )
                    Surface(
                        onClick = {
                            copyTextToClipboard(context, item.title, item.commandOrShortcut)
                            justCopied = true
                            onQuickCopy(item.commandOrShortcut)
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("quick_copy_${item.id}"),
                        shape = RoundedCornerShape(10.dp),
                        color = copyBg,
                        border = BorderStroke(
                            1.dp,
                            if (justCopied) StatusGood.copy(alpha = 0.5f) else CrimsonBorder.copy(alpha = 0.65f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = if (justCopied) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                                contentDescription = if (justCopied) "تم النسخ" else "نسخ ${item.commandOrShortcut}",
                                tint = copyFg,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (justCopied) "تم" else "نسخ",
                                style = MaterialTheme.typography.labelMedium,
                                color = copyFg
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ArcGauge(
    percent: Float,
    accentColor: Color,
    centerValue: String,
    centerLabel: String,
    modifier: Modifier = Modifier,
    sizeDp: Dp = 96.dp,
    strokeWidth: Dp = 9.dp
) {
    val animatedSweep by animateFloatAsState(
        targetValue = (percent.coerceIn(0f, 100f) / 100f) * 260f,
        animationSpec = tween(durationMillis = 650),
        label = "arc_sweep"
    )

    Box(
        modifier = modifier.size(sizeDp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val strokePx = strokeWidth.toPx()
            val inset = strokePx / 2f
            val arcSize = Size(size.width - strokePx, size.height - strokePx)
            val topLeft = Offset(inset, inset)

            // Track
            drawArc(
                color = HairlineBorder,
                startAngle = 140f,
                sweepAngle = 260f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
            // Value arc
            if (animatedSweep > 0.5f) {
                drawArc(
                    color = accentColor,
                    startAngle = 140f,
                    sweepAngle = animatedSweep,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Text(
                    text = centerValue,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PureWhite,
                    fontFamily = JetBrainsMonoFontFamily
                )
            }
            Text(
                text = centerLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MutedSilver
            )
        }
    }
}

@Composable
fun MetricChipRow(
    label: String,
    value: String,
    valueLtr: Boolean = true,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MutedSilver
        )
        if (valueLtr) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.labelLarge,
                    color = PureWhite,
                    fontFamily = JetBrainsMonoFontFamily
                )
            }
        } else {
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = PureWhite
            )
        }
    }
}
