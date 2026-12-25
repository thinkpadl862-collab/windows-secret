package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.TrialStatus
import com.example.ui.components.MetricChipRow
import com.example.ui.components.StatusPillBadge
import com.example.ui.components.formatRemainingTrialShort
import com.example.ui.theme.CrimsonBorder
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.CrimsonSoftContainer
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.MutedSilver
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.StatusGood
import com.example.ui.theme.StatusGoodBg
import com.example.ui.theme.StatusWarn
import com.example.ui.theme.StatusWarnBg
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun SettingsScreen(
    trialStatus: TrialStatus,
    bannerMessage: String?,
    onPreviewPremiumClick: () -> Unit,
    onSimulateExpiredClick: () -> Unit,
    onResetTrialClick: () -> Unit,
    onCancelMockPremiumClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dateFormatter = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US)
    val firstLaunchStr = dateFormatter.format(Date(trialStatus.firstLaunchTimeMs))

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item(key = "settings_header") {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = stringResource(R.string.settings_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = PureWhite
                )
                Text(
                    text = "متابعة عداد التجربة المجانية ومعاينة شاشة خطة Premium",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSilver
                )
            }
        }

        // Confirmation Banner
        item(key = "settings_banner") {
            AnimatedVisibility(visible = !bannerMessage.isNullOrBlank()) {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = StatusGoodBg,
                    border = BorderStroke(1.dp, StatusGood.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = StatusGood,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = bannerMessage.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = PureWhite
                        )
                    }
                }
            }
        }

        // Trial & Subscription Status Card
        item(key = "trial_status_card") {
            Surface(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = SurfaceDark,
                border = BorderStroke(1.dp, if (trialStatus.isMockPremiumActive) StatusGood.copy(alpha = 0.45f) else CrimsonBorder)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (trialStatus.isMockPremiumActive) StatusGoodBg else CrimsonSoftContainer
                                )
                                .border(
                                    1.dp,
                                    if (trialStatus.isMockPremiumActive) StatusGood.copy(alpha = 0.4f) else CrimsonBorder,
                                    RoundedCornerShape(14.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (trialStatus.isMockPremiumActive) Icons.Rounded.Verified else Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = if (trialStatus.isMockPremiumActive) StatusGood else CrimsonBright,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.settings_trial_title),
                                style = MaterialTheme.typography.titleMedium,
                                color = PureWhite
                            )
                            Text(
                                text = "محفوظة محلياً باستخدام SharedPreferences",
                                style = MaterialTheme.typography.labelSmall,
                                color = MutedSilver
                            )
                        }
                        StatusPillBadge(
                            text = when {
                                trialStatus.isMockPremiumActive -> "Premium"
                                trialStatus.isTrialExpired -> "منتهية"
                                else -> "نشطة"
                            },
                            textColor = when {
                                trialStatus.isMockPremiumActive -> StatusGood
                                trialStatus.isTrialExpired -> CrimsonBright
                                else -> PureWhite
                            },
                            backgroundColor = when {
                                trialStatus.isMockPremiumActive -> StatusGoodBg
                                trialStatus.isTrialExpired -> CrimsonSoftContainer
                                else -> CrimsonPrimary
                            }
                        )
                    }

                    if (!trialStatus.isMockPremiumActive) {
                        LinearProgressIndicator(
                            progress = { trialStatus.progressFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = if (trialStatus.isTrialExpired) CrimsonBright else CrimsonPrimary,
                            trackColor = SurfaceElevated,
                            strokeCap = StrokeCap.Round
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetricChipRow(
                            label = "وقت أول تشغيل للتطبيق",
                            value = firstLaunchStr,
                            valueLtr = true
                        )
                        if (trialStatus.isMockPremiumActive && trialStatus.activePlan != null) {
                            MetricChipRow(
                                label = "الخطة النشطة (محاكاة)",
                                value = "${trialStatus.activePlan.titleAr} (${trialStatus.activePlan.priceDisplay})",
                                valueLtr = false
                            )
                        } else {
                            MetricChipRow(
                                label = "الوقت المتبقي من التجربة",
                                value = if (trialStatus.isTrialExpired) "0 د (انتهت)" else formatRemainingTrialShort(trialStatus.remainingMs),
                                valueLtr = false
                            )
                        }
                    }
                }
            }
        }

        // Test & Preview Controls Card
        item(key = "preview_controls") {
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
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WorkspacePremium,
                            contentDescription = null,
                            tint = CrimsonBright,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "اختبار خطة Premium",
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite
                        )
                    }

                    // Required exact button name
                    Button(
                        onClick = onPreviewPremiumClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("preview_premium_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CrimsonPrimary,
                            contentColor = PureWhite
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Visibility,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = stringResource(R.string.settings_preview_premium_btn),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    OutlinedButton(
                        onClick = onSimulateExpiredClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("simulate_expired_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, CrimsonBorder)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Timer,
                            contentDescription = null,
                            tint = CrimsonBright,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = "محاكاة مرور 48 ساعة وإغلاق التجربة",
                            style = MaterialTheme.typography.labelLarge,
                            color = CrimsonBright
                        )
                    }

                    OutlinedButton(
                        onClick = onResetTrialClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("reset_trial_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, HairlineBorder)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RestartAlt,
                            contentDescription = null,
                            tint = PureWhite,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = stringResource(R.string.settings_reset_trial_btn),
                            style = MaterialTheme.typography.labelLarge,
                            color = PureWhite
                        )
                    }

                    if (trialStatus.isMockPremiumActive) {
                        OutlinedButton(
                            onClick = onCancelMockPremiumClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("cancel_mock_premium_button"),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, StatusWarn.copy(alpha = 0.5f))
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Cancel,
                                contentDescription = null,
                                tint = StatusWarn,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(
                                text = "إلغاء الاشتراك التجريبي (Mock Billing)",
                                style = MaterialTheme.typography.labelLarge,
                                color = StatusWarn
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = StatusWarnBg,
                        border = BorderStroke(1.dp, StatusWarn.copy(alpha = 0.3f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = null,
                                tint = StatusWarn,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(16.dp)
                            )
                            Text(
                                text = stringResource(R.string.premium_mock_notice),
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }
        }

        // About & Privacy Card
        item(key = "about_card") {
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
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = null,
                            tint = StatusGood,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = stringResource(R.string.settings_about_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite
                        )
                    }
                    Text(
                        text = stringResource(R.string.settings_about_body),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSilver
                    )
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Text(
                            text = "Windows Secrets • v1.0.0 • Native Android RTL",
                            style = MaterialTheme.typography.labelSmall,
                            color = MutedSilver
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }
    }
}
