package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.MainTab
import com.example.ui.MainUiState
import com.example.ui.MainViewModel
import com.example.ui.screens.DiagnosticsScreen
import com.example.ui.screens.GuideDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PremiumPaywallScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.CrimsonSoftContainer
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.MutedSilver
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.WindowsSecretsTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            WindowsSecretsTheme {
                WindowsSecretsApp()
            }
        }
    }
}

private enum class RootScreenKey { PAYWALL, DETAIL, TABS }

private fun MainTab.icons(): Pair<ImageVector, ImageVector> = when (this) {
    MainTab.HOME -> Icons.Rounded.Home to Icons.Outlined.Home
    MainTab.DIAGNOSTICS -> Icons.Rounded.PhoneAndroid to Icons.Outlined.PhoneAndroid
    MainTab.SETTINGS -> Icons.Rounded.Settings to Icons.Outlined.Settings
}

@Composable
private fun WindowsSecretsApp(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showCopiedSnackbar: (String) -> Unit = { copiedText ->
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar("تم النسخ إلى الحافظة: $copiedText")
        }
    }

    val screenKey = when {
        uiState.showPremiumPaywall -> RootScreenKey.PAYWALL
        uiState.selectedDetailItem != null -> RootScreenKey.DETAIL
        else -> RootScreenKey.TABS
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
    ) {
        val useRail = maxWidth >= 600.dp

        AnimatedContent(
            targetState = screenKey,
            transitionSpec = {
                when {
                    targetState == RootScreenKey.DETAIL -> {
                        (slideInHorizontally(tween(240)) { -it / 4 } + fadeIn(tween(220))) togetherWith
                            fadeOut(tween(160))
                    }
                    initialState == RootScreenKey.DETAIL && targetState == RootScreenKey.TABS -> {
                        fadeIn(tween(180)) togetherWith
                            (slideOutHorizontally(tween(220)) { -it / 4 } + fadeOut(tween(160)))
                    }
                    else -> fadeIn(tween(220)) togetherWith fadeOut(tween(180))
                }
            },
            label = "root_screen_transition"
        ) { target ->
            when (target) {
                RootScreenKey.PAYWALL -> {
                    Scaffold(
                        containerColor = Color.Transparent,
                        contentWindowInsets = WindowInsets.safeDrawing
                    ) { innerPadding ->
                        PremiumPaywallScreen(
                            selectedPlan = uiState.selectedPlan,
                            isPreviewMode = uiState.paywallOpenedAsPreview,
                            onSelectPlan = viewModel::selectPlan,
                            onSubscribeClick = viewModel::confirmMockSubscription,
                            onDismiss = viewModel::dismissPremiumPaywall,
                            onResetTrial = viewModel::resetTrialCounter,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }

                RootScreenKey.DETAIL -> {
                    val detailItem = uiState.selectedDetailItem
                    Scaffold(
                        containerColor = ObsidianBg,
                        contentWindowInsets = WindowInsets.safeDrawing,
                        snackbarHost = { SnackbarHost(snackbarHostState) }
                    ) { innerPadding ->
                        if (detailItem != null) {
                            GuideDetailScreen(
                                item = detailItem,
                                onBack = viewModel::closeGuideDetail,
                                onCopied = showCopiedSnackbar,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }

                RootScreenKey.TABS -> {
                    MainTabsScaffold(
                        uiState = uiState,
                        useRail = useRail,
                        snackbarHostState = snackbarHostState,
                        onSelectTab = viewModel::selectTab,
                        onGuideClick = viewModel::openGuideDetail,
                        onQuickCopy = showCopiedSnackbar,
                        onSearchQueryChange = viewModel::updateSearchQuery,
                        onCategoryFilterToggle = viewModel::toggleCategoryFilter,
                        onShortcutGroupSelect = viewModel::selectShortcutGroup,
                        onRefreshDiagnostics = viewModel::refreshDiagnostics,
                        onOpenPremiumPreview = viewModel::openPremiumPreview,
                        onSimulateExpired = viewModel::simulateTrialExpired,
                        onResetTrial = viewModel::resetTrialCounter,
                        onCancelMockPremium = viewModel::cancelMockSubscription
                    )
                }
            }
        }
    }
}

@Composable
private fun MainTabsScaffold(
    uiState: MainUiState,
    useRail: Boolean,
    snackbarHostState: SnackbarHostState,
    onSelectTab: (MainTab) -> Unit,
    onGuideClick: (String) -> Unit,
    onQuickCopy: (String) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onCategoryFilterToggle: (com.example.model.GuideCategory?) -> Unit,
    onShortcutGroupSelect: (com.example.model.ShortcutGroup) -> Unit,
    onRefreshDiagnostics: () -> Unit,
    onOpenPremiumPreview: () -> Unit,
    onSimulateExpired: () -> Unit,
    onResetTrial: () -> Unit,
    onCancelMockPremium: () -> Unit
) {
    Scaffold(
        containerColor = ObsidianBg,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (!useRail) {
                Box {
                    HorizontalDivider(color = HairlineBorder)
                    NavigationBar(
                        containerColor = SurfaceDark,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = uiState.currentTab == tab
                            val (filledIcon, outlinedIcon) = tab.icons()
                            NavigationBarItem(
                                selected = selected,
                                onClick = { onSelectTab(tab) },
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}"),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) filledIcon else outlinedIcon,
                                        contentDescription = tab.labelAr
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.labelAr,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = CrimsonBright,
                                    selectedTextColor = PureWhite,
                                    unselectedIconColor = MutedSilver,
                                    unselectedTextColor = MutedSilver,
                                    indicatorColor = CrimsonSoftContainer
                                )
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (useRail) {
                NavigationRail(
                    containerColor = SurfaceDark,
                    modifier = Modifier
                        .fillMaxHeight()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    MainTab.entries.forEach { tab ->
                        val selected = uiState.currentTab == tab
                        val (filledIcon, outlinedIcon) = tab.icons()
                        NavigationRailItem(
                            selected = selected,
                            onClick = { onSelectTab(tab) },
                            modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}"),
                            icon = {
                                Icon(
                                    imageVector = if (selected) filledIcon else outlinedIcon,
                                    contentDescription = tab.labelAr
                                )
                            },
                            label = {
                                Text(
                                    text = tab.labelAr,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = CrimsonPrimary,
                                selectedTextColor = PureWhite,
                                unselectedIconColor = MutedSilver,
                                unselectedTextColor = MutedSilver,
                                indicatorColor = CrimsonSoftContainer
                            )
                        )
                    }
                }
                VerticalDivider(color = HairlineBorder)
            }

            AnimatedContent(
                targetState = uiState.currentTab,
                transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(140)) },
                modifier = Modifier.weight(1f),
                label = "tab_content_transition"
            ) { currentTab ->
                when (currentTab) {
                    MainTab.HOME -> {
                        HomeScreen(
                            uiState = uiState,
                            onGuideClick = onGuideClick,
                            onQuickCopy = onQuickCopy,
                            onSearchQueryChange = onSearchQueryChange,
                            onCategoryFilterToggle = onCategoryFilterToggle,
                            onShortcutGroupSelect = onShortcutGroupSelect,
                            onOpenDiagnostics = { onSelectTab(MainTab.DIAGNOSTICS) },
                            onOpenPremiumPreview = onOpenPremiumPreview
                        )
                    }
                    MainTab.DIAGNOSTICS -> {
                        DiagnosticsScreen(
                            diagnostics = uiState.diagnostics,
                            isRefreshing = uiState.isRefreshingDiagnostics,
                            hasFullAccess = uiState.trialStatus.hasFullAccess,
                            onRefresh = onRefreshDiagnostics,
                            onOpenPremium = onOpenPremiumPreview
                        )
                    }
                    MainTab.SETTINGS -> {
                        SettingsScreen(
                            trialStatus = uiState.trialStatus,
                            bannerMessage = uiState.lastMockActivatedBanner,
                            onPreviewPremiumClick = onOpenPremiumPreview,
                            onSimulateExpiredClick = onSimulateExpired,
                            onResetTrialClick = onResetTrial,
                            onCancelMockPremiumClick = onCancelMockPremium
                        )
                    }
                }
            }
        }
    }
}
