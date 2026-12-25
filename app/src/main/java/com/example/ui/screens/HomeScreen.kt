package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.GuideCategory
import com.example.model.ShortcutGroup
import com.example.ui.MainUiState
import com.example.ui.components.GuideItemCard
import com.example.ui.components.SectionHeaderRow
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
import com.example.ui.theme.SubtleGray
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated

@Composable
fun HomeScreen(
    uiState: MainUiState,
    onGuideClick: (String) -> Unit,
    onQuickCopy: (String) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onCategoryFilterToggle: (GuideCategory?) -> Unit,
    onShortcutGroupSelect: (ShortcutGroup) -> Unit,
    onOpenDiagnostics: () -> Unit,
    onOpenPremiumPreview: () -> Unit,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_hero_windows)
    } else {
        null
    }

    val secrets = uiState.filteredSecrets
    val fixes = uiState.filteredFixes
    val shortcuts = uiState.filteredShortcuts
    val totalResults = secrets.size + fixes.size + shortcuts.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Hero Banner
        item(key = "hero_banner") {
            Box(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, CrimsonBorder.copy(alpha = 0.7f), RoundedCornerShape(24.dp))
            ) {
                AsyncImage(
                    model = R.drawable.img_hero_windows,
                    contentDescription = stringResource(R.string.cd_hero_banner),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(178.dp)
                )

                // Dark scrim from right (RTL reading side) for crystal-clear Arabic contrast
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0x330C0C0E),
                                    Color(0xB80C0C0E),
                                    Color(0xEB0C0C0E)
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            onClick = onOpenPremiumPreview,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("hero_trial_badge"),
                            shape = RoundedCornerShape(50),
                            color = if (uiState.trialStatus.isMockPremiumActive) StatusGoodBg else CrimsonSoftContainer,
                            border = BorderStroke(
                                1.dp,
                                if (uiState.trialStatus.isMockPremiumActive) StatusGood.copy(alpha = 0.5f) else CrimsonBorder
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = if (uiState.trialStatus.isMockPremiumActive) Icons.Rounded.Verified else Icons.Rounded.Timer,
                                    contentDescription = null,
                                    tint = if (uiState.trialStatus.isMockPremiumActive) StatusGood else CrimsonBright,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = when {
                                        uiState.trialStatus.isMockPremiumActive -> "Premium مفعّل"
                                        uiState.trialStatus.isTrialExpired -> "انتهت التجربة"
                                        else -> "تجربة: ${formatRemainingTrialShort(uiState.trialStatus.remainingMs)}"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (uiState.trialStatus.isMockPremiumActive) StatusGood else PureWhite
                                )
                            }
                        }

                        StatusPillBadge(
                            text = "${uiState.allGuides.size} شرحاً جاهزاً",
                            textColor = MutedSilver,
                            backgroundColor = Color(0xCC141418),
                            borderColor = HairlineBorder
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.displaySmall,
                        color = PureWhite
                    )
                    Text(
                        text = "حيل خفية، حلول أعطال سريعة، واختصارات احترافية مع أمر جاهز للنسخ في كل بطاقة.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSilver,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Search Bar
        item(key = "search_bar") {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .testTag("home_search_input"),
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_hint),
                        color = SubtleGray,
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = if (uiState.searchQuery.isNotBlank()) CrimsonBright else MutedSilver
                    )
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onSearchQueryChange("") },
                            modifier = Modifier.testTag("clear_search_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "مسح البحث",
                                tint = MutedSilver
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceDark,
                    unfocusedContainerColor = SurfaceDark,
                    focusedBorderColor = CrimsonPrimary,
                    unfocusedBorderColor = HairlineBorder,
                    focusedTextColor = PureWhite,
                    unfocusedTextColor = PureWhite,
                    cursorColor = CrimsonPrimary
                )
            )
        }

        // 3 Quick Category Bento Cards
        item(key = "quick_categories") {
            Row(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickCategoryCard(
                    title = "الأسرار",
                    subtitle = "${uiState.allGuides.count { it.category == GuideCategory.SECRETS }} سر",
                    icon = Icons.Rounded.AutoAwesome,
                    isSelected = uiState.activeCategoryFilter == GuideCategory.SECRETS,
                    onClick = { onCategoryFilterToggle(GuideCategory.SECRETS) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("filter_secrets_card")
                )
                QuickCategoryCard(
                    title = "الإصلاحات",
                    subtitle = "${uiState.allGuides.count { it.category == GuideCategory.FIXES }} حل",
                    icon = Icons.Rounded.Build,
                    isSelected = uiState.activeCategoryFilter == GuideCategory.FIXES,
                    onClick = { onCategoryFilterToggle(GuideCategory.FIXES) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("filter_fixes_card")
                )
                QuickCategoryCard(
                    title = "الاختصارات",
                    subtitle = "${uiState.allGuides.count { it.category == GuideCategory.SHORTCUTS }} اختصار",
                    icon = Icons.Rounded.Keyboard,
                    isSelected = uiState.activeCategoryFilter == GuideCategory.SHORTCUTS,
                    onClick = { onCategoryFilterToggle(GuideCategory.SHORTCUTS) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("filter_shortcuts_card")
                )
            }
        }

        // Empty Search State
        if (totalResults == 0) {
            item(key = "empty_search") {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = SurfaceDark,
                    border = BorderStroke(1.dp, HairlineBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = CrimsonBright,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = "لا توجد نتائج مطابقة للبحث",
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite
                        )
                        Text(
                            text = "جرّب البحث بكلمة مثل shutdown أو sfc أو صوت أو لقطة شاشة.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedSilver
                        )
                    }
                }
            }
        }

        // Section 1: أسرار ويندوز المخفية
        if (secrets.isNotEmpty()) {
            item(key = "header_secrets") {
                SectionHeaderRow(
                    title = GuideCategory.SECRETS.titleAr,
                    subtitle = GuideCategory.SECRETS.subtitleAr,
                    countBadge = "${secrets.size}",
                    icon = Icons.Rounded.AutoAwesome,
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .padding(top = 6.dp)
                )
            }
            items(secrets, key = { it.id }) { item ->
                GuideItemCard(
                    item = item,
                    onClick = { onGuideClick(item.id) },
                    onQuickCopy = onQuickCopy,
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        }

        // Section 2: إصلاح مشاكل ويندوز
        if (fixes.isNotEmpty()) {
            item(key = "header_fixes") {
                SectionHeaderRow(
                    title = GuideCategory.FIXES.titleAr,
                    subtitle = GuideCategory.FIXES.subtitleAr,
                    countBadge = "${fixes.size}",
                    icon = Icons.Rounded.Build,
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .padding(top = 8.dp)
                )
            }
            items(fixes, key = { it.id }) { item ->
                GuideItemCard(
                    item = item,
                    onClick = { onGuideClick(item.id) },
                    onQuickCopy = onQuickCopy,
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            }
        }

        // Section 3: اختصارات لوحة المفاتيح
        if (uiState.activeCategoryFilter == null || uiState.activeCategoryFilter == GuideCategory.SHORTCUTS) {
            item(key = "header_shortcuts") {
                Column(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeaderRow(
                        title = GuideCategory.SHORTCUTS.titleAr,
                        subtitle = GuideCategory.SHORTCUTS.subtitleAr,
                        countBadge = "${shortcuts.size}",
                        icon = Icons.Rounded.Keyboard
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ShortcutGroup.entries.forEach { group ->
                            val selected = uiState.activeShortcutGroup == group
                            Surface(
                                onClick = { onShortcutGroupSelect(group) },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("shortcut_filter_${group.name.lowercase()}"),
                                shape = RoundedCornerShape(50),
                                color = if (selected) CrimsonPrimary else SurfaceDark,
                                border = BorderStroke(
                                    1.dp,
                                    if (selected) CrimsonBright else HairlineBorder
                                )
                            ) {
                                Text(
                                    text = group.labelAr,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) PureWhite else MutedSilver,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (shortcuts.isNotEmpty()) {
                items(shortcuts, key = { it.id }) { item ->
                    GuideItemCard(
                        item = item,
                        onClick = { onGuideClick(item.id) },
                        onQuickCopy = onQuickCopy,
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }
        }

        // Diagnostics Promo Card (jumps straight to real Android hardware check)
        item(key = "diagnostics_cta") {
            AnimatedVisibility(visible = uiState.searchQuery.isBlank()) {
                Surface(
                    onClick = onOpenDiagnostics,
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                        .padding(top = 6.dp, bottom = 12.dp)
                        .testTag("home_diagnostics_cta"),
                    shape = RoundedCornerShape(20.dp),
                    color = CrimsonSoftContainer,
                    border = BorderStroke(1.dp, CrimsonBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(CrimsonPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PhoneAndroid,
                                contentDescription = null,
                                tint = PureWhite,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "فحص هاتف أندرويد",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PureWhite
                                )
                                StatusPillBadge(
                                    text = "Premium",
                                    textColor = PureWhite,
                                    backgroundColor = CrimsonPrimary,
                                    borderColor = CrimsonBright
                                )
                            }
                            Text(
                                text = "افحص الذاكرة (RAM)، التخزين، والبطارية بقراءات حقيقية مباشرة.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedSilver
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                            contentDescription = "فتح فحص الهاتف",
                            tint = CrimsonBright
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickCategoryCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.minimumInteractiveComponentSize(),
        shape = RoundedCornerShape(18.dp),
        color = if (isSelected) CrimsonSoftContainer else SurfaceDark,
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) CrimsonPrimary else HairlineBorder
        )
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (isSelected) CrimsonPrimary else SurfaceElevated),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isSelected) PureWhite else CrimsonBright,
                    modifier = Modifier.size(19.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = PureWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = if (isSelected) CrimsonBright else MutedSilver,
                maxLines = 1
            )
        }
    }
}
