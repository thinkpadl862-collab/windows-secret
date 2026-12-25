package com.example.ui.screens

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
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PhoneIphone
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.BatteryDiagnostics
import com.example.model.HealthStatus
import com.example.model.PhoneDiagnosticsState
import com.example.model.RamDiagnostics
import com.example.model.StorageDiagnostics
import com.example.ui.components.ArcGauge
import com.example.ui.components.MetricChipRow
import com.example.ui.components.StatusPillBadge
import com.example.ui.components.colors
import com.example.ui.components.formatBytesGb
import com.example.ui.theme.CrimsonBorder
import com.example.ui.theme.CrimsonBright
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.CrimsonSoftContainer
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoBlueBg
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MutedSilver
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DiagnosticsScreen(
    diagnostics: PhoneDiagnosticsState,
    isRefreshing: Boolean,
    hasFullAccess: Boolean,
    onRefresh: () -> Unit,
    onOpenPremium: () -> Unit,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_diagnostics_banner)
    } else {
        null
    }

    val updatedText = if (diagnostics.lastUpdatedMs > 0L) {
        val formatter = SimpleDateFormat("HH:mm:ss", Locale.US)
        "آخر تحديث: ${formatter.format(Date(diagnostics.lastUpdatedMs))}"
    } else {
        "جارٍ قراءة بيانات العتاد…"
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Banner Header
        item(key = "diag_banner") {
            Box(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, CrimsonBorder.copy(alpha = 0.7f), RoundedCornerShape(24.dp))
            ) {
                AsyncImage(
                    model = R.drawable.img_diagnostics_banner,
                    contentDescription = stringResource(R.string.cd_diagnostics_banner),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0x280C0C0E),
                                    Color(0xB80C0C0E),
                                    Color(0xEE0C0C0E)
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
                        StatusPillBadge(
                            text = "ميزة Premium • بيانات حقيقية",
                            textColor = CrimsonBright,
                            backgroundColor = CrimsonSoftContainer,
                            borderColor = CrimsonBorder
                        )
                        if (hasFullAccess) {
                            Surface(
                                onClick = onRefresh,
                                enabled = !isRefreshing,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("refresh_diagnostics_button"),
                                shape = RoundedCornerShape(50),
                                color = SurfaceElevated,
                                border = BorderStroke(1.dp, HairlineBorder)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (isRefreshing) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(14.dp),
                                            strokeWidth = 2.dp,
                                            color = CrimsonBright
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Rounded.Refresh,
                                            contentDescription = "تحديث الفحص",
                                            tint = PureWhite,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                    Text(
                                        text = "تحديث",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = PureWhite
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = stringResource(R.string.diag_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = PureWhite
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Text(
                                text = "${diagnostics.deviceName.ifBlank { "Android Device" }} • ${diagnostics.androidVersion}",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelMedium,
                                color = PureWhite.copy(alpha = 0.9f)
                            )
                        }
                    }
                    Text(
                        text = updatedText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedSilver
                    )
                }
            }
        }

        // iPhone Clarification Notice (Always visible!)
        item(key = "iphone_notice") {
            Surface(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = InfoBlueBg,
                border = BorderStroke(1.dp, InfoBlue.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(InfoBlue.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PhoneIphone,
                            contentDescription = "ملاحظة أجهزة iPhone",
                            tint = InfoBlue,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.diag_ios_notice_title),
                            style = MaterialTheme.typography.titleSmall,
                            color = InfoBlue
                        )
                        Text(
                            text = stringResource(R.string.diag_ios_notice_body),
                            style = MaterialTheme.typography.bodySmall,
                            color = PureWhite.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        // Locked Gate if trial expired without mock subscription
        if (!hasFullAccess) {
            item(key = "premium_lock_card") {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = SurfaceDark,
                    border = BorderStroke(1.dp, CrimsonBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(CrimsonSoftContainer)
                                .border(1.dp, CrimsonPrimary, RoundedCornerShape(18.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = CrimsonBright,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Text(
                            text = "فحص الهاتف متاح ضمن خطة Premium",
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite
                        )
                        Text(
                            text = "انتهت فترة التجربة المجانية (48 ساعة). فعّل خطة Premium التجريبية لعرض قراءات الذاكرة والتخزين والبطارية الحقيقية.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedSilver
                        )
                        Button(
                            onClick = onOpenPremium,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("diag_unlock_premium_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CrimsonPrimary,
                                contentColor = PureWhite
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WorkspacePremium,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(
                                text = "عرض خطط Premium",
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                    }
                }
            }
        } else {
            // RAM Card
            diagnostics.ram?.let { ram ->
                item(key = "ram_card") {
                    RamDiagnosticsCard(
                        ram = ram,
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }

            // Storage Card
            diagnostics.storage?.let { storage ->
                item(key = "storage_card") {
                    StorageDiagnosticsCard(
                        storage = storage,
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }

            // Battery Card
            diagnostics.battery?.let { battery ->
                item(key = "battery_card") {
                    BatteryDiagnosticsCard(
                        battery = battery,
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(10.dp)) }
        }
    }
}

@Composable
private fun RamDiagnosticsCard(
    ram: RamDiagnostics,
    modifier: Modifier = Modifier
) {
    DiagnosticCardShell(
        title = "الذاكرة العشوائية (RAM)",
        subtitle = "قراءة مباشرة عبر ActivityManager",
        icon = Icons.Rounded.Memory,
        status = ram.status,
        percent = ram.usedPercent,
        gaugeValue = "${ram.usedPercent.toInt()}%",
        gaugeLabel = "مستخدمة",
        advice = ram.adviceAr,
        modifier = modifier
    ) {
        MetricChipRow(label = "السعة الإجمالية", value = formatBytesGb(ram.totalBytes))
        MetricChipRow(label = "المستخدمة حالياً", value = formatBytesGb(ram.usedBytes))
        MetricChipRow(label = "المتاحة الآن", value = formatBytesGb(ram.availableBytes))
        MetricChipRow(
            label = "تنبيه الذاكرة المنخفضة",
            value = if (ram.isLowMemory) "نعم (ضغط مرتفع)" else "لا (مستقرة)",
            valueLtr = false
        )
    }
}

@Composable
private fun StorageDiagnosticsCard(
    storage: StorageDiagnostics,
    modifier: Modifier = Modifier
) {
    DiagnosticCardShell(
        title = "مساحة التخزين (Storage)",
        subtitle = "قراءة مباشرة عبر StatFs",
        icon = Icons.Rounded.Storage,
        status = storage.status,
        percent = storage.usedPercent,
        gaugeValue = "${storage.usedPercent.toInt()}%",
        gaugeLabel = "ممتلئ",
        advice = storage.adviceAr,
        modifier = modifier
    ) {
        MetricChipRow(label = "السعة الكلية", value = formatBytesGb(storage.totalBytes))
        MetricChipRow(label = "المستخدمة", value = formatBytesGb(storage.usedBytes))
        MetricChipRow(label = "الفارغة المتاحة", value = formatBytesGb(storage.freeBytes))
    }
}

@Composable
private fun BatteryDiagnosticsCard(
    battery: BatteryDiagnostics,
    modifier: Modifier = Modifier
) {
    DiagnosticCardShell(
        title = "البطارية (Battery)",
        subtitle = "قراءة مباشرة عبر BatteryManager",
        icon = Icons.Rounded.BatteryChargingFull,
        status = battery.healthStatus,
        percent = battery.levelPercent.toFloat(),
        gaugeValue = "${battery.levelPercent}%",
        gaugeLabel = if (battery.isCharging) "يشحن" else "الشحن",
        advice = battery.adviceAr,
        modifier = modifier
    ) {
        MetricChipRow(label = "حالة الشحن", value = battery.statusLabelAr, valueLtr = false)
        MetricChipRow(label = "مصدر الطاقة", value = battery.chargingSourceAr, valueLtr = false)
        MetricChipRow(
            label = "درجة الحرارة",
            value = String.format(Locale.US, "%.1f °C", battery.temperatureCelsius)
        )
        MetricChipRow(label = "حالة الصحة", value = battery.healthLabelAr, valueLtr = false)
        if (battery.voltageMv > 0) {
            MetricChipRow(label = "الجهد الكهربائي", value = "${battery.voltageMv} mV")
        }
        MetricChipRow(label = "التقنية", value = battery.technology)
    }
}

@Composable
private fun DiagnosticCardShell(
    title: String,
    subtitle: String,
    icon: ImageVector,
    status: HealthStatus,
    percent: Float,
    gaugeValue: String,
    gaugeLabel: String,
    advice: String,
    modifier: Modifier = Modifier,
    metricsContent: @Composable () -> Unit
) {
    val (statusFg, statusBg) = status.colors()

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = SurfaceDark,
        border = BorderStroke(1.dp, HairlineBorder)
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
                        .size(42.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .background(CrimsonSoftContainer)
                        .border(1.dp, CrimsonBorder, RoundedCornerShape(13.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = CrimsonBright,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = PureWhite
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedSilver
                    )
                }
                StatusPillBadge(
                    text = status.labelAr,
                    textColor = statusFg,
                    backgroundColor = statusBg
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ArcGauge(
                    percent = percent,
                    accentColor = statusFg,
                    centerValue = gaugeValue,
                    centerLabel = gaugeLabel
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    metricsContent()
                }
            }

            HorizontalDivider(color = HairlineBorder)

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Info,
                    contentDescription = null,
                    tint = statusFg,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp)
                )
                Text(
                    text = advice,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = MutedSilver
                )
            }
        }
    }
}
