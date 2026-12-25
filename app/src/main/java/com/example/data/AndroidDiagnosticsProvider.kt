package com.example.data

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import android.os.Environment
import android.os.StatFs
import com.example.model.BatteryDiagnostics
import com.example.model.HealthStatus
import com.example.model.PhoneDiagnosticsState
import com.example.model.RamDiagnostics
import com.example.model.StorageDiagnostics

class AndroidDiagnosticsProvider(private val context: Context) {

    fun collectSnapshot(): PhoneDiagnosticsState {
        val manufacturer = Build.MANUFACTURER.replaceFirstChar { it.uppercase() }
        val model = Build.MODEL
        val deviceName = if (model.startsWith(manufacturer, ignoreCase = true)) {
            model
        } else {
            "$manufacturer $model"
        }

        return PhoneDiagnosticsState(
            deviceName = deviceName,
            androidVersion = "Android ${Build.VERSION.RELEASE}",
            ram = readRamInfo(),
            storage = readStorageInfo(),
            battery = readBatteryInfo(),
            lastUpdatedMs = System.currentTimeMillis()
        )
    }

    private fun readRamInfo(): RamDiagnostics {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memoryInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memoryInfo)

        val total = memoryInfo.totalMem.coerceAtLeast(1L)
        val available = memoryInfo.availMem.coerceIn(0L, total)
        val used = (total - available).coerceAtLeast(0L)
        val usedPercent = ((used.toFloat() / total.toFloat()) * 100f).coerceIn(0f, 100f)

        val (status, advice) = when {
            memoryInfo.lowMemory || usedPercent >= 88f ->
                HealthStatus.CRITICAL to "الذاكرة تحت ضغط مرتفع. يُنصح بإغلاق التطبيقات الثقيلة في الخلفية فوراً."
            usedPercent >= 75f ->
                HealthStatus.WARNING to "الاستهلاك مرتفع قليلاً. إغلاق التطبيقات غير المستخدمة سيزيد سرعة الاستجابة."
            usedPercent >= 50f ->
                HealthStatus.GOOD to "حالة الذاكرة متوازنة وجيدة للتنقل اليومي بين التطبيقات."
            else ->
                HealthStatus.EXCELLENT to "لديك مساحة ذاكرة عشوائية وفيرة وأداء سلس جداً."
        }

