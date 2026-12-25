package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AndroidDiagnosticsProvider
import com.example.data.TrialPreferences
import com.example.data.WindowsGuidesRepository
import com.example.model.GuideCategory
import com.example.model.GuideItem
import com.example.model.MainTab
import com.example.model.PhoneDiagnosticsState
import com.example.model.ShortcutGroup
import com.example.model.SubscriptionPlan
import com.example.model.TrialStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class MainUiState(
    val currentTab: MainTab = MainTab.HOME,
    val selectedDetailItemId: String? = null,
    val showPremiumPaywall: Boolean = false,
    val paywallOpenedAsPreview: Boolean = false,
    val selectedPlan: SubscriptionPlan = SubscriptionPlan.ANNUAL,
    val searchQuery: String = "",
    val activeCategoryFilter: GuideCategory? = null,
    val activeShortcutGroup: ShortcutGroup = ShortcutGroup.ALL,
    val allGuides: List<GuideItem> = WindowsGuidesRepository.allGuides,
    val diagnostics: PhoneDiagnosticsState = PhoneDiagnosticsState(),
    val isRefreshingDiagnostics: Boolean = false,
    val trialStatus: TrialStatus,
    val lastMockActivatedBanner: String? = null
) {
    val selectedDetailItem: GuideItem?
        get() = selectedDetailItemId?.let { id -> allGuides.firstOrNull { it.id == id } }

    val filteredSecrets: List<GuideItem>
        get() = allGuides.filter { item ->
            item.category == GuideCategory.SECRETS &&
                (activeCategoryFilter == null || activeCategoryFilter == GuideCategory.SECRETS) &&
                matchesQuery(item, searchQuery)
        }

    val filteredFixes: List<GuideItem>
        get() = allGuides.filter { item ->
            item.category == GuideCategory.FIXES &&
                (activeCategoryFilter == null || activeCategoryFilter == GuideCategory.FIXES) &&
                matchesQuery(item, searchQuery)
        }

    val filteredShortcuts: List<GuideItem>
        get() = allGuides.filter { item ->
            item.category == GuideCategory.SHORTCUTS &&
                (activeCategoryFilter == null || activeCategoryFilter == GuideCategory.SHORTCUTS) &&
                (activeShortcutGroup == ShortcutGroup.ALL || item.shortcutGroup == activeShortcutGroup) &&
                matchesQuery(item, searchQuery)
        }

    private fun matchesQuery(item: GuideItem, query: String): Boolean {
        val q = query.trim()
        if (q.isEmpty()) return true
        return item.title.contains(q, ignoreCase = true) ||
            item.shortSummary.contains(q, ignoreCase = true) ||
            item.commandOrShortcut.contains(q, ignoreCase = true) ||
            item.category.titleAr.contains(q, ignoreCase = true) ||
            (item.shortcutGroup?.labelAr?.contains(q, ignoreCase = true) == true)
    }
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val trialPreferences = TrialPreferences(application)
    private val diagnosticsProvider = AndroidDiagnosticsProvider(application)

    private val initialTrial = trialPreferences.getTrialStatus()

    private val _uiState = MutableStateFlow(
        MainUiState(
            trialStatus = initialTrial,
            showPremiumPaywall = initialTrial.isTrialExpired && !initialTrial.isMockPremiumActive,
            paywallOpenedAsPreview = false
        )
    )
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        refreshDiagnostics()
        startTrialCountdownTicker()
    }

    private fun startTrialCountdownTicker() {
        viewModelScope.launch {
            while (true) {
                delay(60_000L)
                val updated = trialPreferences.getTrialStatus()
                _uiState.update { state ->
                    val shouldAutoShowPaywall = updated.isTrialExpired &&
                        !updated.isMockPremiumActive &&
                        !state.showPremiumPaywall
                    state.copy(
                        trialStatus = updated,
                        showPremiumPaywall = state.showPremiumPaywall || shouldAutoShowPaywall
                    )
                }
            }
        }
    }

    fun selectTab(tab: MainTab) {
        _uiState.update {
            it.copy(
                currentTab = tab,
                selectedDetailItemId = null,
                lastMockActivatedBanner = null
            )
        }
        if (tab == MainTab.DIAGNOSTICS) {
            refreshDiagnostics()
        }
    }

    fun openGuideDetail(itemId: String) {
        _uiState.update { it.copy(selectedDetailItemId = itemId) }
    }

    fun closeGuideDetail() {
        _uiState.update { it.copy(selectedDetailItemId = null) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun toggleCategoryFilter(category: GuideCategory?) {
        _uiState.update { state ->
            val next = if (state.activeCategoryFilter == category) null else category
            state.copy(activeCategoryFilter = next)
        }
    }

    fun selectShortcutGroup(group: ShortcutGroup) {
        _uiState.update { it.copy(activeShortcutGroup = group) }
    }

    fun openPremiumPreview() {
        _uiState.update {
            it.copy(
                showPremiumPaywall = true,
                paywallOpenedAsPreview = true,
                lastMockActivatedBanner = null
            )
        }
    }

    fun dismissPremiumPaywall() {
        _uiState.update {
            it.copy(
                showPremiumPaywall = false,
                paywallOpenedAsPreview = false
            )
        }
    }

    fun selectPlan(plan: SubscriptionPlan) {
        _uiState.update { it.copy(selectedPlan = plan) }
    }

    fun confirmMockSubscription() {
        val chosenPlan = _uiState.value.selectedPlan
        val updated = trialPreferences.activateMockPremium(chosenPlan)
        _uiState.update {
            it.copy(
                trialStatus = updated,
                showPremiumPaywall = false,
                paywallOpenedAsPreview = false,
                lastMockActivatedBanner = "تم تفعيل ${chosenPlan.titleAr} (${chosenPlan.priceDisplay}) كمحاكاة داخل الواجهة بدون خصم حقيقي."
            )
        }
    }

    fun resetTrialCounter() {
        val updated = trialPreferences.resetTrial()
        _uiState.update {
            it.copy(
                trialStatus = updated,
                showPremiumPaywall = false,
                paywallOpenedAsPreview = false,
                lastMockActivatedBanner = "تمت إعادة ضبط عداد التجربة المجانية إلى 48 ساعة كاملة."
            )
        }
    }

    fun cancelMockSubscription() {
        val updated = trialPreferences.cancelMockPremium()
        _uiState.update {
            it.copy(
                trialStatus = updated,
                lastMockActivatedBanner = "تم إلغاء الاشتراك التجريبي (Mock Billing)."
            )
        }
    }

    fun simulateTrialExpired() {
        val updated = trialPreferences.expireTrialForPreview()
        _uiState.update {
            it.copy(
                trialStatus = updated,
                showPremiumPaywall = true,
                paywallOpenedAsPreview = false,
                lastMockActivatedBanner = null
            )
        }
    }

    fun dismissBanner() {
        _uiState.update { it.copy(lastMockActivatedBanner = null) }
    }

    fun refreshDiagnostics() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshingDiagnostics = true) }
            val snapshot = withContext(Dispatchers.Default) {
                diagnosticsProvider.collectSnapshot()
            }
            delay(250L)
            _uiState.update {
                it.copy(
                    diagnostics = snapshot,
                    isRefreshingDiagnostics = false
                )
            }
        }
    }
}
