package com.example.model

enum class GuideCategory(val titleAr: String, val subtitleAr: String) {
    SECRETS("أسرار ويندوز المخفية", "حيل وأدوات ذكية لتوفير الوقت"),
    FIXES("إصلاح مشاكل ويندوز", "حلول سريعة للأعطال والأوامر"),
    SHORTCUTS("اختصارات لوحة المفاتيح", "تحكم أسرع في النظام والبرامج")
}

enum class ShortcutGroup(val labelAr: String) {
    ALL("الكل"),
    SYSTEM("النظام"),
    WINDOWS("النوافذ"),
    BROWSER("المتصفح"),
    CAPTURE("التصوير")
}

enum class MainTab(val labelAr: String) {
    HOME("الرئيسية"),
    DIAGNOSTICS("فحص الهاتف"),
    SETTINGS("الإعدادات")
}

enum class SubscriptionPlan(
    val titleAr: String,
    val priceDisplay: String,
    val periodAr: String,
    val noteAr: String,
    val isBestValue: Boolean
) {
    ANNUAL(
        titleAr = "الخطة السنوية",
        priceDisplay = "16$",
        periodAr = "/ سنوياً",
        noteAr = "يعادل 1.33$ شهرياً — وفر 33%",
        isBestValue = true
    ),
    MONTHLY(
        titleAr = "الخطة الشهرية",
        priceDisplay = "2$",
        periodAr = "/ شهرياً",
        noteAr = "مرونة كاملة وإلغاء في أي وقت",
        isBestValue = false
    )
}

enum class GuideIconType {
    POWER,
    ROCKET,
    BROOM,
    SPEED,
    CLIPBOARD,
    SETTINGS_STAR,
    HEAL,
    STORAGE,
    AUDIO,
    DISPLAY,
    NETWORK,
    SHIELD,
    LOCK,
    TERMINAL,
    WINDOW,
    BROWSER,
    SCREENSHOT,
    RECORD
}

data class GuideItem(
    val id: String,
    val title: String,
    val shortSummary: String,
    val description: String,
    val category: GuideCategory,
    val shortcutGroup: ShortcutGroup? = null,
    val commandOrShortcut: String,
    val commandHint: String,
    val steps: List<String>,
    val safetyNote: String,
    val badge: String? = null,
    val difficultyLabel: String = "سهل",
    val iconType: GuideIconType = GuideIconType.TERMINAL
)

enum class HealthStatus(val labelAr: String) {
    EXCELLENT("ممتاز"),
    GOOD("جيد"),
    WARNING("يحتاج انتباه"),
    CRITICAL("ضغط مرتفع")
}

data class RamDiagnostics(
    val totalBytes: Long,
    val availableBytes: Long,
    val usedBytes: Long,
    val usedPercent: Float,
    val isLowMemory: Boolean,
    val status: HealthStatus,
    val adviceAr: String
)

data class StorageDiagnostics(
    val totalBytes: Long,
    val freeBytes: Long,
    val usedBytes: Long,
    val usedPercent: Float,
    val status: HealthStatus,
    val adviceAr: String
)

data class BatteryDiagnostics(
    val levelPercent: Int,
    val statusLabelAr: String,
    val chargingSourceAr: String,
    val temperatureCelsius: Float,
    val healthLabelAr: String,
    val voltageMv: Int,
    val technology: String,
    val isCharging: Boolean,
    val healthStatus: HealthStatus,
    val adviceAr: String
)

data class PhoneDiagnosticsState(
    val deviceName: String = "",
    val androidVersion: String = "",
    val ram: RamDiagnostics? = null,
    val storage: StorageDiagnostics? = null,
    val battery: BatteryDiagnostics? = null,
    val lastUpdatedMs: Long = 0L
)

data class TrialStatus(
    val firstLaunchTimeMs: Long,
    val elapsedMs: Long,
    val remainingMs: Long,
    val isTrialExpired: Boolean,
    val isMockPremiumActive: Boolean,
    val activePlan: SubscriptionPlan?
) {
    val hasFullAccess: Boolean
        get() = !isTrialExpired || isMockPremiumActive

    val progressFraction: Float
        get() {
            val total = TRIAL_DURATION_MS.toFloat()
            return (elapsedMs.toFloat() / total).coerceIn(0f, 1f)
        }

    companion object {
        const val TRIAL_DURATION_MS: Long = 48L * 60L * 60L * 1000L
    }
}