        return RamDiagnostics(
            totalBytes = total,
            availableBytes = available,
            usedBytes = used,
            usedPercent = usedPercent,
            isLowMemory = memoryInfo.lowMemory,
            status = status,
            adviceAr = advice
        )
    }

    private fun readStorageInfo(): StorageDiagnostics {
        val statFs = StatFs(Environment.getDataDirectory().path)
        val total = statFs.totalBytes.coerceAtLeast(1L)
        val free = statFs.availableBytes.coerceIn(0L, total)
        val used = (total - free).coerceAtLeast(0L)
        val usedPercent = ((used.toFloat() / total.toFloat()) * 100f).coerceIn(0f, 100f)

        val (status, advice) = when {
            usedPercent >= 92f ->
                HealthStatus.CRITICAL to "المساحة ممتلئة تقريباً وقد يتباطأ النظام وتتعثر التحديثات. حرّر بعض الملفات."
            usedPercent >= 80f ->
                HealthStatus.WARNING to "المساحة الفارغة بدأت تنخفض. راجع مقاطع الفيديو والملفات المحملة الكبيرة."
            usedPercent >= 55f ->
                HealthStatus.GOOD to "مساحة التخزين جيدّة، ولا يزال لديك متسع مناسب للتطبيقات والصور."
            else ->
                HealthStatus.EXCELLENT to "مساحة التخزين ممتازة وواسعة جداً."
        }

        return StorageDiagnostics(
            totalBytes = total,
            freeBytes = free,
            usedBytes = used,
            usedPercent = usedPercent,
            status = status,
            adviceAr = advice
        )
    }

    private fun readBatteryInfo(): BatteryDiagnostics {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val levelRaw = intent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scaleRaw = intent?.getIntExtra(BatteryManager.EXTRA_SCALE, 100) ?: 100
        val levelPercent = if (levelRaw >= 0 && scaleRaw > 0) {
            ((levelRaw.toFloat() / scaleRaw.toFloat()) * 100f).toInt().coerceIn(0, 100)
        } else {
            val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
            bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY).coerceIn(0, 100)
        }

        val statusCode = intent?.getIntExtra(BatteryManager.EXTRA_STATUS, BatteryManager.BATTERY_STATUS_UNKNOWN)
            ?: BatteryManager.BATTERY_STATUS_UNKNOWN
        val isCharging = statusCode == BatteryManager.BATTERY_STATUS_CHARGING ||
            statusCode == BatteryManager.BATTERY_STATUS_FULL

        val statusLabel = when (statusCode) {
            BatteryManager.BATTERY_STATUS_CHARGING -> "يشحن الآن"
            BatteryManager.BATTERY_STATUS_FULL -> "مكتمل الشحن"
            BatteryManager.BATTERY_STATUS_DISCHARGING -> "يعمل على البطارية"
            BatteryManager.BATTERY_STATUS_NOT_CHARGING -> "متصل بدون شحن"
            else -> "غير معروفة"
        }

        val pluggedCode = intent?.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0) ?: 0
        val chargingSource = when (pluggedCode) {
            BatteryManager.BATTERY_PLUGGED_AC -> "شاحن جداري (AC)"
            BatteryManager.BATTERY_PLUGGED_USB -> "منفذ USB"
            BatteryManager.BATTERY_PLUGGED_WIRELESS -> "شحن لاسلكي"
            else -> "غير متصل بشاحن"
        }

        val tempTenths = intent?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) ?: 0
        val tempC = tempTenths / 10f

        val healthCode = intent?.getIntExtra(BatteryManager.EXTRA_HEALTH, BatteryManager.BATTERY_HEALTH_UNKNOWN)
            ?: BatteryManager.BATTERY_HEALTH_UNKNOWN
        val healthLabel = when (healthCode) {
            BatteryManager.BATTERY_HEALTH_GOOD -> "سليمة وجيدة"
            BatteryManager.BATTERY_HEALTH_OVERHEAT -> "حرارة مرتفعة"
            BatteryManager.BATTERY_HEALTH_DEAD -> "تحتاج استبدال"
            BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE -> "جهد كهربائي مرتفع"
            BatteryManager.BATTERY_HEALTH_COLD -> "باردة جداً"
            BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE -> "خلل غير محدد"
            else -> "غير متاحة"
        }

        val voltageMv = intent?.getIntExtra(BatteryManager.EXTRA_VOLTAGE, 0) ?: 0
        val tech = intent?.getStringExtra(BatteryManager.EXTRA_TECHNOLOGY).orEmpty().ifBlank { "Li-ion" }

        val (overallHealth, advice) = when {
            healthCode == BatteryManager.BATTERY_HEALTH_OVERHEAT || tempC >= 43f ->
                HealthStatus.CRITICAL to "درجة حرارة البطارية مرتفعة. أوقف الاستخدام الثقيل وأزل الغطاء حتى تبرد."
            healthCode == BatteryManager.BATTERY_HEALTH_DEAD ||
                healthCode == BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE ||
                healthCode == BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE ->
                HealthStatus.CRITICAL to "يُظهر النظام تنبيهاً في صحة البطارية. يُنصح بفحصها في مركز صيانة معتمد."
            tempC >= 38f || (levelPercent <= 20 && !isCharging) ->
                HealthStatus.WARNING to if (tempC >= 38f) {
                    "حرارة البطارية دافئة نسبياً. تجنب الشحن السريع أثناء الألعاب."
                } else {
                    "مستوى الشحن منخفض. يُفضّل توصيل الشاحن للحفاظ على عمر البطارية."
                }
            levelPercent >= 50 && healthCode == BatteryManager.BATTERY_HEALTH_GOOD ->
                HealthStatus.EXCELLENT to "صحة البطارية وحرارتها في أفضل حالة تشغيل."
            else ->
                HealthStatus.GOOD to "حالة البطارية مستقرة وطبيعية للاستخدام اليومي."
        }

        return BatteryDiagnostics(
            levelPercent = levelPercent,
            statusLabelAr = statusLabel,
            chargingSourceAr = chargingSource,
            temperatureCelsius = tempC,
            healthLabelAr = healthLabel,
            voltageMv = voltageMv,
            technology = tech,
            isCharging = isCharging,
            healthStatus = overallHealth,
            adviceAr = advice
        )
    }
}
