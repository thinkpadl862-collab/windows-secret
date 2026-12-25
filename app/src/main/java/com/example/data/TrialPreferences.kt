package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.SubscriptionPlan
import com.example.model.TrialStatus

class TrialPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    init {
        if (!prefs.contains(KEY_FIRST_LAUNCH_MS)) {
            prefs.edit().putLong(KEY_FIRST_LAUNCH_MS, System.currentTimeMillis()).apply()
        }
    }

    fun getTrialStatus(nowMs: Long = System.currentTimeMillis()): TrialStatus {
        val firstLaunch = prefs.getLong(KEY_FIRST_LAUNCH_MS, nowMs)
        val elapsed = (nowMs - firstLaunch).coerceAtLeast(0L)
        val remaining = (TrialStatus.TRIAL_DURATION_MS - elapsed).coerceAtLeast(0L)
        val isMockActive = prefs.getBoolean(KEY_MOCK_PREMIUM_ACTIVE, false)
        val planName = prefs.getString(KEY_SELECTED_PLAN, null)
        val activePlan = planName?.let {
            runCatching { SubscriptionPlan.valueOf(it) }.getOrNull()
        }
        return TrialStatus(
            firstLaunchTimeMs = firstLaunch,
            elapsedMs = elapsed,
            remainingMs = remaining,
            isTrialExpired = elapsed >= TrialStatus.TRIAL_DURATION_MS,
            isMockPremiumActive = isMockActive,
            activePlan = if (isMockActive) activePlan else null
        )
    }

    fun activateMockPremium(plan: SubscriptionPlan): TrialStatus {
        prefs.edit()
            .putBoolean(KEY_MOCK_PREMIUM_ACTIVE, true)
            .putString(KEY_SELECTED_PLAN, plan.name)
            .apply()
        return getTrialStatus()
    }

    fun cancelMockPremium(): TrialStatus {
        prefs.edit()
            .putBoolean(KEY_MOCK_PREMIUM_ACTIVE, false)
            .remove(KEY_SELECTED_PLAN)
            .apply()
        return getTrialStatus()
    }

    fun resetTrial(): TrialStatus {
        prefs.edit()
            .putLong(KEY_FIRST_LAUNCH_MS, System.currentTimeMillis())
            .putBoolean(KEY_MOCK_PREMIUM_ACTIVE, false)
            .remove(KEY_SELECTED_PLAN)
            .apply()
        return getTrialStatus()
    }

    fun expireTrialForPreview(): TrialStatus {
        val expiredStart = System.currentTimeMillis() - TrialStatus.TRIAL_DURATION_MS - 60_000L
        prefs.edit()
            .putLong(KEY_FIRST_LAUNCH_MS, expiredStart)
            .putBoolean(KEY_MOCK_PREMIUM_ACTIVE, false)
            .remove(KEY_SELECTED_PLAN)
            .apply()
        return getTrialStatus()
    }

    companion object {
        private const val PREFS_NAME = "windows_secrets_prefs"
        private const val KEY_FIRST_LAUNCH_MS = "first_launch_time_ms"
        private const val KEY_MOCK_PREMIUM_ACTIVE = "is_mock_premium_active"
        private const val KEY_SELECTED_PLAN = "selected_mock_plan"
    }
}
