package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.SubscriptionPlan
import com.example.ui.components.StatusPillBadge
import com.example.ui.theme.CrimsonBorder
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.CrimsonSoftContainer
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MutedSilver
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.StatusWarn
import com.example.ui.theme.StatusWarnBg
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated

@Composable
fun PremiumPaywallScreen(
    selectedPlan: SubscriptionPlan,
    isPreviewMode: Boolean,
    onSelectPlan: (SubscriptionPlan) -> Unit,
    onSubscribeClick: () -> Unit,
    onDismiss: () -> Unit,
    onResetTrial: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(enabled = true) {
        if (isPreviewMode) onDismiss()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1F0C0E),
                        ObsidianBg,
                        ObsidianBg
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top bar with close button (when previewing)
            Row(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusPillBadge(
                    text = if (isPreviewMode) "معاينة شاشة بعد 48 ساعة" else "انتهت التجربة المجانية (48 ساعة)",
                    textColor = CrimsonBright,
                    backgroundColor = CrimsonSoftContainer,
                    borderColor = CrimsonBorder
                )
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("paywall_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "إغلاق",
                        tint = PureWhite
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Emblem
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(CrimsonPrimary, Color(0xFF5A1112))
                        )
                    )
                    .border(2.dp, CrimsonBright.copy(alpha = 0.65f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.WorkspacePremium,
                    contentDescription = "خطة Premium",
                    tint = PureWhite,
                    modifier = Modifier.size(38.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.premium_title),
                style = MaterialTheme.typography.headlineMedium,
                color = PureWhite,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.premium_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MutedSilver,
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(max = 480.dp)
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Benefits Card
            Surface(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = SurfaceDark,
                border = BorderStroke(1.dp, HairlineBorder)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    PremiumBenefitRow("وصول غير محدود لجميع أسرار ويندوز وإصلاح المشاكل")
                    PremiumBenefitRow("اختصارات لوحة المفاتيح المصنفة مع زر نسخ فوري")
                    PremiumBenefitRow("فحص حقيقي مباشر للذاكرة (RAM) والتخزين والبطارية")
                    PremiumBenefitRow("تجربة نظيفة ومريحة للعين بدون أي إعلانات")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Two Plan Options
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PlanOptionCard(
                    plan = SubscriptionPlan.ANNUAL,
                    isSelected = selectedPlan == SubscriptionPlan.ANNUAL,
                    onClick = { onSelectPlan(SubscriptionPlan.ANNUAL) },
                    modifier = Modifier.testTag("plan_annual_card")
                )
                PlanOptionCard(
                    plan = SubscriptionPlan.MONTHLY,
                    isSelected = selectedPlan == SubscriptionPlan.MONTHLY,
                    onClick = { onSelectPlan(SubscriptionPlan.MONTHLY) },
                    modifier = Modifier.testTag("plan_monthly_card")
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            // Primary Subscribe Button
            Button(
                onClick = onSubscribeClick,
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("subscribe_mock_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CrimsonPrimary,
                    contentColor = PureWhite
                )
            ) {
                Text(
                    text = "تفعيل ${selectedPlan.titleAr} (${selectedPlan.priceDisplay})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Mock Billing Disclaimer
            Surface(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = StatusWarnBg,
                border = BorderStroke(1.dp, StatusWarn.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = StatusWarn,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(18.dp)
                    )
                    Text(
                        text = stringResource(R.string.premium_mock_notice),
                        style = MaterialTheme.typography.bodySmall,
                        color = PureWhite.copy(alpha = 0.92f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (!isPreviewMode) {
                TextButton(
                    onClick = onResetTrial,
                    modifier = Modifier.testTag("paywall_reset_trial_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RestartAlt,
                        contentDescription = null,
                        tint = MutedSilver,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(
                        text = "إعادة ضبط عداد التجربة (للاختبار)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MutedSilver
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun PremiumBenefitRow(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = CrimsonBright,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = PureWhite
        )
    }
}

@Composable
private fun PlanOptionCard(
    plan: SubscriptionPlan,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) CrimsonSoftContainer else SurfaceDark,
        animationSpec = tween(220),
        label = "plan_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) CrimsonPrimary else if (plan.isBestValue) CrimsonBorder else HairlineBorder,
        animationSpec = tween(220),
        label = "plan_border"
    )

    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = if (isSelected) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = if (isSelected) CrimsonBright else MutedSilver,
                    modifier = Modifier.size(24.dp)
                )

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = plan.titleAr,
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite
                        )
                        if (plan.isBestValue) {
                            StatusPillBadge(
                                text = "أفضل قيمة",
                                textColor = PureWhite,
                                backgroundColor = CrimsonPrimary,
                                borderColor = CrimsonBright
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = plan.noteAr,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isSelected) PureWhite.copy(alpha = 0.85f) else MutedSilver
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Text(
                            text = plan.priceDisplay,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) PureWhite else if (plan.isBestValue) CrimsonBright else PureWhite
                        )
                    }
                    Text(
                        text = plan.periodAr,
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedSilver
                    )
                }
            }
        }
    }
}
