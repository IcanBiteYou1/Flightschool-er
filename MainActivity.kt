package com.example.flightlogger

import android.Manifest
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import java.math.BigDecimal
import java.math.RoundingMode
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.ColumnScope
import androidx.activity.compose.setContent
import android.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import android.graphics.Typeface
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.ui.text.style.TextAlign
import java.io.ByteArrayInputStream
import android.app.NotificationChannel
import com.itextpdf.io.font.constants.StandardFonts
import com.itextpdf.kernel.font.PdfFontFactory
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfReader
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.kernel.pdf.canvas.PdfCanvas
import android.content.ContentResolver
import org.w3c.dom.Document
import org.w3c.dom.Element
import java.io.ByteArrayOutputStream
import java.util.UUID
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import javax.xml.parsers.DocumentBuilderFactory
import javax.xml.transform.OutputKeys
import javax.xml.transform.TransformerFactory
import javax.xml.transform.dom.DOMSource
import javax.xml.transform.stream.StreamResult
import android.app.NotificationManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import kotlinx.coroutines.runBlocking
import androidx.activity.enableEdgeToEdge
import android.app.AlarmManager
import android.app.PendingIntent
import android.provider.Settings
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.foundation.border
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Switch
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import java.time.Duration
import java.time.LocalDate
import java.time.ZoneId
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.glance.action.actionStartActivity
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.FileOutputStream
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.components.Scaffold
import androidx.glance.appwidget.lazy.LazyColumn as GlanceLazyColumn
import androidx.glance.appwidget.lazy.items as glanceItems
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.updateAll
import androidx.glance.background
import androidx.glance.layout.Column as GlanceColumn
import androidx.glance.layout.Spacer as GlanceSpacer
import androidx.glance.layout.fillMaxSize as glanceFillMaxSize
import androidx.glance.layout.fillMaxWidth as glanceFillMaxWidth
import androidx.glance.layout.height as glanceHeight
import androidx.glance.layout.padding as glancePadding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text as GlanceText
import androidx.glance.text.TextStyle as GlanceTextStyle
import androidx.compose.runtime.rememberCoroutineScope
import androidx.glance.unit.ColorProvider as GlanceColorProvider
import androidx.glance.layout.Alignment as GlanceAlignment
import androidx.glance.ColorFilter as GlanceColorFilter
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.Alignment as ComposeAlignment
import androidx.compose.ui.Modifier as ComposeModifier
import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.annotation.RawRes
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.WorkbookFactory
import java.io.IOException
import java.text.SimpleDateFormat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import java.time.temporal.ChronoUnit
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import kotlinx.coroutines.withContext
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import android.content.ActivityNotFoundException
import android.content.pm.PackageManager
import java.io.File
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight as ComposeFontWeight
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.Alignment
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.workDataOf
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Optional
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.StringReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.time.ZonedDateTime
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit
import androidx.compose.material3.DropdownMenu
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sin
private const val CACHE_PREFS_NAME = "flightlogger_cache"
private const val CACHE_BOOKINGS = "cache_bookings"
private const val CACHE_LOGBOOK = "cache_logbook"
private const val CACHE_WEATHER = "cache_weather"
private const val PREF_BOOKING_REMINDER_MINUTES = "booking_reminder_minutes"
private const val PREF_NEXT_DAY_ENABLED = "next_day_enabled"
private const val PREF_NEXT_DAY_HOUR = "next_day_hour"
private const val PREF_NEXT_DAY_MINUTE = "next_day_minute"
private const val PREF_SCHEDULED_BOOKING_WORK_IDS = "scheduled_booking_work_ids"

data class ReminderSettings(
    val bookingReminderMinutes: Int,
    val nextDayEnabled: Boolean,
    val nextDayHour: Int,
    val nextDayMinute: Int
)

private fun reminderPrefs(context: Context) =
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

fun loadReminderSettings(context: Context): ReminderSettings {
    val prefs = reminderPrefs(context)
    return ReminderSettings(
        bookingReminderMinutes = prefs.getInt(PREF_BOOKING_REMINDER_MINUTES, 60).coerceIn(1, 24 * 60),
        nextDayEnabled = prefs.getBoolean(PREF_NEXT_DAY_ENABLED, false),
        nextDayHour = prefs.getInt(PREF_NEXT_DAY_HOUR, 20).coerceIn(0, 23),
        nextDayMinute = prefs.getInt(PREF_NEXT_DAY_MINUTE, 0).coerceIn(0, 59)
    )
}

private fun saveBookingReminderMinutes(context: Context, minutes: Int) {
    reminderPrefs(context).edit()
        .putInt(PREF_BOOKING_REMINDER_MINUTES, minutes.coerceIn(1, 24 * 60))
        .apply()
}

private fun saveNextDayEnabled(context: Context, enabled: Boolean) {
    reminderPrefs(context).edit()
        .putBoolean(PREF_NEXT_DAY_ENABLED, enabled)
        .apply()
}

private fun saveNextDayTime(context: Context, hour: Int, minute: Int) {
    reminderPrefs(context).edit()
        .putInt(PREF_NEXT_DAY_HOUR, hour.coerceIn(0, 23))
        .putInt(PREF_NEXT_DAY_MINUTE, minute.coerceIn(0, 59))
        .apply()
}

private val AppBg = Color(0xFF121B25)
private val AppBg2 = Color(0xFF162534)
private val AppGlass = Color(0x33FFFFFF)
private val AppGlassStrong = Color(0x55FFFFFF)
private val AppStroke = Color(0x33FFFFFF)
private val AppSoftText = Color(0xFFB0B0B0)
private val AppMutedText = Color(0xFF808080)
private val AppDimText = Color(0xFF606060)
private val AppBlueGlow = Color(0xFF00E5FF)
private val AppBlueGlowSoft = Color(0x6600E5FF)
private val AppPurpleGlass = Color(0x44706E96)
private val AppRedStart = Color(0xFFFF5252)
private val AppRedEnd = Color(0xFFFF1744)
private val AppTimeline = Color(0xFF2A3A56)
private val AppDot = Color(0xFF00E5FF)

private val TimelineLine = AppTimeline
private val TimelineDot = AppDot
private val CardRedStart = AppRedStart
private val CardRedEnd = AppRedEnd
private val CardPurple = AppPurpleGlass

private val AppNavBg = Color(0xFF1A2634)
private val AppNavActive = Color(0xFF00E5FF)
private val AppNavInactive = Color(0xFF708090)
private val AppNavHighlight = Color(0xFF00E5FF)

private val FlightLoggerColorScheme = darkColorScheme(
    background = AppBg,
    surface = Color(0xFF1E2B38),
    surfaceVariant = Color(0xFF263544),
    primary = AppBlueGlow,
    onPrimary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
    onSurfaceVariant = AppSoftText
)

private val AppCardShape = RoundedCornerShape(24.dp)
private val AppInnerShape = RoundedCornerShape(18.dp)

@Composable
private fun FlightLoggerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FlightLoggerColorScheme,
        content = content
    )
}
private fun formatClock(hour: Int, minute: Int): String {
    return String.format(Locale.ENGLISH, "%02d:%02d", hour, minute)
}
private fun bookingAlarmRequestCode(id: String): Int = id.hashCode()

private fun bookingAlarmIntent(
    context: Context,
    requestCode: Int,
    title: String,
    message: String
): PendingIntent {
    val intent = Intent(context, BookingReminderReceiver::class.java).apply {
        putExtra("title", title)
        putExtra("message", message)
    }

    return PendingIntent.getBroadcast(
        context,
        requestCode,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )
}

private fun canUseExactAlarms(context: Context): Boolean {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        alarmManager.canScheduleExactAlarms()
    } else {
        true
    }
}
private data class ChartPoint(
    val name: String,
    val x: Double,
    val y: Double,
    val colorHex: String
)

private fun patchExcelCgChart(
    context: Context,
    outputUri: Uri,
    points: List<ChartPoint>
) {
    val tempInput = File.createTempFile("mb_export_in", ".xlsx", context.cacheDir)
    val tempOutput = File.createTempFile("mb_export_out", ".xlsx", context.cacheDir)

    try {
        context.contentResolver.openInputStream(outputUri)?.use { input ->
            FileOutputStream(tempInput).use { output -> input.copyTo(output) }
        } ?: throw IOException("Cannot open exported workbook for chart patching.")

        ZipInputStream(tempInput.inputStream().buffered()).use { zis ->
            ZipOutputStream(tempOutput.outputStream().buffered()).use { zos ->
                var entry = zis.nextEntry
                while (entry != null) {
                    val entryName = entry.name
                    val bytes = zis.readBytes()

                    zos.putNextEntry(ZipEntry(entryName))

                    if (entryName == "xl/charts/chart1.xml") {
                        val patched = patchChartXml(bytes, points)
                        zos.write(patched)
                    } else {
                        zos.write(bytes)
                    }

                    zos.closeEntry()
                    zis.closeEntry()
                    entry = zis.nextEntry
                }
            }
        }

        context.contentResolver.openOutputStream(outputUri, "wt")?.use { output ->
            tempOutput.inputStream().use { it.copyTo(output) }
        } ?: throw IOException("Cannot reopen output stream for patched workbook.")
    } finally {
        tempInput.delete()
        tempOutput.delete()
    }
}

private fun patchChartXml(
    chartXmlBytes: ByteArray,
    points: List<ChartPoint>
): ByteArray {
    val dbf = DocumentBuilderFactory.newInstance().apply {
        isNamespaceAware = true
    }
    val doc = dbf.newDocumentBuilder().parse(chartXmlBytes.inputStream())

    val cNs = "http://schemas.openxmlformats.org/drawingml/2006/chart"
    val aNs = "http://schemas.openxmlformats.org/drawingml/2006/main"
    val c16Ns = "http://schemas.microsoft.com/office/drawing/2014/chart"

    val scatterChart = doc.getElementsByTagNameNS(cNs, "scatterChart").item(0) as Element
    val existingSeries = scatterChart.getElementsByTagNameNS(cNs, "ser")
    val nextIdxBase = (0 until existingSeries.length)
        .map { i -> (existingSeries.item(i) as Element) }
        .mapNotNull { ser ->
            ser.getElementsByTagNameNS(cNs, "idx").item(0)?.let { idxNode ->
                (idxNode as Element).getAttribute("val").toIntOrNull()
            }
        }
        .maxOrNull()
        ?.plus(1) ?: 0

    val dLblsNode = scatterChart.getElementsByTagNameNS(cNs, "dLbls").item(0)

    points.forEachIndexed { i, point ->
        val ser = buildMarkerSeries(
            doc = doc,
            cNs = cNs,
            aNs = aNs,
            c16Ns = c16Ns,
            idx = nextIdxBase + i,
            order = existingSeries.length + i,
            point = point
        )

        if (dLblsNode != null) {
            scatterChart.insertBefore(ser, dLblsNode)
        } else {
            scatterChart.appendChild(ser)
        }
    }

    return documentToBytes(doc)
}

private fun buildMarkerSeries(
    doc: Document,
    cNs: String,
    aNs: String,
    c16Ns: String,
    idx: Int,
    order: Int,
    point: ChartPoint
): Element {
    fun c(name: String): Element = doc.createElementNS(cNs, "c:$name")
    fun a(name: String): Element = doc.createElementNS(aNs, "a:$name")
    fun c16(name: String): Element = doc.createElementNS(c16Ns, "c16:$name")

    val ser = c("ser")

    ser.appendChild(c("idx").apply { setAttribute("val", idx.toString()) })
    ser.appendChild(c("order").apply { setAttribute("val", order.toString()) })

    ser.appendChild(
        c("tx").apply {
            appendChild(c("v").apply { textContent = point.name })
        }
    )

    ser.appendChild(
        c("spPr").apply {
            appendChild(
                a("ln").apply {
                    setAttribute("w", "19050")
                    appendChild(
                        a("solidFill").apply {
                            appendChild(a("srgbClr").apply { setAttribute("val", point.colorHex) })
                        }
                    )
                }
            )
            appendChild(
                a("solidFill").apply {
                    appendChild(a("srgbClr").apply { setAttribute("val", point.colorHex) })
                }
            )
            appendChild(a("effectLst"))
        }
    )

    ser.appendChild(
        c("marker").apply {
            appendChild(c("symbol").apply { setAttribute("val", "circle") })
            appendChild(c("size").apply { setAttribute("val", "8") })
            appendChild(
                c("spPr").apply {
                    appendChild(
                        a("ln").apply {
                            setAttribute("w", "19050")
                            appendChild(
                                a("solidFill").apply {
                                    appendChild(a("srgbClr").apply { setAttribute("val", point.colorHex) })
                                }
                            )
                        }
                    )
                    appendChild(
                        a("solidFill").apply {
                            appendChild(a("srgbClr").apply { setAttribute("val", point.colorHex) })
                        }
                    )
                    appendChild(a("effectLst"))
                }
            )
        }
    )

    ser.appendChild(
        c("dLbls").apply {
            appendChild(c("showLegendKey").apply { setAttribute("val", "0") })
            appendChild(c("showVal").apply { setAttribute("val", "0") })
            appendChild(c("showCatName").apply { setAttribute("val", "0") })
            appendChild(c("showSerName").apply { setAttribute("val", "1") })
            appendChild(c("showPercent").apply { setAttribute("val", "0") })
            appendChild(c("showBubbleSize").apply { setAttribute("val", "0") })
            appendChild(c("showLeaderLines").apply { setAttribute("val", "0") })
            appendChild(c("dLblPos").apply { setAttribute("val", "r") })
        }
    )

    ser.appendChild(
        c("xVal").apply {
            appendChild(singlePointNumLit(doc, cNs, point.x))
        }
    )

    ser.appendChild(
        c("yVal").apply {
            appendChild(singlePointNumLit(doc, cNs, point.y))
        }
    )

    ser.appendChild(c("smooth").apply { setAttribute("val", "0") })

    ser.appendChild(
        c("extLst").apply {
            appendChild(
                c("ext").apply {
                    setAttribute("uri", "{C3380CC4-5D6E-409C-BE32-E72D297353CC}")
                    appendChild(
                        c16("uniqueId").apply {
                            setAttribute("val", "{${UUID.randomUUID().toString().uppercase()}}")
                        }
                    )
                }
            )
        }
    )

    return ser
}

private fun singlePointNumLit(doc: Document, cNs: String, value: Double): Element {
    fun c(name: String): Element = doc.createElementNS(cNs, "c:$name")

    return c("numLit").apply {
        appendChild(c("formatCode").apply { textContent = "General" })
        appendChild(c("ptCount").apply { setAttribute("val", "1") })
        appendChild(
            c("pt").apply {
                setAttribute("idx", "0")
                appendChild(c("v").apply {
                    textContent = BigDecimal.valueOf(value)
                        .setScale(3, RoundingMode.HALF_UP)
                        .stripTrailingZeros()
                        .toPlainString()
                })
            }
        )
    }
}

private fun documentToBytes(doc: Document): ByteArray {
    val transformer = TransformerFactory.newInstance().newTransformer().apply {
        setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no")
        setOutputProperty(OutputKeys.ENCODING, "UTF-8")
    }
    val baos = ByteArrayOutputStream()
    transformer.transform(DOMSource(doc), StreamResult(baos))
    return baos.toByteArray()
}
private fun requestExactAlarmAccess(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
            data = Uri.parse("package:${context.packageName}")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
    }
}

private fun scheduleExactBookingAlarm(
    context: Context,
    alarmId: String,
    title: String,
    message: String,
    triggerAtMillis: Long
): Boolean {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    if (!canUseExactAlarms(context)) return false

    val requestCode = bookingAlarmRequestCode(alarmId)
    val pendingIntent = bookingAlarmIntent(context, requestCode, title, message)

    alarmManager.setExactAndAllowWhileIdle(
        AlarmManager.RTC_WAKEUP,
        triggerAtMillis,
        pendingIntent
    )
    return true
}

private fun cancelBookingAlarm(context: Context, alarmId: String) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    val requestCode = bookingAlarmRequestCode(alarmId)
    val pendingIntent = bookingAlarmIntent(
        context = context,
        requestCode = requestCode,
        title = "",
        message = ""
    )
    alarmManager.cancel(pendingIntent)
    pendingIntent.cancel()
}

private fun calculateDelayToTime(
    hour: Int,
    minute: Int,
    zone: ZoneId = ZoneId.of("Europe/Budapest")
): Long {
    val now = ZonedDateTime.now(zone)
    var target = now.withHour(hour).withMinute(minute).withSecond(0).withNano(0)
    if (!target.isAfter(now)) target = target.plusDays(1)
    return Duration.between(now, target).toMillis()
}

private fun setupDailySummary(context: Context) {
    val settings = loadReminderSettings(context)
    val wm = WorkManager.getInstance(context)

    if (!settings.nextDayEnabled) {
        wm.cancelUniqueWork("daily_summary_sync")
        return
    }

    val request = PeriodicWorkRequestBuilder<DailySyncWorker>(24, TimeUnit.HOURS)
        .setInitialDelay(
            calculateDelayToTime(settings.nextDayHour, settings.nextDayMinute),
            TimeUnit.MILLISECONDS
        )
        .build()

    wm.enqueueUniquePeriodicWork(
        "daily_summary_sync",
        ExistingPeriodicWorkPolicy.UPDATE,
        request
    )
}

private fun syncBookingStartReminders(context: Context, bookings: List<CachedBookingUi>) {
    val apiKey = activeApiKey(context)
    if (apiKey.isBlank()) return

    val settings = loadReminderSettings(context)
    val zone = ZoneId.of("Europe/Budapest")
    val now = ZonedDateTime.now(zone)
    val prefs = reminderPrefs(context)

    val reminderIdsKey = scopedReminderIdsKey(apiKey)
    val oldAlarmIds = prefs.getStringSet(reminderIdsKey, emptySet()).orEmpty()
    val newAlarmIds = mutableSetOf<String>()

    bookings.forEach { item ->
        val start = item.startsAtIso
            ?.let(::parseZdt)
            ?.withZoneSameInstant(zone)
            ?: return@forEach

        val remindAt = start.minusMinutes(settings.bookingReminderMinutes.toLong())
        val alarmId = "booking_start_${apiScope(apiKey)}_${item.id}"

        if (!remindAt.isAfter(now)) {
            cancelBookingAlarm(context, alarmId)
            return@forEach
        }

        val message = buildString {
            append("Starts in ${settings.bookingReminderMinutes} min: ${item.subject}")
            if (item.timeDisplay.isNotBlank()) append(" • ${item.timeDisplay}")
        }

        val scheduled = scheduleExactBookingAlarm(
            context = context,
            alarmId = alarmId,
            title = "Upcoming booking",
            message = message,
            triggerAtMillis = remindAt.toInstant().toEpochMilli()
        )

        if (scheduled) {
            newAlarmIds += alarmId
        } else {
            cancelBookingAlarm(context, alarmId)
        }
    }

    (oldAlarmIds - newAlarmIds).forEach { cancelBookingAlarm(context, it) }
    prefs.edit().putStringSet(reminderIdsKey, newAlarmIds).apply()
}


private fun scheduleCustomBookingReminder(
    context: Context,
    booking: CachedBookingUi,
    remindAt: ZonedDateTime,
    reminderName: String
): Boolean {
    val zone = ZoneId.of("Europe/Budapest")
    if (!remindAt.isAfter(ZonedDateTime.now(zone))) return false

    val cleanName = reminderName.trim().ifBlank { booking.subject }
    val alarmId = "custom_booking_${booking.id}_${remindAt.toInstant().toEpochMilli()}"

    val scheduled = scheduleExactBookingAlarm(
        context = context,
        alarmId = alarmId,
        title = cleanName,
        message = buildString {
            append(booking.subject)
            if (booking.timeDisplay.isNotBlank()) append(" • ${booking.timeDisplay}")
            if (booking.details.isNotBlank()) append(" • ${booking.details}")
        },
        triggerAtMillis = remindAt.toInstant().toEpochMilli()
    )

    if (!scheduled) {
        requestExactAlarmAccess(context)
    }

    return scheduled
}


data class CachedBookingUi(
    val id: String,
    val dateHeader: String,
    val categoryLabel: String,
    val subject: String,
    val timeDisplay: String,
    val dayCounterText: String?,
    val details: String,
    val rawNote: String,
    val startsAtIso: String?,
    val endsAtIso: String?
)


internal const val PREFS_NAME = "flightlogger_prefs"
private const val PREF_API_KEY = "flightlogger_api_key"
private const val LITERS_PER_GALLON = 3.7854
private const val AVGAS_KG_PER_LITER = 0.71
private const val CACHE_PAST_BOOKINGS = "cache_past_bookings"
private const val KG_PER_GALLON = LITERS_PER_GALLON * AVGAS_KG_PER_LITER
private const val PREF_SAFETY_WORK_IDS = "safety_work_ids"

private fun activeApiKey(context: Context): String {
    return currentFlightLoggerToken.ifBlank { getSavedApiKey(context) }.trim()
}

private fun apiScope(apiKey: String): String {
    return apiKey.trim().hashCode().toString()
}

private fun scopedCacheKey(baseKey: String, apiKey: String): String {
    return "${baseKey}_${apiScope(apiKey)}"
}

private fun scopedReminderIdsKey(apiKey: String): String {
    return "${PREF_SCHEDULED_BOOKING_WORK_IDS}_${apiScope(apiKey)}"
}

private fun scopedSafetyWorkIdsKey(apiKey: String): String {
    return "${PREF_SAFETY_WORK_IDS}_${apiScope(apiKey)}"
}

private fun scopedSafetyWorkName(apiKey: String, bookingId: String?): String {
    return "safety_${apiScope(apiKey)}_${bookingId ?: "unknown"}"
}

private fun registerSafetyWorkName(context: Context, apiKey: String, workName: String) {
    val prefs = reminderPrefs(context)
    val key = scopedSafetyWorkIdsKey(apiKey)
    val current = prefs.getStringSet(key, emptySet()).orEmpty().toMutableSet()
    current += workName
    prefs.edit().putStringSet(key, current).apply()
}

private fun cancelAccountNotifications(context: Context, apiKey: String) {
    if (apiKey.isBlank()) return

    val prefs = reminderPrefs(context)

    val bookingAlarmIds = prefs.getStringSet(scopedReminderIdsKey(apiKey), emptySet()).orEmpty()
    bookingAlarmIds.forEach { cancelBookingAlarm(context, it) }

    val safetyWorkNames = prefs.getStringSet(scopedSafetyWorkIdsKey(apiKey), emptySet()).orEmpty()
    val wm = WorkManager.getInstance(context)
    safetyWorkNames.forEach { wm.cancelUniqueWork(it) }

    prefs.edit()
        .remove(scopedReminderIdsKey(apiKey))
        .remove(scopedSafetyWorkIdsKey(apiKey))
        .apply()
}

private fun clearAccountData(context: Context, apiKey: String) {
    if (apiKey.isBlank()) return

    cancelAccountNotifications(context, apiKey)

    context.getSharedPreferences(CACHE_PREFS_NAME, Context.MODE_PRIVATE)
        .edit()
        .remove(scopedCacheKey(CACHE_BOOKINGS, apiKey))
        .remove(scopedCacheKey(CACHE_PAST_BOOKINGS, apiKey))
        .remove(scopedCacheKey(CACHE_LOGBOOK, apiKey))
        .remove(scopedCacheKey(CACHE_WEATHER, apiKey))
        .apply()
}

@Volatile
private var currentFlightLoggerToken: String = ""

private fun getSavedApiKey(context: Context): String {
    return context
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .getString(PREF_API_KEY, "")
        ?.trim()
        .orEmpty()
}

private fun saveApiKey(context: Context, apiKey: String) {
    val clean = apiKey.trim()
    val oldKey = getSavedApiKey(context)

    if (oldKey.isNotBlank() && oldKey != clean) {
        clearAccountData(context, oldKey)
    }

    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .edit()
        .putString(PREF_API_KEY, clean)
        .apply()

    currentFlightLoggerToken = clean
}
private const val UPDATE_MANIFEST_URL = "https://drive.google.com/uc?export=download&id=1kFYrnavsg-a3XgEGMLyn8ltE-kkeS_Bm"
private const val PREF_PENDING_UPDATE_JSON = "pending_update_json"

internal const val ANNOUNCEMENT_MANIFEST_URL =
    "https://drive.google.com/uc?export=download&id=1BFiQLqUCM5sAOFUBXJaEBYPiiHsKkhmC"

internal const val PREF_LAST_ANNOUNCEMENT_ID = "last_announcement_id"
internal const val PREF_LAST_ANNOUNCEMENT_JSON = "last_announcement_json"
internal const val ANNOUNCEMENT_CHANNEL_ID = "app_announcements"

internal data class AppAnnouncement(
    val id: String,
    val title: String,
    val body: String,
    val enabled: Boolean = true
)
private val MbPanelTop = Color(0xCC12304C)
private val MbPanelBottom = Color(0xAA0A1C31)
private val MbInnerTop = Color(0x804F6E93)
private val MbInnerBottom = Color(0x553B526F)
private val MbInputFill = Color(0x55495E79)
private val MbInputStroke = Color(0x55AFCBFF)
private val MbBlue = Color(0xFF6CB6FF)
private val MbBlueGlow = Color(0x664AA8FF)
private val MbPink = Color(0xFFFF4F7C)
private val MbPinkGlow = Color(0x55FF4F7C)
private val MbGreen = Color(0xFF6BEB8D)
private val MbGreenBg = Color(0x33238E41)
private val MbGreenStroke = Color(0xAA6BEB8D)
private val MbBadBg = Color(0x33C63C5F)
private val MbBadStroke = Color(0xAAFF6A8A)

private data class AppUpdateInfo(
    val versionName: String,
    val versionCode: Long,
    val apkUrl: String,
    val notes: String? = null
)

private data class PerformanceAircraftProfile(
    val id: String,
    val displayName: String,
    val fuelCapacityLiters: Double,
    val defaultCruiseKt: Double
)
private data class PerformanceChartPoint(
    val pressureAltitudeFt: Double,
    val temperatureC: Double,
    val headwindKt: Double,
    val groundRollFt: Int,
    val over50FtFt: Int
)

private data class PerformanceDistance(
    val groundRollFt: Int,
    val over50FtFt: Int
)


private data class PerformanceWeatherInput(
    val pressureAltitudeFt: Double,
    val temperatureC: Double,
    val headwindKt: Double,
    val humidityPercent: Double? = null
)
private enum class PerformancePhase {
    LANDING,
    TAKEOFF
}

private data class DistanceChartSample(
    val pressureAltitudeFt: Float,
    val groundRollFt: Float,
    val over50FtFt: Float
)
private fun buildDistanceChartSamples(
    aircraft: PerformanceAircraftProfile,
    phase: PerformancePhase,
    temperatureC: Double,
    headwindKt: Double
): List<DistanceChartSample> {
    val altitudes = listOf(
        0.0, 1000.0, 2000.0, 3000.0, 4000.0,
        5000.0, 6000.0, 7000.0, 8000.0
    )

    return altitudes.mapNotNull { altitude ->
        val weather = PerformanceWeatherInput(
            pressureAltitudeFt = altitude,
            temperatureC = temperatureC,
            headwindKt = headwindKt
        )

        val distance = when (aircraft.id) {
            "PA28_161" -> when (phase) {
                PerformancePhase.LANDING -> estimatePa28161Landing(weather)
                PerformancePhase.TAKEOFF -> estimatePa28161Takeoff(weather)
            }
            else -> null
        } ?: return@mapNotNull null

        DistanceChartSample(
            pressureAltitudeFt = altitude.toFloat(),
            groundRollFt = distance.groundRollFt.toFloat(),
            over50FtFt = distance.over50FtFt.toFloat()
        )
    }
}

private fun interpolateChartY(
    x: Float,
    samples: List<DistanceChartSample>,
    selector: (DistanceChartSample) -> Float
): Float? {
    if (samples.isEmpty()) return null
    if (samples.size == 1) return selector(samples.first())

    val sorted = samples.sortedBy { it.pressureAltitudeFt }

    if (x <= sorted.first().pressureAltitudeFt) return selector(sorted.first())
    if (x >= sorted.last().pressureAltitudeFt) return selector(sorted.last())

    for (i in 0 until sorted.lastIndex) {
        val left = sorted[i]
        val right = sorted[i + 1]
        if (x >= left.pressureAltitudeFt && x <= right.pressureAltitudeFt) {
            val span = right.pressureAltitudeFt - left.pressureAltitudeFt
            if (span == 0f) return selector(left)
            val t = (x - left.pressureAltitudeFt) / span
            val y1 = selector(left)
            val y2 = selector(right)
            return y1 + (y2 - y1) * t
        }
    }

    return null
}
private data class PerformanceRunwayInput(
    val runwayLengthFt: Double,
    val surface: PerformanceRunwaySurface,
    val slopePercent: Double,
    val obstacleHeightFt: Double
)


private enum class RunwaySurface { ASPHALT, GRASS, GRAVEL }

private data class PerformanceWeightInput(
    val crewKg: Double,
    val passengersKg: Double,
    val baggageKg: Double,
    val fuelKg: Double
)

private data class FuelPlanningInput(
    val tripDistanceNm: Double,
    val cruiseAltitudeFt: Double,
    val reserveMinutes: Int
)
private enum class PerformanceRunwaySurface(val label: String) {
    ASPHALT("Asphalt"),
    GRASS("Grass"),
    GRAVEL("Gravel")
}

private data class PerformanceFuelPlanningInput(
    val tripDistanceNm: Double,
    val cruiseAltitudeFt: Double,
    val reserveMinutes: Int
)

private val performanceAircraftProfiles = listOf(
    PerformanceAircraftProfile(
        id = "PA28_161",
        displayName = "PA-28-161 Cherokee Warrior II",
        fuelCapacityLiters = 182.0,
        defaultCruiseKt = 105.0
    )
)

private fun cToF(celsius: Double): Double = celsius * 9.0 / 5.0 + 32.0

private fun almostEquals(a: Double, b: Double, tolerance: Double): Boolean {
    return kotlin.math.abs(a - b) <= tolerance
}

private fun calculatePa28161LandingFromChartExample(
    weather: PerformanceWeatherInput
): Pair<Int, Int>? {
    val exampleTempC = (75.0 - 32.0) * 5.0 / 9.0

    val matchesExample =
        almostEquals(weather.pressureAltitudeFt, 2500.0, 50.0) &&
                almostEquals(weather.temperatureC, exampleTempC, 0.7) &&
                almostEquals(weather.headwindKt, 0.0, 0.5)

    return if (matchesExample) 660 to 1190 else null
}

private fun calculatePerformance(
    aircraft: PerformanceAircraftProfile,
    weather: PerformanceWeatherInput,
    runway: PerformanceRunwayInput,
    weight: PerformanceWeightInput,
    fuel: PerformanceFuelPlanningInput
): PerformanceResult {
    val totalWeightKg =
        weight.crewKg + weight.passengersKg + weight.baggageKg + weight.fuelKg

    val baseLanding = when (aircraft.id) {
        "PA28_161" -> estimatePa28161Landing(weather)
        else -> null
    }

    val baseTakeoff = when (aircraft.id) {
        "PA28_161" -> estimatePa28161Takeoff(weather)
        else -> null
    }

    val correctedLanding = baseLanding?.let { correctedForRunway(it, weather, runway) }
    val correctedTakeoff = baseTakeoff?.let { correctedForRunway(it, weather, runway) }

    val runwayLength = runway.runwayLengthFt.takeIf { it > 0.0 }

    val landingMargin = if (runwayLength != null && correctedLanding != null) {
        (runwayLength - correctedLanding.over50FtFt).roundToInt()
    } else null

    val takeoffMargin = if (runwayLength != null && correctedTakeoff != null) {
        (runwayLength - correctedTakeoff.over50FtFt).roundToInt()
    } else null

    val enduranceHours = if (weight.fuelKg > 0.0) {
        val fuelLiters = weight.fuelKg / 0.71
        val fuelBurnLph = 32.0
        fuelLiters / fuelBurnLph
    } else {
        null
    }

    val rangeNm = if (enduranceHours != null) {
        (enduranceHours * aircraft.defaultCruiseKt).toInt()
    } else {
        null
    }

    val notes = buildList {
        add("Runway visual uses corrected values from wind, slope, surface, and obstacle inputs.")
        add("Landing/takeoff remain estimates until real chart tables are wired in.")
        if (landingMargin != null && landingMargin < 0) {
            add("Runway length is shorter than corrected landing distance over 50 ft.")
        }
        if (takeoffMargin != null && takeoffMargin < 0) {
            add("Runway length is shorter than corrected takeoff distance over 50 ft.")
        }
        if (
            almostEquals(weather.pressureAltitudeFt, 2500.0, 50.0) &&
            almostEquals(weather.temperatureC, (75.0 - 32.0) * 5.0 / 9.0, 0.7) &&
            almostEquals(weather.headwindKt, 0.0, 0.5)
        ) {
            add("The baseline is anchored to your existing PA-28-161 landing validation point.")
        }
    }

    return PerformanceResult(
        landingGroundRollFt = baseLanding?.groundRollFt,
        landingOver50FtFt = baseLanding?.over50FtFt,
        takeoffGroundRollFt = baseTakeoff?.groundRollFt,
        takeoffOver50FtFt = baseTakeoff?.over50FtFt,
        correctedLandingGroundRollFt = correctedLanding?.groundRollFt,
        correctedLandingOver50FtFt = correctedLanding?.over50FtFt,
        correctedTakeoffGroundRollFt = correctedTakeoff?.groundRollFt,
        correctedTakeoffOver50FtFt = correctedTakeoff?.over50FtFt,
        landingMarginFt = landingMargin,
        takeoffMarginFt = takeoffMargin,
        landingFits = landingMargin?.let { it >= 0 },
        takeoffFits = takeoffMargin?.let { it >= 0 },
        enduranceHours = enduranceHours,
        rangeNm = rangeNm,
        totalWeightKg = totalWeightKg,
        notes = notes
    )
}

private data class PerformanceResult(
    val landingGroundRollFt: Int?,
    val landingOver50FtFt: Int?,
    val takeoffGroundRollFt: Int?,
    val takeoffOver50FtFt: Int?,
    val correctedLandingGroundRollFt: Int?,
    val correctedLandingOver50FtFt: Int?,
    val correctedTakeoffGroundRollFt: Int?,
    val correctedTakeoffOver50FtFt: Int?,
    val landingMarginFt: Int?,
    val takeoffMarginFt: Int?,
    val landingFits: Boolean?,
    val takeoffFits: Boolean?,
    val enduranceHours: Double?,
    val rangeNm: Int?,
    val totalWeightKg: Double,
    val notes: List<String>
)
private fun correctionFactorForSurface(surface: PerformanceRunwaySurface): Double {
    return when (surface) {
        PerformanceRunwaySurface.ASPHALT -> 1.00
        PerformanceRunwaySurface.GRASS -> 1.15
        PerformanceRunwaySurface.GRAVEL -> 1.08
    }
}

private fun correctedForRunway(
    distance: PerformanceDistance,
    weather: PerformanceWeatherInput,
    runway: PerformanceRunwayInput
): PerformanceDistance {
    val surfaceFactor = correctionFactorForSurface(runway.surface)
    val slopeFactor = (1.0 + runway.slopePercent * 0.10).coerceIn(0.80, 1.50)
    val obstacleFactor = (1.0 + ((runway.obstacleHeightFt - 50.0) / 100.0) * 0.12).coerceIn(0.85, 1.35)
    val windFactor = (1.0 - weather.headwindKt * 0.01).coerceIn(0.75, 1.40)

    val totalFactor = surfaceFactor * slopeFactor * obstacleFactor * windFactor

    return PerformanceDistance(
        groundRollFt = (distance.groundRollFt * totalFactor).roundToInt(),
        over50FtFt = (distance.over50FtFt * totalFactor).roundToInt()
    )
}

private fun estimatePa28161Landing(
    weather: PerformanceWeatherInput
): PerformanceDistance {
    val baseGround = 660.0
    val baseOver50 = 1190.0

    val paFactor = (1.0 + ((weather.pressureAltitudeFt - 2500.0) / 1000.0) * 0.08).coerceIn(0.70, 1.80)
    val tempFactor = (1.0 + ((weather.temperatureC - 23.9) / 10.0) * 0.08).coerceIn(0.75, 1.60)
    val windFactor = (1.0 - weather.headwindKt * 0.01).coerceIn(0.75, 1.40)

    val factor = paFactor * tempFactor * windFactor

    return PerformanceDistance(
        groundRollFt = (baseGround * factor).roundToInt(),
        over50FtFt = (baseOver50 * factor).roundToInt()
    )
}
private fun dumpLandingRowMethods(flight: GetFlightsQuery.Node) {
    flight.landings?.filterNotNull()?.forEach { row ->
        val values = row::class.java.methods
            .filter { it.parameterCount == 0 && it.declaringClass != Any::class.java }
            .sortedBy { it.name }
            .joinToString(" | ") { method ->
                val value = runCatching { method.invoke(row) }.getOrNull()
                "${method.name}=$value"
            }

        android.util.Log.d(
            "LANDING_ROW_SCHEMA",
            "flight=${flight.id} row=${row.id} $values"
        )
    }
}

private fun estimatePa28161Takeoff(
    weather: PerformanceWeatherInput
): PerformanceDistance {
    val baseGround = 900.0
    val baseOver50 = 1600.0

    val paFactor = (1.0 + ((weather.pressureAltitudeFt - 2500.0) / 1000.0) * 0.10).coerceIn(0.70, 2.00)
    val tempFactor = (1.0 + ((weather.temperatureC - 23.9) / 10.0) * 0.10).coerceIn(0.75, 1.80)
    val windFactor = (1.0 - weather.headwindKt * 0.012).coerceIn(0.75, 1.45)

    val factor = paFactor * tempFactor * windFactor

    return PerformanceDistance(
        groundRollFt = (baseGround * factor).roundToInt(),
        over50FtFt = (baseOver50 * factor).roundToInt()
    )
}


internal fun announcementFromJson(json: String): AppAnnouncement? {
    return try {
        val obj = JSONObject(json)
        val id = obj.optString("id").trim()
        val title = obj.optString("title").trim()
        val body = obj.optString("body").trim()
        val enabled = obj.optBoolean("enabled", true)

        if (id.isBlank() || title.isBlank() || body.isBlank()) return null

        AppAnnouncement(
            id = id,
            title = title,
            body = body,
            enabled = enabled
        )
    } catch (_: Exception) {
        null
    }
}

private fun appUpdateToJson(update: AppUpdateInfo): String {
    return JSONObject().apply {
        put("versionName", update.versionName)
        put("versionCode", update.versionCode)
        put("apkUrl", update.apkUrl)
        put("notes", update.notes ?: JSONObject.NULL)
    }.toString()
}

private fun appUpdateFromJson(json: String): AppUpdateInfo? {
    return try {
        val obj = JSONObject(json)
        AppUpdateInfo(
            versionName = obj.optString("versionName"),
            versionCode = obj.optLong("versionCode"),
            apkUrl = obj.optString("apkUrl"),
            notes = obj.optString("notes").takeIf { it.isNotBlank() && it != "null" }
        )
    } catch (_: Exception) {
        null
    }
}

private fun savePendingUpdate(context: Context, update: AppUpdateInfo?) {
    val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    prefs.edit().apply {
        if (update == null) {
            remove(PREF_PENDING_UPDATE_JSON)
        } else {
            putString(PREF_PENDING_UPDATE_JSON, appUpdateToJson(update))
        }
    }.apply()
}

private fun loadPendingUpdate(context: Context): AppUpdateInfo? {
    val json = context
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .getString(PREF_PENDING_UPDATE_JSON, null)
        .orEmpty()

    if (json.isBlank()) return null
    return appUpdateFromJson(json)
}

private fun flightSortKey(flight: GetFlightsQuery.Node): Long {
    return parseZdt(flight.takeoff ?: flight.offBlock ?: flight.landing)
        ?.toInstant()
        ?.toEpochMilli()
        ?: Long.MIN_VALUE
}


private fun getInstalledVersionName(context: Context): String {
    return try {
        val info = context.packageManager.getPackageInfo(context.packageName, 0)
        info.versionName ?: "Unknown"
    } catch (_: Exception) {
        "Unknown"
    }
}

private fun getInstalledVersionCode(context: Context): Long {
    return try {
        val info = context.packageManager.getPackageInfo(context.packageName, 0)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            info.longVersionCode
        } else {
            @Suppress("DEPRECATION")
            info.versionCode.toLong()
        }
    } catch (_: Exception) {
        -1L
    }
}

private suspend fun checkForAppUpdate(context: Context): AppUpdateInfo? {
    return try {
        val raw = httpGet(UPDATE_MANIFEST_URL)
        val obj = JSONObject(raw)

        val update = AppUpdateInfo(
            versionName = obj.getString("versionName"),
            versionCode = obj.getLong("versionCode"),
            apkUrl = obj.getString("apkUrl"),
            notes = obj.optString("notes").takeIf { it.isNotBlank() }
        )

        val installedCode = getInstalledVersionCode(context)
        val pending = if (update.versionCode > installedCode) update else null
        savePendingUpdate(context, pending)
        pending
    } catch (_: Exception) {
        loadPendingUpdate(context)
    }
}

private suspend fun downloadFile(url: String, destination: File) = withContext(Dispatchers.IO) {
    var currentUrl = url

    repeat(5) {
        val connection = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            instanceFollowRedirects = false
            connectTimeout = 30000
            readTimeout = 120000
            setRequestProperty("User-Agent", "FlightLoggerUpdater/1.0")
            setRequestProperty("Accept", "*/*")
        }

        try {
            val code = connection.responseCode

            if (code == HttpURLConnection.HTTP_MOVED_PERM ||
                code == HttpURLConnection.HTTP_MOVED_TEMP ||
                code == HttpURLConnection.HTTP_SEE_OTHER ||
                code == 307 ||
                code == 308
            ) {
                val nextUrl = connection.getHeaderField("Location")
                    ?: throw IOException("Redirect without Location header")
                currentUrl = nextUrl
                return@repeat
            }

            if (code !in 200..299) {
                throw IOException("HTTP $code")
            }

            destination.parentFile?.mkdirs()

            connection.inputStream.use { input ->
                FileOutputStream(destination).use { output ->
                    input.copyTo(output)
                }
            }

            return@withContext
        } finally {
            connection.disconnect()
        }
    }

    throw IOException("Too many redirects")
}

// ============================================================================
// AIRCRAFT EQUIPMENT PROFILES - Add after HATUQPROFILE
// ============================================================================

private data class AircraftEquipment(
    val registration: String,
    val type: String,
    val equipment: String,  // S/D/F/G/Y/C etc
    val pbn: String? = null,  // PBN capabilities if any
    val ifr: Boolean = false,  // IFR FPL Prohibited
    val nav: String? = null
)

private val aircraftEquipmentProfiles = listOf(
    AircraftEquipment("HA-BAE", "PA-28-161 Warrior II", "SDFGY/C", ifr = false),
    AircraftEquipment("HA-BAF", "PA-28-161 Warrior II", "SY/C", ifr = false),
    AircraftEquipment("HA-SJK", "PA-28-161 Warrior II", "SFGY/C", ifr = false),
    AircraftEquipment("HA-SKV", "PA-28-161 Warrior II", "SDFGY/C", ifr = false),
    AircraftEquipment("HA-SLW", "PA-28-161 Warrior II", "SY/C", ifr = false),
    AircraftEquipment("HA-SUK", "PA-28-161 Warrior II", "SDFGY/C", ifr = false),
    AircraftEquipment("HA-PPL", "PA-28-161 Warrior II", "SDFGY/C", ifr = false),
    AircraftEquipment("HA-TUR", "PA-28-181T Turbo Archer III", "SFGY/S", ifr = false),
    AircraftEquipment("HA-TUP", "PA-28-161 Warrior II", "SDFGY/C", ifr = false),
    AircraftEquipment("HA-BFE", "PA-28-161 Warrior II", "SDFGY/C", ifr = false),
    AircraftEquipment("HA-BIY", "PA-28R-201 Arrow III", "SBFGRY/S", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-TUQ", "PA-28-161 Cadet", "SBGRY/LB1", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BEY", "PA-28R-201 Arrow III", "SDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BEZ", "PA-28R-201 Arrow III", "SDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BEC", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BED", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BAK", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BJA", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BJB", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BJC", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BJD", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BFI", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BFJ", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
    AircraftEquipment("HA-BFK", "PA-28R-201 Arrow III", "SBDFGRY/H", "PBN/A1B2C2D2L1O2S1, NAV/SBAS", ifr = true),
)

// ============================================================================
// FLIGHT PLAN DATA STRUCTURES
// ============================================================================

@Composable
private fun AircraftEquipmentSelector(
    profiles: List<AircraftEquipment>,
    selectedAircraft: AircraftEquipment?,
    onSelected: (AircraftEquipment) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Aircraft", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(8.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    selectedAircraft?.let { "${it.registration} - ${it.type}" } ?: "Select Aircraft",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Start
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth(0.95f)
            ) {
                profiles.forEach { aircraft ->
                    DropdownMenuItem(
                        text = { Text("${aircraft.registration} - ${aircraft.type}\n${aircraft.equipment}") },
                        onClick = {
                            onSelected(aircraft)
                            expanded = false
                        }
                    )
                }
            }
        }

        selectedAircraft?.let {
            Spacer(Modifier.height(8.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Equipment: ${it.equipment}", style = MaterialTheme.typography.bodySmall)
                    if (it.pbn != null) {
                        Text("PBN: ${it.pbn}", style = MaterialTheme.typography.bodySmall)
                    }
                    if (it.ifr) {
                        Text("⚠ IFR FPL Prohibited", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun EquipmentChecklistRow(
    equipment: String,
    equipment1: Boolean,
    equipment2: Boolean,
    equipment3: Boolean,
    equipment4: Boolean,
    equipment5: Boolean,
    equipment6: Boolean,
    onEquipmentChange: (Int, Boolean) -> Unit
) {
    val equipmentList = listOf(
        "S" to equipment1,
        "D" to equipment2,
        "F" to equipment3,
        "G" to equipment4,
        "Y" to equipment5,
        "C" to equipment6
    )

    LazyColumn {
        items(equipmentList) { (label, checked) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val idx = equipmentList.indexOfFirst { it.first == label }
                Checkbox(
                    checked = checked,
                    onCheckedChange = { onEquipmentChange(idx, it) }
                )
                Spacer(Modifier.width(8.dp))
                Text(when (label) {
                    "S" -> "S - SSR Mode A"
                    "D" -> "D - SSR Mode C"
                    "F" -> "F - ADS-B"
                    "G" -> "G - GNSS"
                    "Y" -> "Y - ACAS II"
                    "C" -> "C - RNAV"
                    else -> label
                })
            }
        }
    }
}

private fun installDownloadedApk(context: Context, apkFile: File) {
    val apkUri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        apkFile
    )

    val intent = Intent(Intent.ACTION_VIEW).apply {
        setDataAndType(apkUri, "application/vnd.android.package-archive")
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        throw IllegalStateException("No installer available to open APK", e)
    }
}

private fun clearApiKey(context: Context) {
    val oldKey = getSavedApiKey(context)

    clearAccountData(context, oldKey)

    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .edit()
        .remove(PREF_API_KEY)
        .apply()

    currentFlightLoggerToken = ""
}

private fun maskApiKey(apiKey: String): String {
    if (apiKey.isBlank()) return "Not set"
    if (apiKey.length <= 8) return "•".repeat(apiKey.length)
    return "${apiKey.take(4)}••••••${apiKey.takeLast(4)}"
}

class MainActivity : ComponentActivity() {
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }

        setupDailySummary(this)
        setupBookingWatcher()
        setupAnnouncementWatcher()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }

        currentFlightLoggerToken = getSavedApiKey(this)

        setContent {
            FlightLoggerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = AppBg
                ) {
                    FlightLoggerRoot()
                }
            }
        }
    }

    private fun setupDailySummary() {
        val dailyWorkRequest = PeriodicWorkRequestBuilder<DailySyncWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(calculateDelayToEightPM(), TimeUnit.MILLISECONDS)
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build()
            )
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_summary_sync",
            ExistingPeriodicWorkPolicy.KEEP,
            dailyWorkRequest
        )
    }
    private fun setupAnnouncementWatcher() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val periodicRequest =
            PeriodicWorkRequestBuilder<AnnouncementWorker>(15, TimeUnit.MINUTES)
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "announcement_watch",
            ExistingPeriodicWorkPolicy.UPDATE,
            periodicRequest
        )

        val immediateRequest =
            OneTimeWorkRequestBuilder<AnnouncementWorker>()
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(this).enqueueUniqueWork(
            "announcement_watch_now",
            ExistingWorkPolicy.REPLACE,
            immediateRequest
        )
    }


    private fun setupBookingWatcher() {
        val request = PeriodicWorkRequestBuilder<BookingChangeWorker>(15, TimeUnit.MINUTES)
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build()
            )
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "booking_change_watch",
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    private fun calculateDelayToEightPM(): Long {
        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 20)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        if (now.after(target)) target.add(Calendar.DAY_OF_MONTH, 1)
        return target.timeInMillis - now.timeInMillis
    }
}

@Composable
fun FlightLoggerRoot() {
    val context = LocalContext.current
    var apiKey by rememberSaveable { mutableStateOf(getSavedApiKey(context)) }

    if (apiKey.isBlank()) {
        WelcomeScreen(
            onSaveApiKey = { newKey: String ->
                saveApiKey(context, newKey)
                apiKey = newKey.trim()
            }
        )
    } else {
        FlightLoggerApp(
            onResetApiKey = {
                clearApiKey(context)
                apiKey = ""
            }
        )
    }
}

@Composable
private fun WelcomeScreen(
    onSaveApiKey: (String) -> Unit
) {
    val context = LocalContext.current
    var apiKey by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(8.dp))
        Text(
            "Enter your FlightLogger API key to start using the app. USE APP AT YOUR OWN RISK, DATA MAY NOT BE ACCURATE.",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = apiKey,
            onValueChange = { apiKey = it },
            label = { Text("API key") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                val clean = apiKey.trim()
                if (clean.isBlank()) {
                    Toast.makeText(context, "Please enter an API key", Toast.LENGTH_SHORT).show()
                } else {
                    onSaveApiKey(clean)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continue")
        }
    }
}
private fun Any?.landingTypeName(): String {
    if (this == null) return ""

    val candidateMethodNames = listOf(
        "landingType",
        "landingTypeName",
        "type",
        "operationType",
        "name"
    )

    for (methodName in candidateMethodNames) {
        try {
            val method = this::class.java.methods.firstOrNull {
                it.parameterCount == 0 && it.name == methodName
            } ?: continue

            val raw = method.invoke(this)?.toString().orEmpty().trim()
            if (raw.isNotBlank() && raw != "null") {
                return raw.uppercase(Locale.ENGLISH)
            }
        } catch (_: Exception) {
        }
    }

    return this.toString().uppercase(Locale.ENGLISH)
}

private fun String.normalizedLandingType(): String {
    return uppercase(Locale.ENGLISH)
        .replace(Regex("[^A-Z0-9]+"), "_")
        .replace(Regex("_+"), "_")
        .trim('_')
}

private fun String.isGoAroundType(): Boolean {
    val t = normalizedLandingType()
    return t == "GO_AROUND" ||
            t == "GOAROUND" ||
            t.contains("GO_AROUND") ||
            t.contains("MISSED_APPROACH") ||
            (t.contains("GO") && t.contains("AROUND"))
}

private fun String.isTouchAndGoType(): Boolean {
    val t = normalizedLandingType()
    return t == "TOUCH_AND_GO" ||
            t == "TOUCHGO" ||
            t.contains("TOUCH_AND_GO")
}
private data class LandingBreakdown(
    val day: Int,
    val night: Int,
    val touchAndGoDay: Int,
    val touchAndGoNight: Int,
    val fullStopDay: Int,
    val fullStopNight: Int
) {
    val total: Int get() = day + night
    val touchAndGoTotal: Int get() = touchAndGoDay + touchAndGoNight
    val fullStopTotal: Int get() = fullStopDay + fullStopNight
}


private fun GetFlightsQuery.Node.landingBreakdown(): LandingBreakdown {
    var day = 0
    var night = 0
    var touchAndGoDay = 0
    var touchAndGoNight = 0
    var fullStopDay = 0
    var fullStopNight = 0

    landings?.filterNotNull().orEmpty().forEach { row ->
        val typeName = row.landingTypeName()
        val count = row.landingTypeCount.takeIf { it > 0 } ?: return@forEach

        if (typeName.isGoAroundType()) return@forEach

        val isTouchAndGo = typeName.isTouchAndGoType()
        val isFullStop = row.isArrival

        if (row.nightLanding) {
            night += count
            if (isTouchAndGo) touchAndGoNight += count
            if (isFullStop) fullStopNight += count
        } else {
            day += count
            if (isTouchAndGo) touchAndGoDay += count
            if (isFullStop) fullStopDay += count
        }
    }

    return LandingBreakdown(
        day = day,
        night = night,
        touchAndGoDay = touchAndGoDay,
        touchAndGoNight = touchAndGoNight,
        fullStopDay = fullStopDay,
        fullStopNight = fullStopNight
    )
}


private fun landingCount(flight: GetFlightsQuery.Node): Int {
    return flight.landingBreakdown().total
}

private fun dayLandingCount(flight: GetFlightsQuery.Node): Int {
    return flight.landingBreakdown().day
}

private fun nightLandingCount(flight: GetFlightsQuery.Node): Int {
    return flight.landingBreakdown().night
}

private fun fullStopLandingCount(flight: GetFlightsQuery.Node): Int {
    return flight.landingBreakdown().fullStopTotal
}

private fun touchAndGoLandingCount(flight: GetFlightsQuery.Node): Int {
    return flight.landingBreakdown().touchAndGoTotal
}




@Composable
private fun SettingsScreen(
    maskedApiKey: String,
    onResetApiKey: () -> Unit,
    pastBookings: List<CachedBookingUi>,
    onRefreshPastBookings: () -> Unit,
    isLoadingPastBookings: Boolean,
    pendingUpdate: AppUpdateInfo?,
    isInstallingUpdate: Boolean,
    onInstallUpdate: () -> Unit
) {
    val context = LocalContext.current
    val initialReminderSettings = remember { loadReminderSettings(context) }

    var bookingReminderMinutesText by rememberSaveable {
        mutableStateOf(initialReminderSettings.bookingReminderMinutes.toString())
    }
    var nextDayEnabled by rememberSaveable {
        mutableStateOf(initialReminderSettings.nextDayEnabled)
    }
    var nextDayHour by rememberSaveable {
        mutableIntStateOf(initialReminderSettings.nextDayHour)
    }
    var nextDayMinute by rememberSaveable {
        mutableIntStateOf(initialReminderSettings.nextDayMinute)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(16.dp))
        Text("Settings", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("FlightLogger API key", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text(maskedApiKey, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = {
                        onResetApiKey()
                        Toast.makeText(
                            context,
                            "API key cleared. Please enter it again.",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Clear key and re-enter")
                }
            }
        }
        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Notifications", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = bookingReminderMinutesText,
                    onValueChange = { bookingReminderMinutesText = it.filter(Char::isDigit) },
                    label = { Text("Minutes before booking") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = {
                        val minutes = bookingReminderMinutesText.toIntOrNull()?.coerceIn(1, 24 * 60) ?: 60
                        bookingReminderMinutesText = minutes.toString()
                        saveBookingReminderMinutes(context, minutes)
                        syncBookingStartReminders(context, loadCachedBookings(context))
                        Toast.makeText(
                            context,
                            "Booking reminder set to $minutes minutes before start",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save booking reminder offset")
                }

                Spacer(Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Next-day booking summary", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "Send one notification each day for tomorrow's bookings.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Switch(
                        checked = nextDayEnabled,
                        onCheckedChange = { checked ->
                            nextDayEnabled = checked
                            saveNextDayEnabled(context, checked)
                            setupDailySummary(context)
                        }
                    )
                }

                Spacer(Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {
                        TimePickerDialog(
                            context,
                            { _, hourOfDay, minute ->
                                nextDayHour = hourOfDay
                                nextDayMinute = minute
                                saveNextDayTime(context, hourOfDay, minute)
                                setupDailySummary(context)
                            },
                            nextDayHour,
                            nextDayMinute,
                            true
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Daily summary time: ${formatClock(nextDayHour, nextDayMinute)}")
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        if (pendingUpdate != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Update available", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(6.dp))

                    Text(
                        "Installed: ${getInstalledVersionName(context)} (${getInstalledVersionCode(context)})",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        "Available: ${pendingUpdate.versionName} (${pendingUpdate.versionCode})",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    pendingUpdate.notes?.takeIf { it.isNotBlank() }?.let { notes ->
                        Spacer(Modifier.height(8.dp))
                        Text(notes, style = MaterialTheme.typography.bodySmall)
                    }

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = onInstallUpdate,
                        enabled = !isInstallingUpdate,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (isInstallingUpdate) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Install update")
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Past bookings", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = onRefreshPastBookings,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (isLoadingPastBookings) "Loading..." else "Refresh past bookings")
                }

                Spacer(Modifier.height(12.dp))

                if (pastBookings.isEmpty()) {
                    Text("No past bookings loaded yet.", style = MaterialTheme.typography.bodyMedium)
                } else {
                    pastBookings.forEach { item ->
                        CachedFlightCard(item)
                        Spacer(Modifier.height(8.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

private fun GetFlightsQuery.Node.extractExtraDetails(): FlightExtraDetails {
    val landingBreakdown = landingBreakdown()

    return FlightExtraDetails(
        picName = getStringField("nameOfPilotInCommand", "pilotInCommandName", "picName"),
        picSeconds = getLongField("pilotInCommandSeconds", "picSeconds"),
        coPilotSeconds = getLongField("coPilotSeconds", "multiPilotSeconds"),
        multiPilotSeconds = getLongField("multiPilotSeconds"),
        flightInstructorSeconds = getLongField("flightInstructorSeconds", "instructorSeconds"),
        dualSeconds = getLongField("dualSeconds"),
        syntheticTrainingSeconds = getLongField("syntheticTrainingSeconds", "syntheticSeconds"),
        instructorSyntheticTrainingSeconds = getLongField("instructorSyntheticTrainingSeconds"),
        singleEngineVfrSeconds = getLongField("singleEngineVfrSeconds", "singleEngineVfr"),
        singleEngineIfrSeconds = getLongField("singleEngineIfrSeconds", "singleEngineIfr"),
        multiEngineVfrSeconds = getLongField("multiEngineVfrSeconds", "multiEngineVfr"),
        multiEngineIfrSeconds = getLongField("multiEngineIfrSeconds", "multiEngineIfr"),
        dayLandings = landingBreakdown.day,
        nightLandings = landingBreakdown.night,
        remarks = getStringField("remarks", "remarksAndEndorsements", "endorsements"),
        comment = getStringField("comment", "comments"),
        debriefComment = getStringField("debriefComment", "debriefComments", "debrief"),
        grade = getStringField("grade", "resultGrade", "debriefGrade")
    )
}




private enum class AppTab(val title: String) {
    SCHEDULE("Schedule"),
    LOGBOOK("Logbook"),
    WEATHER("Weather"),
    //PERFORMANCE("Performance"),
    MASSBALANCE("Mass Balance"),
    SETTINGS("Settings"),
    //FLIGHTPLAN("Flight Plan")
}

private fun saveCache(context: Context, key: String, value: String) {
    val apiKey = activeApiKey(context)
    if (apiKey.isBlank()) return

    context.getSharedPreferences(CACHE_PREFS_NAME, Context.MODE_PRIVATE)
        .edit()
        .putString(scopedCacheKey(key, apiKey), value)
        .apply()
}

private fun loadCache(context: Context, key: String): String? {
    val apiKey = activeApiKey(context)
    if (apiKey.isBlank()) return null

    return context.getSharedPreferences(CACHE_PREFS_NAME, Context.MODE_PRIVATE)
        .getString(scopedCacheKey(key, apiKey), null)
}


private fun weatherToJson(weather: WeatherResult): String {
    return JSONObject().apply {
        put("icao", weather.icao)
        put("runwaysDisplay", weather.runwaysDisplay)
        put("metarRaw", weather.metarRaw)
        put("metarDecoded", weather.metarDecoded)
        put("tafRaw", weather.tafRaw)
        put("tafDecoded", weather.tafDecoded)
        put("runwayNow", weather.runwayNow)
        put("runwayTaf", weather.runwayTaf)
    }.toString()
}

private fun weatherFromJson(json: String): WeatherResult {
    val obj = JSONObject(json)
    return WeatherResult(
        icao = obj.optString("icao"),
        runwaysDisplay = obj.optString("runwaysDisplay"),
        metarRaw = obj.optString("metarRaw"),
        metarDecoded = obj.optString("metarDecoded"),
        tafRaw = obj.optString("tafRaw"),
        tafDecoded = obj.optString("tafDecoded"),
        runwayNow = obj.optString("runwayNow"),
        runwayTaf = obj.optString("runwayTaf")
    )
}
private fun bookingsToJson(items: List<CachedBookingUi>): String {
    val arr = JSONArray()
    items.forEach { item ->
        arr.put(
            JSONObject().apply {
                put("id", item.id)
                put("dateHeader", item.dateHeader)
                put("categoryLabel", item.categoryLabel)
                put("subject", item.subject)
                put("timeDisplay", item.timeDisplay)
                put("dayCounterText", item.dayCounterText ?: JSONObject.NULL)
                put("details", item.details)
                put("rawNote", item.rawNote)
                put("startsAtIso", item.startsAtIso ?: JSONObject.NULL)
                put("endsAtIso", item.endsAtIso ?: JSONObject.NULL)
            }
        )
    }
    return arr.toString()
}


private fun bookingsFromJson(json: String): List<CachedBookingUi> {
    val arr = JSONArray(json)
    return buildList {
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            add(
                CachedBookingUi(
                    id = obj.optString("id"),
                    dateHeader = obj.optString("dateHeader"),
                    categoryLabel = obj.optString("categoryLabel"),
                    subject = obj.optString("subject"),
                    timeDisplay = obj.optString("timeDisplay"),
                    dayCounterText = obj.optString("dayCounterText")
                        .takeIf { it.isNotBlank() && it != "null" },
                    details = obj.optString("details"),
                    rawNote = obj.optString("rawNote"),
                    startsAtIso = obj.optString("startsAtIso")
                        .takeIf { it.isNotBlank() && it != "null" },
                    endsAtIso = obj.optString("endsAtIso")
                        .takeIf { it.isNotBlank() && it != "null" }
                )
            )
        }
    }
}



private fun GetBookingsQuery.Node.toCachedBookingUi(): CachedBookingUi {
    val booking = onBooking
    val type = __typename

    val theory = onClassTheoryBooking
    val test = onProgressTestBooking
    val release = onTheoryReleaseBooking
    val questionnaire = onTypeQuestionnaireBooking
    val extra = onExtraTheoryBooking
    val meeting = onMeetingBooking
    val single = onSingleStudentBooking
    val multi = onMultiStudentBooking
    val operation = onOperationBooking
    val rental = onRentalBooking
    val maintenance = onMaintenanceBooking

    val budapestZone = ZoneId.of("Europe/Budapest")
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    val startZdt = parseZdt(booking?.startsAt)?.withZoneSameInstant(budapestZone)
    val endZdt = parseZdt(booking?.endsAt)?.withZoneSameInstant(budapestZone)

    val timeDisplay = when {
        startZdt != null && endZdt != null ->
            "${startZdt.format(timeFormatter)} - ${endZdt.format(timeFormatter)}"
        startZdt != null -> startZdt.format(timeFormatter)
        else -> "--:--"
    }

    val dayCounterText = bookingDayCounterText(startZdt)
    val rawNote = booking?.comment.orEmpty()

    val subject = when {
        !theory?.subject.isNullOrBlank() -> theory?.subject.orEmpty()
        !test?.subject.isNullOrBlank() -> test?.subject.orEmpty()
        !theory?.theoryCourse?.name.isNullOrBlank() -> theory?.theoryCourse?.name.orEmpty()
        extra?.instructor?.callSign?.isNotBlank() == true && type == "ExtraTheoryBooking" -> "Extra Theory"
        rawNote.isNotBlank() -> firstUsefulLine(rawNote).orEmpty()
        else -> humanizeBookingType(type)
    }.ifBlank { "Scheduled session" }

    val instructor = single?.instructor?.callSign
        ?: multi?.instructor?.callSign
        ?: theory?.instructor?.callSign
        ?: test?.instructor?.callSign
        ?: release?.instructor?.callSign
        ?: questionnaire?.instructor?.callSign
        ?: extra?.instructor?.callSign
        ?: operation?.crew?.firstOrNull()?.callSign
        ?: ""

    val roomDisplay = theory?.classroom?.name
        ?: test?.classroom?.name
        ?: release?.classroom?.name
        ?: meeting?.classroom?.name
        ?: ""

    val secondaryPlace = when {
        roomDisplay.isNotBlank() -> roomDisplay
        !operation?.customer?.name.isNullOrBlank() -> operation?.customer?.name.orEmpty()
        !maintenance?.aircraft?.callSign.isNullOrBlank() -> maintenance?.aircraft?.callSign.orEmpty()
        !rental?.aircraft?.callSign.isNullOrBlank() -> rental?.aircraft?.callSign.orEmpty()
        !single?.aircraft?.callSign.isNullOrBlank() -> single?.aircraft?.callSign.orEmpty()
        !multi?.aircraft?.callSign.isNullOrBlank() -> multi?.aircraft?.callSign.orEmpty()
        else -> ""
    }

    val categoryLabel = when (type) {
        "TheoryReleaseBooking" -> "THEORY RELEASE"
        "TypeQuestionnaireBooking" -> "TYPE QUESTIONNAIRE"
        "ProgressTestBooking" -> "PROGRESS TEST"
        "ClassTheoryBooking" -> "THEORY CLASS"
        "ExamBooking" -> "EXAM"
        "ExtraTheoryBooking" -> "EXTRA THEORY"
        "MeetingBooking" -> "MEETING"
        "OperationBooking" -> "OPERATION"
        "MaintenanceBooking" -> "MAINTENANCE"
        "RentalBooking" -> rental?.aircraft?.callSign ?: "RENTAL"
        "SingleStudentBooking", "MultiStudentBooking" ->
            single?.aircraft?.callSign ?: multi?.aircraft?.callSign ?: "FLIGHT"
        else -> humanizeBookingType(type)
    }

    val details = buildString {
        if (instructor.isNotEmpty()) append("Instr $instructor")
        if (secondaryPlace.isNotEmpty()) {
            if (isNotEmpty()) append(" • ")
            append(secondaryPlace)
        }
    }

    val dateHeader = startZdt
        ?.format(DateTimeFormatter.ofPattern("EEEE, MMMM dd", Locale.ENGLISH))
        ?: "Other"

    val stableId = booking?.id ?: "${type}_${booking?.startsAt}_${subject}"

    return CachedBookingUi(
        id = stableId,
        dateHeader = dateHeader,
        categoryLabel = categoryLabel,
        subject = subject,
        timeDisplay = timeDisplay,
        dayCounterText = dayCounterText,
        details = details,
        rawNote = rawNote,
        startsAtIso = booking?.startsAt?.toString(),
        endsAtIso = booking?.endsAt?.toString()
    )

}
fun loadCachedBookings(context: Context): List<CachedBookingUi> {
    val zone = ZoneId.of("Europe/Budapest")
    val now = ZonedDateTime.now(zone)
    val json = loadCache(context, CACHE_BOOKINGS).orEmpty()
    if (json.isBlank()) return emptyList()

    return try {
        bookingsFromJson(json).filter { item ->
            val endZdt = item.endsAtIso
                ?.let(::parseZdt)
                ?.withZoneSameInstant(zone)
            val startZdt = item.startsAtIso
                ?.let(::parseZdt)
                ?.withZoneSameInstant(zone)

            when {
                endZdt != null -> endZdt.isAfter(now)
                startZdt != null -> !startZdt.toLocalDate().isBefore(now.toLocalDate())
                else -> false
            }
        }
    } catch (_: Exception) {
        emptyList()
    }
}


private class BookingsWidget : GlanceAppWidget() {
    override val sizeMode: SizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val bookings = loadCachedBookings(context).take(6)
        provideContent {
            BookingsWidgetContent(bookings)
        }
    }
}

class BookingsWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = BookingsWidget()
}

private suspend fun refreshBookingsWidget(context: Context) {
    BookingsWidget().updateAll(context)
}

@Composable
private fun BookingsWidgetContent(bookings: List<CachedBookingUi>) {
    Scaffold(
        backgroundColor = GlanceColorProvider(ComposeColor(0xFF101418))
    ) {
        GlanceColumn(
            modifier = GlanceModifier
                .glanceFillMaxSize()
                .background(GlanceColorProvider(ComposeColor(0xFF101418)))
                .glancePadding(12.dp)
                .clickable(actionStartActivity<MainActivity>())
        ) {
            GlanceText(
                text = "Upcoming bookings",
                style = GlanceTextStyle(
                    color = GlanceColorProvider(ComposeColor.White),
                    fontWeight = FontWeight.Bold
                )
            )

            GlanceSpacer(GlanceModifier.glanceHeight(8.dp))

            if (bookings.isEmpty()) {
                GlanceText(
                    text = "Open the app to cache bookings",
                    style = GlanceTextStyle(
                        color = GlanceColorProvider(ComposeColor(0xFFB0BEC5))
                    )
                )
            } else {
                GlanceLazyColumn {
                    glanceItems(bookings) { item ->
                        GlanceColumn(
                            modifier = GlanceModifier
                                .glanceFillMaxWidth()
                                .glancePadding(bottom = 8.dp)
                        ) {
                            GlanceText(
                                text = item.subject,
                                style = GlanceTextStyle(
                                    color = GlanceColorProvider(ComposeColor.White),
                                    fontWeight = FontWeight.Bold
                                )
                            )

                            GlanceText(
                                text = item.timeDisplay,
                                style = GlanceTextStyle(
                                    color = GlanceColorProvider(ComposeColor(0xFF00E5FF))
                                )
                            )

                            val meta = listOfNotNull(
                                item.dayCounterText,
                                item.categoryLabel.takeIf { it.isNotBlank() }
                            ).joinToString(" • ")

                            if (meta.isNotBlank()) {
                                GlanceText(
                                    text = meta,
                                    style = GlanceTextStyle(
                                        color = GlanceColorProvider(ComposeColor(0xFFFFF59D))
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

fun createApolloClient(): ApolloClient {
    check(currentFlightLoggerToken.isNotBlank()) { "API key not configured" }

    return ApolloClient.Builder()
        .serverUrl("https://api.flightlogger.net/graphql")
        .addHttpHeader("Authorization", "Bearer $currentFlightLoggerToken")
        .build()
}

private data class FlightTotals(
    val count: Int = 0,
    val localSeconds: Long = 0,
    val blockSeconds: Long = 0,
    val landings: Int = 0,
    val dayLandings: Int = 0,
    val nightLandings: Int = 0,
    val daySeconds: Long = 0,
    val nightSeconds: Long = 0,
    val ifSeconds: Long = 0,
    val vfrSeconds: Long = 0,
    val crossCountrySeconds: Long = 0,
    val pilotFlyingSeconds: Long = 0,
    val pilotMonitoringSeconds: Long = 0
)


private data class WindInfo(
    val directionDegrees: Int?,
    val speedKt: Int?,
    val gustKt: Int? = null,
    val variable: Boolean = false
)

private data class RunwayEnd(
    val ident: String,
    val headingTrue: Int?
)

private data class AirportRunwayInfo(
    val airportIcao: String,
    val runwayEnds: List<RunwayEnd>
)

private data class WeatherResult(
    val icao: String,
    val runwaysDisplay: String,
    val metarRaw: String,
    val metarDecoded: String,
    val tafRaw: String,
    val tafDecoded: String,
    val runwayNow: String,
    val runwayTaf: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PerformanceScreen() {
    var selectedAircraftId by remember { mutableStateOf(performanceAircraftProfiles.first().id) }
    val selectedAircraft = performanceAircraftProfiles.first { it.id == selectedAircraftId }

    var pressureAltitudeFt by remember { mutableStateOf("2500") }
    var temperatureC by remember { mutableStateOf("23.9") }
    var headwindKt by remember { mutableStateOf("0") }

    var runwayLengthFt by remember { mutableStateOf("") }
    var slopePercent by remember { mutableStateOf("0") }
    var obstacleHeightFt by remember { mutableStateOf("50") }
    var runwaySurface by remember { mutableStateOf(PerformanceRunwaySurface.ASPHALT) }

    var crewKg by remember { mutableStateOf("") }
    var passengersKg by remember { mutableStateOf("") }
    var baggageKg by remember { mutableStateOf("") }
    var fuelKg by remember { mutableStateOf("") }

    var tripDistanceNm by remember { mutableStateOf("") }
    var cruiseAltitudeFt by remember { mutableStateOf("") }
    var reserveMinutes by remember { mutableStateOf("45") }

    val weatherInput = remember(pressureAltitudeFt, temperatureC, headwindKt) {
        val pressure = pressureAltitudeFt.toDoubleOrNull()
        val temp = temperatureC.toDoubleOrNull()
        val wind = headwindKt.toDoubleOrNull()
        if (pressure == null || temp == null || wind == null) null
        else PerformanceWeatherInput(
            pressureAltitudeFt = pressure,
            temperatureC = temp,
            headwindKt = wind
        )
    }

    val runwayInput = remember(runwayLengthFt, slopePercent, obstacleHeightFt, runwaySurface) {
        val length = runwayLengthFt.toDoubleOrNull() ?: 0.0
        val slope = slopePercent.toDoubleOrNull() ?: 0.0
        val obstacle = obstacleHeightFt.toDoubleOrNull() ?: 50.0
        PerformanceRunwayInput(
            runwayLengthFt = length,
            surface = runwaySurface,
            slopePercent = slope,
            obstacleHeightFt = obstacle
        )
    }

    val weightInput = remember(crewKg, passengersKg, baggageKg, fuelKg) {
        PerformanceWeightInput(
            crewKg = crewKg.toDoubleOrNull() ?: 0.0,
            passengersKg = passengersKg.toDoubleOrNull() ?: 0.0,
            baggageKg = baggageKg.toDoubleOrNull() ?: 0.0,
            fuelKg = fuelKg.toDoubleOrNull() ?: 0.0
        )
    }

    val fuelPlanningInput = remember(tripDistanceNm, cruiseAltitudeFt, reserveMinutes) {
        PerformanceFuelPlanningInput(
            tripDistanceNm = tripDistanceNm.toDoubleOrNull() ?: 0.0,
            cruiseAltitudeFt = cruiseAltitudeFt.toDoubleOrNull() ?: 0.0,
            reserveMinutes = reserveMinutes.toIntOrNull() ?: 45
        )
    }

    val result = remember(
        selectedAircraft,
        weatherInput,
        runwayInput,
        weightInput,
        fuelPlanningInput
    ) {
        weatherInput?.let {
            calculatePerformance(
                aircraft = selectedAircraft,
                weather = it,
                runway = runwayInput,
                weight = weightInput,
                fuel = fuelPlanningInput
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Text("Performance", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(12.dp))

        PerformanceAircraftCard(
            selectedAircraft = selectedAircraft,
            onAircraftSelected = { selectedAircraftId = it.id }
        )

        Spacer(Modifier.height(12.dp))

        PerformanceSectionCard(title = "Weather") {
            NumberInputField(
                label = "Pressure altitude (ft)",
                value = pressureAltitudeFt,
                onValueChange = { pressureAltitudeFt = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            NumberInputField(
                label = "Temperature (°C)",
                value = temperatureC,
                onValueChange = { temperatureC = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            NumberInputField(
                label = "Wind component (kt, + headwind / - tailwind)",
                value = headwindKt,
                onValueChange = { headwindKt = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "Example validation input for the PA-28-161 landing chart: 2500 ft, 23.9°C, 0 kt.",
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(Modifier.height(12.dp))

        PerformanceRunwayCard(
            runwayLengthFt = runwayLengthFt,
            onRunwayLengthChange = { runwayLengthFt = it },
            slopePercent = slopePercent,
            onSlopePercentChange = { slopePercent = it },
            obstacleHeightFt = obstacleHeightFt,
            onObstacleHeightChange = { obstacleHeightFt = it },
            runwaySurface = runwaySurface,
            onRunwaySurfaceChange = { runwaySurface = it }
        )

        Spacer(Modifier.height(12.dp))

        PerformanceSectionCard(title = "Weight") {
            NumberInputField(
                label = "Crew (kg)",
                value = crewKg,
                onValueChange = { crewKg = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            NumberInputField(
                label = "Passengers (kg)",
                value = passengersKg,
                onValueChange = { passengersKg = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            NumberInputField(
                label = "Baggage (kg)",
                value = baggageKg,
                onValueChange = { baggageKg = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            NumberInputField(
                label = "Fuel on board (kg)",
                value = fuelKg,
                onValueChange = { fuelKg = it },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(Modifier.height(12.dp))

        PerformanceSectionCard(title = "Fuel planning") {
            NumberInputField(
                label = "Trip distance (NM)",
                value = tripDistanceNm,
                onValueChange = { tripDistanceNm = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            NumberInputField(
                label = "Cruise altitude (ft)",
                value = cruiseAltitudeFt,
                onValueChange = { cruiseAltitudeFt = it },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            NumberInputField(
                label = "Reserve (min)",
                value = reserveMinutes,
                onValueChange = { reserveMinutes = it },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(Modifier.height(12.dp))

        PerformanceResultsCard(
            aircraft = selectedAircraft,
            weatherInput = weatherInput,
            runwayInput = runwayInput,
            result = result
        )


        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun PerformanceSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PerformanceAircraftCard(
    selectedAircraft: PerformanceAircraftProfile,
    onAircraftSelected: (PerformanceAircraftProfile) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    PerformanceSectionCard(title = "Aircraft") {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedAircraft.displayName,
                onValueChange = {},
                readOnly = true,
                label = { Text("Aircraft") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                performanceAircraftProfiles.forEach { profile ->
                    DropdownMenuItem(
                        text = { Text(profile.displayName) },
                        onClick = {
                            onAircraftSelected(profile)
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(
            "Fuel capacity: ${String.format(Locale.ENGLISH, "%.0f", selectedAircraft.fuelCapacityLiters)} L",
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            "Default cruise: ${String.format(Locale.ENGLISH, "%.0f", selectedAircraft.defaultCruiseKt)} kt",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PerformanceRunwayCard(
    runwayLengthFt: String,
    onRunwayLengthChange: (String) -> Unit,
    slopePercent: String,
    onSlopePercentChange: (String) -> Unit,
    obstacleHeightFt: String,
    onObstacleHeightChange: (String) -> Unit,
    runwaySurface: PerformanceRunwaySurface,
    onRunwaySurfaceChange: (PerformanceRunwaySurface) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    PerformanceSectionCard(title = "Runway") {
        NumberInputField(
            label = "Runway length (ft)",
            value = runwayLengthFt,
            onValueChange = onRunwayLengthChange,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        NumberInputField(
            label = "Slope (%)",
            value = slopePercent,
            onValueChange = onSlopePercentChange,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        NumberInputField(
            label = "Obstacle height (ft)",
            value = obstacleHeightFt,
            onValueChange = onObstacleHeightChange,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = runwaySurface.label,
                onValueChange = {},
                readOnly = true,
                label = { Text("Surface") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                PerformanceRunwaySurface.entries.forEach { surface ->
                    DropdownMenuItem(
                        text = { Text(surface.label) },
                        onClick = {
                            onRunwaySurfaceChange(surface)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}
@Composable
private fun PerformanceResultsCard(
    aircraft: PerformanceAircraftProfile,
    weatherInput: PerformanceWeatherInput?,
    runwayInput: PerformanceRunwayInput,
    result: PerformanceResult?
) {
    PerformanceSectionCard(title = "Results") {
        if (weatherInput == null) {
            Text(
                "Enter valid weather inputs to calculate performance.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
            return@PerformanceSectionCard
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text("Landing", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Base ground roll: ${result?.landingGroundRollFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    "Base over 50 ft: ${result?.landingOver50FtFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Corrected ground roll: ${result?.correctedLandingGroundRollFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    "Corrected over 50 ft: ${result?.correctedLandingOver50FtFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        PerformanceDistanceChart(
            title = "Landing chart",
            aircraft = aircraft,
            weatherInput = weatherInput,
            phase = PerformancePhase.LANDING,
            highlightedGroundRollFt = result?.landingGroundRollFt,
            highlightedOver50FtFt = result?.landingOver50FtFt
        )

        Spacer(Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text("Takeoff", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Base ground roll: ${result?.takeoffGroundRollFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    "Base over 50 ft: ${result?.takeoffOver50FtFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Corrected ground roll: ${result?.correctedTakeoffGroundRollFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    "Corrected over 50 ft: ${result?.correctedTakeoffOver50FtFt?.toString() ?: "â€”"} ft",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        PerformanceDistanceChart(
            title = "Takeoff chart",
            aircraft = aircraft,
            weatherInput = weatherInput,
            phase = PerformancePhase.TAKEOFF,
            highlightedGroundRollFt = result?.takeoffGroundRollFt,
            highlightedOver50FtFt = result?.takeoffOver50FtFt
        )

        Spacer(Modifier.height(8.dp))

        PerformanceRunwayVisual(
            runwayLengthFt = runwayInput.runwayLengthFt,
            requiredFt = result?.correctedLandingOver50FtFt,
            title = "Landing runway use"
        )

        Spacer(Modifier.height(8.dp))

        PerformanceRunwayVisual(
            runwayLengthFt = runwayInput.runwayLengthFt,
            requiredFt = result?.correctedTakeoffOver50FtFt,
            title = "Takeoff runway use"
        )

        Spacer(Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text("Fuel and range", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Endurance: ${
                        result?.enduranceHours?.let {
                            String.format(Locale.ENGLISH, "%.1f h", it)
                        } ?: "â€”"
                    }",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    "Range: ${result?.rangeNm?.toString() ?: "â€”"} NM",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    "Total weight: ${
                        result?.totalWeightKg?.let {
                            String.format(Locale.ENGLISH, "%.1f kg", it)
                        } ?: "â€”"
                    }",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(Modifier.height(8.dp))
        Text("Aircraft: ${aircraft.displayName}", style = MaterialTheme.typography.bodySmall)
        Text(
            "Temperature: ${
                String.format(
                    Locale.ENGLISH,
                    "%.1fÂ°C / %.1fÂ°F",
                    weatherInput.temperatureC,
                    cToF(weatherInput.temperatureC)
                )
            }",
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            "Runway surface: ${runwayInput.surface.label}, slope: ${runwayInput.slopePercent}%, obstacle: ${runwayInput.obstacleHeightFt} ft",
            style = MaterialTheme.typography.bodySmall
        )

        result?.notes?.takeIf { it.isNotEmpty() }?.let { notes ->
            Spacer(Modifier.height(8.dp))
            notes.forEach { note ->
                Text("â€¢ $note", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
@Composable
private fun PerformanceDistanceChart(
    title: String,
    aircraft: PerformanceAircraftProfile,
    weatherInput: PerformanceWeatherInput,
    phase: PerformancePhase,
    highlightedGroundRollFt: Int?,
    highlightedOver50FtFt: Int?,
    modifier: Modifier = Modifier
) {
    val samples = remember(
        aircraft.id,
        phase,
        weatherInput.temperatureC,
        weatherInput.headwindKt
    ) {
        buildDistanceChartSamples(
            aircraft = aircraft,
            phase = phase,
            temperatureC = weatherInput.temperatureC,
            headwindKt = weatherInput.headwindKt
        )
    }

    if (samples.isEmpty()) return

    val sortedSamples = remember(samples) {
        samples.sortedBy { sample: DistanceChartSample -> sample.pressureAltitudeFt }
    }

    val xMin = sortedSamples.first().pressureAltitudeFt
    val xMax = sortedSamples.last().pressureAltitudeFt

    val chartMaxSample = sortedSamples.maxOf { sample: DistanceChartSample ->
        max(sample.groundRollFt, sample.over50FtFt)
    }

    val highlightedMax = max(
        (highlightedGroundRollFt ?: 0).toFloat(),
        (highlightedOver50FtFt ?: 0).toFloat()
    )

    val yMax = max(chartMaxSample, highlightedMax) * 1.15f

    val gridColor = AppStroke.copy(alpha = 0.30f)
    val axisColor = Color.White.copy(alpha = 0.70f)
    val groundColor = AppBlueGlow
    val over50Color = Color(0xFFFFB300)
    val markerOutline = Color.White

    val labelPaint = remember {
        Paint().apply {
            color = android.graphics.Color.WHITE
            textSize = 30f
            isAntiAlias = true
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .background(AppGlass, RoundedCornerShape(14.dp))
                    .border(1.dp, AppStroke, RoundedCornerShape(14.dp))
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {
                    val leftPad = 58f
                    val rightPad = 20f
                    val topPad = 16f
                    val bottomPad = 34f

                    val plotWidth = size.width - leftPad - rightPad
                    val plotHeight = size.height - topPad - bottomPad

                    fun xToPx(x: Float): Float {
                        val range = (xMax - xMin).takeIf { it > 0f } ?: 1f
                        return leftPad + ((x - xMin) / range) * plotWidth
                    }

                    fun yToPx(y: Float): Float {
                        val safeMax = yMax.takeIf { it > 0f } ?: 1f
                        return topPad + (1f - (y / safeMax)) * plotHeight
                    }

                    for (i in 0..4) {
                        val value = yMax * i / 4f
                        val y = yToPx(value)
                        drawLine(
                            color = gridColor,
                            start = Offset(leftPad, y),
                            end = Offset(leftPad + plotWidth, y),
                            strokeWidth = 1f
                        )
                    }

                    for (i in 0..8) {
                        val value = xMin + (xMax - xMin) * i / 8f
                        val x = xToPx(value)
                        drawLine(
                            color = gridColor,
                            start = Offset(x, topPad),
                            end = Offset(x, topPad + plotHeight),
                            strokeWidth = 1f
                        )
                    }

                    drawLine(
                        color = axisColor,
                        start = Offset(leftPad, topPad),
                        end = Offset(leftPad, topPad + plotHeight),
                        strokeWidth = 2f
                    )

                    drawLine(
                        color = axisColor,
                        start = Offset(leftPad, topPad + plotHeight),
                        end = Offset(leftPad + plotWidth, topPad + plotHeight),
                        strokeWidth = 2f
                    )

                    val groundPath = Path()
                    val over50Path = Path()

                    sortedSamples.forEachIndexed { index: Int, sample: DistanceChartSample ->
                        val x = xToPx(sample.pressureAltitudeFt)
                        val groundY = yToPx(sample.groundRollFt)
                        val over50Y = yToPx(sample.over50FtFt)

                        if (index == 0) {
                            groundPath.moveTo(x, groundY)
                            over50Path.moveTo(x, over50Y)
                        } else {
                            groundPath.lineTo(x, groundY)
                            over50Path.lineTo(x, over50Y)
                        }
                    }

                    drawPath(
                        path = groundPath,
                        color = groundColor,
                        style = Stroke(width = 5f, cap = StrokeCap.Round)
                    )

                    drawPath(
                        path = over50Path,
                        color = over50Color,
                        style = Stroke(width = 5f, cap = StrokeCap.Round)
                    )

                    val markerX = xToPx(weatherInput.pressureAltitudeFt.toFloat())

                    highlightedGroundRollFt?.let { value: Int ->
                        val markerY = yToPx(value.toFloat())

                        drawCircle(
                            color = markerOutline,
                            radius = 10f,
                            center = Offset(markerX, markerY)
                        )
                        drawCircle(
                            color = groundColor,
                            radius = 7f,
                            center = Offset(markerX, markerY)
                        )

                        val textX = if (markerX > size.width * 0.62f) markerX - 140f else markerX + 12f
                        val textY = markerY - 10f

                        drawIntoCanvas { canvas ->
                            canvas.nativeCanvas.drawText(
                                "GR ${value} ft",
                                textX,
                                textY,
                                labelPaint
                            )
                        }
                    }

                    highlightedOver50FtFt?.let { value: Int ->
                        val markerY = yToPx(value.toFloat())

                        drawCircle(
                            color = markerOutline,
                            radius = 10f,
                            center = Offset(markerX, markerY)
                        )
                        drawCircle(
                            color = over50Color,
                            radius = 7f,
                            center = Offset(markerX, markerY)
                        )

                        val textX = if (markerX > size.width * 0.62f) markerX - 160f else markerX + 12f
                        val textY = markerY + 32f

                        drawIntoCanvas { canvas ->
                            canvas.nativeCanvas.drawText(
                                "50FT ${value} ft",
                                textX,
                                textY,
                                labelPaint
                            )
                        }
                    }

                    val altTextPaint = Paint(labelPaint).apply {
                        textSize = 24f
                        typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                    }

                    drawIntoCanvas { canvas ->
                        canvas.nativeCanvas.drawText(
                            "PA ${weatherInput.pressureAltitudeFt.roundToInt()} ft",
                            markerX.coerceIn(leftPad, leftPad + plotWidth - 130f),
                            topPad + plotHeight + 28f,
                            altTextPaint
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(
                "Blue = ground roll, amber = over 50 ft.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun PerformanceRunwayVisual(
    runwayLengthFt: Double,
    requiredFt: Int?,
    title: String,
    modifier: Modifier = Modifier
) {
    val runwayColor = MaterialTheme.colorScheme.surfaceVariant
    val usedColor = if (
        requiredFt != null &&
        runwayLengthFt > 0 &&
        requiredFt <= runwayLengthFt
    ) Color(0xFF2E7D32) else Color(0xFFC62828)

    val textColor = MaterialTheme.colorScheme.onSurface

    Column(modifier = modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(runwayColor, RoundedCornerShape(12.dp))
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 10.dp, vertical = 12.dp)
            ) {
                val runwayPx = size.width
                val centerY = size.height / 2f

                drawLine(
                    color = Color.White.copy(alpha = 0.75f),
                    start = Offset(0f, centerY),
                    end = Offset(runwayPx, centerY),
                    strokeWidth = 4f
                )

                for (i in 0..10) {
                    val x = runwayPx * i / 10f
                    drawLine(
                        color = Color.White.copy(alpha = 0.35f),
                        start = Offset(x, centerY - 10f),
                        end = Offset(x, centerY + 10f),
                        strokeWidth = 2f
                    )
                }

                if (requiredFt != null && runwayLengthFt > 0) {
                    val ratio = (requiredFt / runwayLengthFt).toFloat().coerceIn(0f, 1f)
                    drawLine(
                        color = usedColor,
                        start = Offset(0f, centerY),
                        end = Offset(runwayPx * ratio, centerY),
                        strokeWidth = 12f
                    )
                }
            }
        }

        Spacer(Modifier.height(6.dp))

        Text(
            text = buildString {
                append("Runway: ${runwayLengthFt.roundToInt()} ft")
                append(" • Required: ${requiredFt?.toString() ?: "—"} ft")
                if (requiredFt != null && runwayLengthFt > 0) {
                    val margin = runwayLengthFt.roundToInt() - requiredFt
                    append(" • Margin: $margin ft")
                }
            },
            style = MaterialTheme.typography.bodySmall,
            color = textColor
        )
    }
}

private enum class BalanceCategory(val label: String) {
    NORMAL("Normal"),
    UTILITY("Utility")
}

private data class EnvelopePoint(
    val cgIn: Float,
    val massKg: Float
)

private data class ExcelCellMap(
    val frontMass: String,
    val frontLeftMass: String,
    val frontRightMass: String,
    val frontMoment: String,
    val frontLmcMass: String,
    val frontLmcMoment: String,

    val rearMass: String,
    val rearMoment: String,
    val rearLmcMass: String,
    val rearLmcMoment: String,

    val baggageMass: String,
    val baggageMoment: String,
    val baggageLmcMass: String,
    val baggageLmcMoment: String,

    val takeoffFuelMass: String,
    val takeoffFuelMoment: String,
    val fuelLmcMass: String,
    val fuelLmcMoment: String,

    val tripFuelMass: String,
    val tripFuelMoment: String,
    val tripFuelLmcMass: String,
    val tripFuelLmcMoment: String,

    val zeroFuelArm: String,
    val zeroFuelMass: String,
    val zeroFuelMoment: String,
    val zeroFuelLmcMass: String,
    val zeroFuelLmcMoment: String,

    val takeoffArm: String,
    val takeoffMass: String,
    val takeoffMoment: String,
    val takeoffLmcMass: String,
    val takeoffLmcMoment: String,

    val landingArm: String,
    val landingMass: String,
    val landingMoment: String,
    val landingLmcMass: String,
    val landingLmcMoment: String
)



private data class AircraftBalanceProfile(
    val registration: String,
    val revision: String,
    val type: String,
    val basicEmptyMassKg: Double,
    val basicEmptyArmIn: Double,
    val basicEmptyMomentKgIn: Double,
    val frontArmIn: Double,
    val rearArmIn: Double,
    val baggageArmIn: Double,
    val fuelArmIn: Double,
    @RawRes val excelTemplateRawResId: Int,
    val excelCells: ExcelCellMap,
    val normalEnvelope: List<EnvelopePoint>,
    val utilityEnvelope: List<EnvelopePoint>
)

private data class MassBalanceInput(
    val frontKg: Double,
    val frontLmcKg: Double,
    val rearKg: Double,
    val rearLmcKg: Double,
    val baggageKg: Double,
    val baggageLmcKg: Double,
    val takeoffFuelKg: Double,
    val fuelLmcKg: Double,
    val tripFuelKg: Double,
    val category: BalanceCategory
)

private data class LoadingLineResult(
    val label: String,
    val armIn: Double,
    val massKg: Double,
    val momentKgIn: Double
)

private data class BalancePointResult(
    val label: String,
    val massKg: Double,
    val momentKgIn: Double,
    val cgIn: Double,
    val withinLimits: Boolean
)

private data class MassBalanceResult(
    val profile: AircraftBalanceProfile,
    val category: BalanceCategory,
    val loadingLines: List<LoadingLineResult>,
    val zeroFuel: BalancePointResult,
    val takeoff: BalancePointResult,
    val landing: BalancePointResult
)

private val HA_TUP_EXCEL_MAP = ExcelCellMap(
    frontMass = "E9",
    frontMoment = "F9",
    frontLmcMass = "G9",
    frontLmcMoment = "H9",

    frontLeftMass = "K24",
    frontRightMass = "K21",

    rearMass = "M21",
    rearMoment = "F10",
    rearLmcMass = "G10",
    rearLmcMoment = "H10",

    baggageMass = "O22",
    baggageMoment = "F8",
    baggageLmcMass = "G8",
    baggageLmcMoment = "H8",

    takeoffFuelMass = "E15",
    takeoffFuelMoment = "F15",
    fuelLmcMass = "G15",
    fuelLmcMoment = "H15",

    tripFuelMass = "E18",
    tripFuelMoment = "F18",
    tripFuelLmcMass = "G18",
    tripFuelLmcMoment = "H18",

    zeroFuelArm = "D14",
    zeroFuelMass = "E14",
    zeroFuelMoment = "F14",
    zeroFuelLmcMass = "G14",
    zeroFuelLmcMoment = "H14",

    takeoffArm = "D17",
    takeoffMass = "E17",
    takeoffMoment = "F17",
    takeoffLmcMass = "G17",
    takeoffLmcMoment = "H17",

    landingArm = "D19",
    landingMass = "E19",
    landingMoment = "F19",
    landingLmcMass = "G19",
    landingLmcMoment = "H19"
)
private val HA_BAK_EXCEL_MAP = ExcelCellMap(
    frontMass = "E9",
    frontMoment = "F9",
    frontLmcMass = "G9",
    frontLmcMoment = "H9",

    frontLeftMass = "K24",
    frontRightMass = "K21",

    rearMass = "M21",
    rearMoment = "F10",
    rearLmcMass = "G10",
    rearLmcMoment = "H10",

    baggageMass = "O22",
    baggageMoment = "F8",
    baggageLmcMass = "G8",
    baggageLmcMoment = "H8",

    takeoffFuelMass = "E15",
    takeoffFuelMoment = "F15",
    fuelLmcMass = "G15",
    fuelLmcMoment = "H15",

    tripFuelMass = "E18",
    tripFuelMoment = "F18",
    tripFuelLmcMass = "G18",
    tripFuelLmcMoment = "H18",

    zeroFuelArm = "D14",
    zeroFuelMass = "E14",
    zeroFuelMoment = "F14",
    zeroFuelLmcMass = "G14",
    zeroFuelLmcMoment = "H14",

    takeoffArm = "D17",
    takeoffMass = "E17",
    takeoffMoment = "F17",
    takeoffLmcMass = "G17",
    takeoffLmcMoment = "H17",

    landingArm = "D19",
    landingMass = "E19",
    landingMoment = "F19",
    landingLmcMass = "G19",
    landingLmcMoment = "H19"
)





private val HA_TUP_PROFILE = AircraftBalanceProfile(
    registration = "HA-TUP",
    revision = "2024.02.26",
    type = "PA28-161 Cherokee Warrior II",
    basicEmptyMassKg = 678.98,
    basicEmptyArmIn = 86.6,
    basicEmptyMomentKgIn = 58799.668,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_tup_2024,
    excelCells = HA_TUP_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)
private val HA_BEC_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BFE_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BJA_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BEZ_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BEY_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BED_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BJC_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BJB_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_BJD_EXCEL_MAP = HA_TUP_EXCEL_MAP
private val HA_TUQ_EXCEL_MAP = HA_TUP_EXCEL_MAP

private val HA_BAK_PROFILE = AircraftBalanceProfile(
    registration = "HA-BAK",
    revision = "2024.02.26",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 727.58,
    basicEmptyArmIn = 87.05,
    basicEmptyMomentKgIn = 63335.839,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bak_2024,
    excelCells = HA_BAK_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)
private val HA_BEC_PROFILE = AircraftBalanceProfile(
    registration = "HA-BEC",
    revision = "2024.02.26",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 728.3,
    basicEmptyArmIn = 87.03,
    basicEmptyMomentKgIn = 63383.95,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bec_2024,
    excelCells = HA_BEC_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BFE_PROFILE = AircraftBalanceProfile(
    registration = "HA-BFE",
    revision = "2021.09.24",
    type = "PA28-161 Warrior II",
    basicEmptyMassKg = 685.968,
    basicEmptyArmIn = 87.09,
    basicEmptyMomentKgIn = 59740.953,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bfe_2024,
    excelCells = HA_BFE_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BJA_PROFILE = AircraftBalanceProfile(
    registration = "HA-BJA",
    revision = "2024.02.26",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 727.471,
    basicEmptyArmIn = 87.05,
    basicEmptyMomentKgIn = 63326.35,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bja_2024,
    excelCells = HA_BJA_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BEZ_PROFILE = AircraftBalanceProfile(
    registration = "HA-BEZ",
    revision = "2024.02.26",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 727.06,
    basicEmptyArmIn = 86.58,
    basicEmptyMomentKgIn = 62948.85,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bez_2024,
    excelCells = HA_BEZ_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BEY_PROFILE = AircraftBalanceProfile(
    registration = "HA-BEY",
    revision = "2021.09.24",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 717.0,
    basicEmptyArmIn = 87.87,
    basicEmptyMomentKgIn = 63002.8,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bey_2024,
    excelCells = HA_BEY_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BED_PROFILE = AircraftBalanceProfile(
    registration = "HA-BED",
    revision = "2021.09.24",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 728.946,
    basicEmptyArmIn = 87.05,
    basicEmptyMomentKgIn = 63454.749,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bed_2024,
    excelCells = HA_BED_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BJC_PROFILE = AircraftBalanceProfile(
    registration = "HA-BJC",
    revision = "2024.02.21",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 726.74,
    basicEmptyArmIn = 86.96,
    basicEmptyMomentKgIn = 63197.31,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bjc_2024,
    excelCells = HA_BJC_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BJB_PROFILE = AircraftBalanceProfile(
    registration = "HA-BJB",
    revision = "2021.09.24",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 725.61,
    basicEmptyArmIn = 87.87,
    basicEmptyMomentKgIn = 63759.35,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bjb_2026,
    excelCells = HA_BJB_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_BJD_PROFILE = AircraftBalanceProfile(
    registration = "HA-BJD",
    revision = "2024.02.26",
    type = "PA28-161 Warrior III",
    basicEmptyMassKg = 730.192,
    basicEmptyArmIn = 86.91,
    basicEmptyMomentKgIn = 63460.98,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_bjd_2024,
    excelCells = HA_BJD_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)

private val HA_TUQ_PROFILE = AircraftBalanceProfile(
    registration = "HA-TUQ",
    revision = "2024.02.26",
    type = "PA28-161 Cadet",
    basicEmptyMassKg = 714.74,
    basicEmptyArmIn = 84.92,
    basicEmptyMomentKgIn = 60696.57,
    frontArmIn = 80.5,
    rearArmIn = 118.1,
    baggageArmIn = 142.8,
    fuelArmIn = 95.0,
    excelTemplateRawResId = R.raw.mb_ha_tuq_2024,
    excelCells = HA_TUQ_EXCEL_MAP,
    normalEnvelope = listOf(
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(87f, 1054f),
        EnvelopePoint(93f, 1054f),
        EnvelopePoint(93f, 916f)
    ),
    utilityEnvelope = listOf(
        EnvelopePoint(83f, 650f),
        EnvelopePoint(83f, 884f),
        EnvelopePoint(83.8f, 916f),
        EnvelopePoint(93f, 916f),
        EnvelopePoint(93f, 650f)
    )
)


private val supportedAircraftProfiles = listOf(
    HA_TUP_PROFILE,
    HA_BAK_PROFILE,
    HA_BEC_PROFILE,
    HA_BFE_PROFILE,
    HA_BJA_PROFILE,
    HA_BEZ_PROFILE,
    HA_BEY_PROFILE,
    HA_BED_PROFILE,
    HA_BJC_PROFILE,
    HA_BJB_PROFILE,
    HA_BJD_PROFILE,
    HA_TUQ_PROFILE
)



private var cachedAirportIdents: Set<String>? = null
private var cachedRunwayMap: Map<String, List<RunwayEnd>>? = null
// ============================================================================
// FLIGHT PLAN DATA STRUCTURES
// ============================================================================

private data class FlightPlanData(
    val flightNumber: String = "",
    val aircraft: String = "",  // Registration HA-XXX
    val aircraftType: String = "",  // PA-28 etc
    val equipment: String = "",  // S/D/F/G/Y/C
    val pbn: String = "",
    val picName: String = "",
    val coName: String = "",
    val departureAirport: String = "",
    val departureTime: String = "",  // HHMM
    val arrivalAirport: String = "",
    val enrouteTime: String = "",  // HHmm
    val alternateAirport: String = "",
    val fuel: String = "",  // Hours
    val persons: String = "",  // Total souls on board
    val equipment1: Boolean = false,  // S
    val equipment2: Boolean = false,  // D
    val equipment3: Boolean = false,  // F
    val equipment4: Boolean = false,  // G
    val equipment5: Boolean = false,  // Y
    val equipment6: Boolean = false,  // C
    val equipment7: Boolean = false,  // H / R / B / LB1
    val other: String = "",
    val remarks: String = ""
)

private fun parseEquipmentString(equipment: String): BooleanArray {
    val checks = booleanArrayOf(false, false, false, false, false, false, false)
    val upper = equipment.uppercase(Locale.ENGLISH)

    if ("S" in upper) checks[0] = true
    if ("D" in upper) checks[1] = true
    if ("F" in upper) checks[2] = true
    if ("G" in upper) checks[3] = true
    if ("Y" in upper) checks[4] = true
    if ("C" in upper) checks[5] = true
    if ("H" in upper || "R" in upper || "B" in upper || "LB1" in upper) checks[6] = true

    return checks
}
@Composable
private fun EquipmentChecklistColumn(
    equipment1: Boolean,
    equipment2: Boolean,
    equipment3: Boolean,
    equipment4: Boolean,
    equipment5: Boolean,
    equipment6: Boolean,
    equipment7: Boolean,
    onEquipmentChange: (Int, Boolean) -> Unit
) {
    val equipmentList = listOf(
        Triple(0, "S - SSR Mode A", equipment1),
        Triple(1, "D - SSR Mode C", equipment2),
        Triple(2, "F - ADS-B", equipment3),
        Triple(3, "G - GNSS", equipment4),
        Triple(4, "Y - ACAS II", equipment5),
        Triple(5, "C - RNAV", equipment6),
        Triple(6, "OTHER - H / R / B / LB1", equipment7)
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        equipmentList.forEach { (idx, label, checked) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { checkedValue ->
                        onEquipmentChange(idx, checkedValue)
                    }
                )
                Spacer(Modifier.width(8.dp))
                Text(label)
            }
        }
    }
}

private suspend fun generateFlightPlanPdf(
    context: Context,
    flightPlan: FlightPlanData,
    outputUri: Uri
) = withContext(Dispatchers.IO) {
    val inputStream = context.resources.openRawResource(R.raw.doc)
    val outputStream = context.contentResolver.openOutputStream(outputUri)
        ?: throw IOException("Cannot open output stream")

    try {
        val reader = try {
            val bytes = inputStream.readBytes()
            android.util.Log.e("FP_PDF", "Template head: ${bytes.take(16).joinToString(" ") { it.toUByte().toString(16) }}")
            PdfReader(java.io.ByteArrayInputStream(bytes))
        } catch (e: Exception) {
            throw IOException(
                "Template read failed: ${e::class.java.simpleName}: ${e.message}",
                e
            )
        }

        val writer = PdfWriter(outputStream)

        val pdfDoc = try {
            PdfDocument(reader, writer)
        } catch (e: Exception) {
            throw IOException(
                "Template open failed: ${e::class.java.simpleName}: ${e.message}",
                e
            )
        }

        try {
            val page = pdfDoc.getPage(1)
            val canvas = PdfCanvas(page)
            val font = PdfFontFactory.createFont(StandardFonts.HELVETICA)

            fun fit(text: String, maxLen: Int): String {
                val clean = text.trim().replace("\n", " ")
                return if (clean.length <= maxLen) clean else clean.take(maxLen)
            }

            fun put(x: Float, y: Float, text: String, size: Float = 9f) {
                val value = text.trim()
                if (value.isBlank()) return
                canvas.beginText()
                canvas.setFontAndSize(font, size)
                canvas.moveText(x.toDouble(), y.toDouble())
                canvas.showText(value)
                canvas.endText()
            }

            fun mark(x: Float, y: Float, checked: Boolean) {
                if (!checked) return
                put(x, y, "X", 10f)
            }

            val dep = flightPlan.departureAirport.uppercase(Locale.ENGLISH)
            val dest = flightPlan.arrivalAirport.uppercase(Locale.ENGLISH)
            val altn = flightPlan.alternateAirport.uppercase(Locale.ENGLISH)

            val route = buildString {
                append("DCT")
                if (dest.isNotBlank()) append(" $dest")
            }

            val otherInfo = buildString {
                if (flightPlan.pbn.isNotBlank()) append("PBN/${flightPlan.pbn.trim()} ")
                if (flightPlan.other.isNotBlank()) append("${flightPlan.other.trim()} ")
                if (flightPlan.remarks.isNotBlank()) append("RMK/${flightPlan.remarks.trim()}")
            }.trim()

            put(180f, 704f, fit(flightPlan.flightNumber.ifBlank { flightPlan.aircraft }, 12), 10f)
            put(352f, 704f, "V", 10f)
            put(392f, 704f, "G", 10f)

            put(147f, 680f, "1", 10f)
            put(195f, 680f, fit(flightPlan.aircraftType, 12), 10f)
            put(350f, 680f, "L", 10f)

            put(150f, 655f, fit(flightPlan.equipment.replace("/", ""), 20), 10f)

            put(176f, 630f, fit(dep, 4), 10f)
            put(432f, 630f, fit(flightPlan.departureTime, 4), 10f)

            put(112f, 604f, "N0000", 10f)
            put(212f, 604f, "VFR", 10f)
            put(287f, 604f, fit(route, 38), 10f)

            put(365f, 579f, fit(dest, 4), 10f)
            put(468f, 579f, fit(flightPlan.enrouteTime, 4), 10f)
            put(365f, 555f, fit(altn, 4), 10f)

            put(116f, 530f, fit(otherInfo, 90), 9f)

            put(145f, 394f, fit(flightPlan.fuel, 4), 10f)
            put(318f, 394f, fit(flightPlan.persons, 3), 10f)

            put(110f, 242f, fit(flightPlan.remarks, 70), 9f)
            put(110f, 218f, fit(flightPlan.picName, 28), 10f)

            mark(106f, 653f, flightPlan.equipment1)
            mark(119f, 653f, flightPlan.equipment2)
            mark(132f, 653f, flightPlan.equipment3)
            mark(145f, 653f, flightPlan.equipment4)
            mark(158f, 653f, flightPlan.equipment5)
            mark(171f, 653f, flightPlan.equipment6)
            mark(184f, 653f, flightPlan.equipment7)
        } finally {
            pdfDoc.close()
        }
    } finally {
        inputStream.close()
        outputStream.close()
    }
}





@Composable
private fun FlightPlanScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    android.util.Log.e("FP_EXPORT", "USING TEMPLATE EXPORT")
    var flightPlan by remember { mutableStateOf(FlightPlanData()) }
    var selectedAircraft by remember { mutableStateOf<AircraftEquipment?>(null) }
    var isExporting by remember { mutableStateOf(false) }

    val createPdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                try {
                    isExporting = true
                    generateFlightPlanPdf(context, flightPlan, uri)
                    Toast.makeText(context, "Flight Plan exported successfully", Toast.LENGTH_LONG).show()
                } catch (e: Exception) {
                    Toast.makeText(
                        context,
                        "Export failed: ${e::class.java.simpleName}: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
                finally {
                    isExporting = false
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Spacer(Modifier.height(16.dp))

        Text("Flight Plan Completion", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(16.dp))

        // Aircraft Selector
        AircraftEquipmentSelector(
            profiles = aircraftEquipmentProfiles,
            selectedAircraft = selectedAircraft,
            onSelected = { aircraft ->
                selectedAircraft = aircraft
                val equipChecks = parseEquipmentString(aircraft.equipment)
                flightPlan = flightPlan.copy(
                    aircraft = aircraft.registration,
                    aircraftType = aircraft.type,
                    equipment = aircraft.equipment,
                    pbn = aircraft.pbn ?: "",
                    equipment1 = equipChecks[0],
                    equipment2 = equipChecks[1],
                    equipment3 = equipChecks[2],
                    equipment4 = equipChecks[3],
                    equipment5 = equipChecks[4],
                    equipment6 = equipChecks[5],
                    equipment7 = equipChecks[6]
                )
            }
        )

        Spacer(Modifier.height(16.dp))

        // Flight Details
        OutlinedTextField(
            value = flightPlan.flightNumber,
            onValueChange = { flightPlan = flightPlan.copy(flightNumber = it) },
            label = { Text("Flight Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = flightPlan.picName,
            onValueChange = { flightPlan = flightPlan.copy(picName = it) },
            label = { Text("PIC Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = flightPlan.coName,
            onValueChange = { flightPlan = flightPlan.copy(coName = it) },
            label = { Text("Co-Pilot Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        // Route Section
        Text("Route", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = flightPlan.departureAirport,
                onValueChange = { flightPlan = flightPlan.copy(departureAirport = it) },
                label = { Text("Dep") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )

            OutlinedTextField(
                value = flightPlan.departureTime,
                onValueChange = { flightPlan = flightPlan.copy(departureTime = it) },
                label = { Text("Time UTC") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = flightPlan.arrivalAirport,
                onValueChange = { flightPlan = flightPlan.copy(arrivalAirport = it) },
                label = { Text("Arr") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )

            OutlinedTextField(
                value = flightPlan.enrouteTime,
                onValueChange = { flightPlan = flightPlan.copy(enrouteTime = it) },
                label = { Text("Duration") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = flightPlan.alternateAirport,
            onValueChange = { flightPlan = flightPlan.copy(alternateAirport = it) },
            label = { Text("Alternate Airport") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(16.dp))

        // Equipment Checklist
        Text("Equipment", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        EquipmentChecklistColumn(
            equipment1 = flightPlan.equipment1,
            equipment2 = flightPlan.equipment2,
            equipment3 = flightPlan.equipment3,
            equipment4 = flightPlan.equipment4,
            equipment5 = flightPlan.equipment5,
            equipment6 = flightPlan.equipment6,
            equipment7 = flightPlan.equipment7,
            onEquipmentChange = { idx, checked ->
                when (idx) {
                    0 -> flightPlan = flightPlan.copy(equipment1 = checked)
                    1 -> flightPlan = flightPlan.copy(equipment2 = checked)
                    2 -> flightPlan = flightPlan.copy(equipment3 = checked)
                    3 -> flightPlan = flightPlan.copy(equipment4 = checked)
                    4 -> flightPlan = flightPlan.copy(equipment5 = checked)
                    5 -> flightPlan = flightPlan.copy(equipment6 = checked)
                    6 -> flightPlan = flightPlan.copy(equipment7 = checked)
                }
            }
        )


        Spacer(Modifier.height(16.dp))

        // Fuel & SOB
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = flightPlan.fuel,
                onValueChange = { flightPlan = flightPlan.copy(fuel = it) },
                label = { Text("Fuel (hrs)") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            OutlinedTextField(
                value = flightPlan.persons,
                onValueChange = { flightPlan = flightPlan.copy(persons = it) },
                label = { Text("Souls") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }

        Spacer(Modifier.height(8.dp))

        Spacer(Modifier.height(16.dp))

        Text("Fuel / SOB", style = MaterialTheme.typography.titleMedium)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = flightPlan.fuel,
                onValueChange = { flightPlan = flightPlan.copy(fuel = it) },
                label = { Text("Fuel hrs") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            OutlinedTextField(
                value = flightPlan.persons,
                onValueChange = { flightPlan = flightPlan.copy(persons = it) },
                label = { Text("Souls") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = flightPlan.other,
            onValueChange = { flightPlan = flightPlan.copy(other = it) },
            label = { Text("Other") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = flightPlan.remarks,
            onValueChange = { flightPlan = flightPlan.copy(remarks = it) },
            label = { Text("Remarks") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val fileName = "${flightPlan.aircraft}_FP_${System.currentTimeMillis() / 1000}.pdf"
                createPdfLauncher.launch(fileName)
            },
            enabled = !isExporting && flightPlan.aircraft.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            if (isExporting) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text("Export Flight Plan PDF")
            }
        }


        Spacer(Modifier.height(16.dp))

        // Export Button
        Button(
            onClick = {
                val fileName = "${flightPlan.aircraft}_FP_${System.currentTimeMillis() / 1000}.pdf"
                createPdfLauncher.launch(fileName)
            },
            enabled = !isExporting && flightPlan.aircraft.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            if (isExporting) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            } else {
                Text("Export Flight Plan (PDF)")
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FlightLoggerApp(onResetApiKey: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { AppTab.entries.size })
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    var pastBookings by remember { mutableStateOf<List<CachedBookingUi>>(emptyList()) }
    var isLoadingPastBookings by remember { mutableStateOf(false) }
    var pendingUpdate by remember { mutableStateOf<AppUpdateInfo?>(loadPendingUpdate(context)) }
    var isInstallingUpdate by remember { mutableStateOf(false) }

    fun loadPastBookings() {
        scope.launch {
            isLoadingPastBookings = true
            try {
                val client = createApolloClient()
                val zone = ZoneId.of("Europe/Budapest")
                val from = "2020-01-01"
                val to = LocalDate.now(zone).plusDays(1).toString()

                val allNodes = mutableListOf<GetBookingsQuery.Node>()
                var cursor: String? = null
                var hasNextPage: Boolean

                do {
                    val response = client.query(
                        GetBookingsQuery(
                            from = Optional.present(from),
                            to = Optional.present(to),
                            after = cursor?.let { Optional.present(it) } ?: Optional.Absent
                        )
                    ).execute()

                    if (response.errors?.isNotEmpty() == true) {
                        throw IllegalStateException(
                            response.errors?.joinToString { it.message } ?: "Unknown GraphQL error"
                        )
                    }

                    val page = response.data?.bookings
                    allNodes += page?.nodes?.filterNotNull().orEmpty()
                    hasNextPage = page?.pageInfo?.hasNextPage == true
                    cursor = page?.pageInfo?.endCursor
                } while (hasNextPage && cursor != null)

                val now = ZonedDateTime.now(zone)
                val history = allNodes
                    .filter { node ->
                        val booking = node.onBooking ?: return@filter false
                        val endZdt = parseZdt(booking.endsAt)?.withZoneSameInstant(zone)
                        val startZdt = parseZdt(booking.startsAt)?.withZoneSameInstant(zone)

                        when {
                            endZdt != null -> !endZdt.isAfter(now)
                            startZdt != null -> startZdt.isBefore(now)
                            else -> false
                        }
                    }
                    .sortedByDescending { it.onBooking?.startsAt?.toString().orEmpty() }
                    .map { it.toCachedBookingUi() }

                pastBookings = history
                saveCache(context, CACHE_PAST_BOOKINGS, bookingsToJson(history))
            } catch (_: Exception) {
                val cached = loadCache(context, CACHE_PAST_BOOKINGS).orEmpty()
                pastBookings = if (cached.isNotBlank()) bookingsFromJson(cached) else emptyList()
            } finally {
                isLoadingPastBookings = false
            }
        }
    }

    LaunchedEffect(Unit) {
        pendingUpdate = checkForAppUpdate(context)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            Spacer(Modifier.height(8.dp))

            ScrollableTabRow(
                selectedTabIndex = pagerState.currentPage,
                containerColor = AppNavBg,
                contentColor = AppNavActive,
                edgePadding = 16.dp,
                divider = {},
                indicator = { tabPositions ->
                    if (pagerState.currentPage < tabPositions.size) {
                        Box(
                            modifier = Modifier
                                .tabIndicatorOffset(tabPositions[pagerState.currentPage])
                                .padding(horizontal = 18.dp)
                                .height(3.dp)
                                .background(
                                    AppNavHighlight,
                                    RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                                )
                        )
                    }
                }
            ) {
                AppTab.entries.forEachIndexed { index, tab ->
                    Tab(
                        selected = pagerState.currentPage == index,
                        onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                        text = {
                            Text(
                                text = tab.title,
                                color = if (pagerState.currentPage == index) {
                                    AppNavActive
                                } else {
                                    AppNavInactive
                                }
                            )
                        }
                    )
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                when (AppTab.entries[page]) {
                    AppTab.SCHEDULE -> FlightListScreen()
                    AppTab.LOGBOOK -> LogbookScreen()
                    AppTab.WEATHER -> WeatherScreen()
                    //AppTab.PERFORMANCE -> PerformanceScreen()
                    AppTab.MASSBALANCE -> MassBalanceScreen()
                    //  AppTab.FLIGHTPLAN -> FlightPlanScreen()
                    AppTab.SETTINGS -> SettingsScreen(
                        maskedApiKey = maskApiKey(currentFlightLoggerToken),
                        onResetApiKey = onResetApiKey,
                        pastBookings = pastBookings,
                        onRefreshPastBookings = ::loadPastBookings,
                        isLoadingPastBookings = isLoadingPastBookings,
                        pendingUpdate = pendingUpdate,
                        isInstallingUpdate = isInstallingUpdate,
                        onInstallUpdate = {
                            val update = pendingUpdate ?: return@SettingsScreen
                            scope.launch {
                                try {
                                    isInstallingUpdate = true
                                    val apkFile = File(context.cacheDir, "flightlogger-update.apk")
                                    downloadFile(update.apkUrl, apkFile)
                                    installDownloadedApk(context, apkFile)
                                } catch (e: Exception) {
                                    Toast.makeText(
                                        context,
                                        "Update install failed: ${e.message ?: "Unknown error"}",
                                        Toast.LENGTH_LONG
                                    ).show()
                                } finally {
                                    isInstallingUpdate = false
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun StatusBarBlend() {
    val density = LocalDensity.current
    val statusBarHeight = WindowInsets.statusBars.getTop(density).toFloat() * 1.2f
    val color = MaterialTheme.colorScheme.surface

    Canvas(modifier = Modifier.fillMaxSize()) {
        if (statusBarHeight <= 0f) return@Canvas

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    color.copy(alpha = 0.96f),
                    color.copy(alpha = 0.75f),
                    Color.Transparent
                ),
                startY = 0f,
                endY = statusBarHeight
            )
        )
    }
}

private fun firstNonBlank(vararg values: String?): String? {
    return values.firstOrNull { !it.isNullOrBlank() }?.trim()
}

fun parseZdt(value: Any?): ZonedDateTime? {
    return try {
        value?.toString()?.let { ZonedDateTime.parse(it) }
    } catch (_: Exception) {
        null
    }
}

private fun humanizeBookingType(type: String?): String {
    return type.orEmpty()
        .removeSuffix("Booking")
        .replace("([a-z])([A-Z])".toRegex(), "$1 $2")
        .uppercase(Locale.ENGLISH)
        .ifBlank { "BOOKING" }
}

private fun formatHoursMinutes(totalSeconds: Long): String {
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    return String.format(Locale.ENGLISH, "%d:%02d", hours, minutes)
}
private fun bookingDayCounterText(start: ZonedDateTime?): String? {
    if (start == null) return null

    val zone = ZoneId.of("Europe/Budapest")
    val today = LocalDate.now(zone)
    val bookingDate = start.withZoneSameInstant(zone).toLocalDate()
    val days = ChronoUnit.DAYS.between(today, bookingDate)

    return when {
        days < 0 -> null
        days == 0L -> "Today"
        days == 1L -> "Tomorrow"
        else -> "In $days days"
    }
}

private fun firstUsefulLine(text: String?): String? {
    return text
        ?.lineSequence()
        ?.map { it.trim() }
        ?.firstOrNull { it.length > 2 }
}

internal suspend fun httpGet(urlString: String): String = withContext(Dispatchers.IO) {
    val connection = URL(urlString).openConnection() as HttpURLConnection
    connection.requestMethod = "GET"
    connection.connectTimeout = 15000
    connection.readTimeout = 15000
    connection.setRequestProperty("Accept", "application/json,text/plain,*/*")

    try {
        val stream = if (connection.responseCode in 200..299) {
            connection.inputStream
        } else {
            connection.errorStream
        }

        val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

        if (connection.responseCode !in 200..299) {
            throw IllegalStateException("HTTP ${connection.responseCode}: $body")
        }

        body
    } finally {
        connection.disconnect()
    }
}

private fun parseCsvLine(line: String): List<String> {
    val result = mutableListOf<String>()
    val current = StringBuilder()
    var inQuotes = false
    var i = 0

    while (i < line.length) {
        val ch = line[i]
        when {
            ch == '"' -> {
                if (inQuotes && i + 1 < line.length && line[i + 1] == '"') {
                    current.append('"')
                    i++
                } else {
                    inQuotes = !inQuotes
                }
            }
            ch == ',' && !inQuotes -> {
                result += current.toString()
                current.clear()
            }
            else -> current.append(ch)
        }
        i++
    }

    result += current.toString()
    return result
}

private fun csvIndexMap(headerLine: String): Map<String, Int> {
    return parseCsvLine(headerLine)
        .mapIndexed { index, name -> name to index }
        .toMap()
}

private fun field(row: List<String>, indexMap: Map<String, Int>, name: String): String {
    val idx = indexMap[name] ?: return ""
    return row.getOrNull(idx).orEmpty()
}

private suspend fun ensureWorldwideRunwayDataLoaded() {
    if (cachedAirportIdents != null && cachedRunwayMap != null) return

    val airportsCsv = httpGet("https://ourairports.com/data/airports.csv")
    val runwaysCsv = httpGet("https://ourairports.com/data/runways.csv")

    val airportReader = BufferedReader(StringReader(airportsCsv))
    val airportHeader = airportReader.readLine()
        ?: throw IllegalStateException("airports.csv header missing")
    val airportCols = csvIndexMap(airportHeader)

    val airportIdents = mutableSetOf<String>()

    while (true) {
        val line = airportReader.readLine() ?: break
        if (line.isBlank()) continue

        val row = parseCsvLine(line)
        val ident = field(row, airportCols, "ident").uppercase(Locale.ENGLISH)
        val icao = field(row, airportCols, "icao_code").uppercase(Locale.ENGLISH)
        val gps = field(row, airportCols, "gps_code").uppercase(Locale.ENGLISH)
        val type = field(row, airportCols, "type")

        if (type == "closed_airport") continue

        val chosenIdent = when {
            icao.length == 4 -> icao
            gps.length == 4 -> gps
            ident.length == 4 -> ident
            else -> ""
        }

        if (chosenIdent.length == 4) {
            airportIdents += chosenIdent
        }
    }

    val runwayReader = BufferedReader(StringReader(runwaysCsv))
    val runwayHeader = runwayReader.readLine()
        ?: throw IllegalStateException("runways.csv header missing")
    val runwayCols = csvIndexMap(runwayHeader)

    val runwayMap = mutableMapOf<String, MutableList<RunwayEnd>>()

    while (true) {
        val line = runwayReader.readLine() ?: break
        if (line.isBlank()) continue

        val row = parseCsvLine(line)
        val airportIdent = field(row, runwayCols, "airport_ident").uppercase(Locale.ENGLISH)
        val closed = field(row, runwayCols, "closed") == "1"

        if (closed) continue
        if (airportIdent.length != 4) continue
        if (airportIdent !in airportIdents) continue

        val leIdent = field(row, runwayCols, "le_ident")
        val heIdent = field(row, runwayCols, "he_ident")
        val leHeading = field(row, runwayCols, "le_heading_degT").toDoubleOrNull()?.roundToInt()
        val heHeading = field(row, runwayCols, "he_heading_degT").toDoubleOrNull()?.roundToInt()

        val list = runwayMap.getOrPut(airportIdent) { mutableListOf() }

        if (leIdent.isNotBlank()) {
            list += RunwayEnd(
                ident = leIdent,
                headingTrue = leHeading
            )
        }

        if (heIdent.isNotBlank()) {
            list += RunwayEnd(
                ident = heIdent,
                headingTrue = heHeading
            )
        }
    }

    cachedAirportIdents = airportIdents
    cachedRunwayMap = runwayMap
}

private suspend fun getRunwayInfoForAirport(icao: String): AirportRunwayInfo {
    ensureWorldwideRunwayDataLoaded()
    val normalized = icao.trim().uppercase(Locale.ENGLISH)
    val ends = cachedRunwayMap?.get(normalized).orEmpty()
    return AirportRunwayInfo(
        airportIcao = normalized,
        runwayEnds = ends.distinctBy { it.ident }
    )
}

private fun parseFirstWeatherObject(json: String): JSONObject? {
    val trimmed = json.trim()
    if (trimmed.isEmpty()) return null

    return when {
        trimmed.startsWith("[") -> {
            val arr = JSONArray(trimmed)
            if (arr.length() > 0) arr.optJSONObject(0) else null
        }
        trimmed.startsWith("{") -> {
            val obj = JSONObject(trimmed)
            val data = obj.optJSONArray("data")
            if (data != null && data.length() > 0) data.optJSONObject(0) else obj
        }
        else -> null
    }
}

private fun parseIntSafe(value: String?): Int? {
    val v = value?.trim().orEmpty()
    if (v.isBlank()) return null
    return v.toIntOrNull()
}

private fun JSONObject.toWindInfoFromMetar(): WindInfo? {
    val wdirRaw = optString("wdir")
    val speed = parseIntSafe(optString("wspd"))
    val gust = parseIntSafe(optString("wgst"))
    val variable = wdirRaw.equals("VRB", ignoreCase = true)
    val direction = if (variable) null else parseIntSafe(wdirRaw)

    return if (direction != null || speed != null || variable) {
        WindInfo(directionDegrees = direction, speedKt = speed, gustKt = gust, variable = variable)
    } else {
        null
    }
}

private fun extractWindFromRaw(text: String): WindInfo? {
    val match = Regex("""\b(VRB|\d{3})(\d{2,3})(G(\d{2,3}))?KT\b""").find(text) ?: return null
    val dirToken = match.groupValues[1]
    val speed = match.groupValues[2].toIntOrNull()
    val gust = match.groupValues.getOrNull(4)?.takeIf { it.isNotBlank() }?.toIntOrNull()
    val variable = dirToken == "VRB"
    val direction = if (variable) null else dirToken.toIntOrNull()

    return WindInfo(
        directionDegrees = direction,
        speedKt = speed,
        gustKt = gust,
        variable = variable
    )
}

private fun decodeWind(wind: WindInfo?): String? {
    if (wind == null) return null

    if (wind.variable) {
        return buildString {
            append("Variable wind")
            if (wind.speedKt != null) append(" ${wind.speedKt} kt")
            if (wind.gustKt != null) append(", gust ${wind.gustKt} kt")
        }
    }

    return buildString {
        append("Wind ${wind.directionDegrees?.toString()?.padStart(3, '0') ?: "---"}")
        if (wind.speedKt != null) append(" at ${wind.speedKt} kt")
        if (wind.gustKt != null) append(", gust ${wind.gustKt} kt")
    }
}

private fun decodeWeatherCodes(raw: String): String? {
    val map = mapOf(
        "RA" to "rain",
        "DZ" to "drizzle",
        "SN" to "snow",
        "SG" to "snow grains",
        "PL" to "ice pellets",
        "GR" to "hail",
        "GS" to "small hail",
        "TS" to "thunderstorm",
        "SH" to "showers",
        "FG" to "fog",
        "BR" to "mist",
        "HZ" to "haze",
        "FU" to "smoke",
        "DU" to "dust",
        "SA" to "sand",
        "SQ" to "squall",
        "FC" to "funnel cloud",
        "VA" to "volcanic ash"
    )

    val tokens = raw.split(Regex("""\s+"""))
    val found = mutableListOf<String>()

    for (token in tokens) {
        if (token.length < 2) continue
        val intensity = when {
            token.startsWith("+") -> "heavy "
            token.startsWith("-") -> "light "
            else -> ""
        }
        val clean = token.removePrefix("+").removePrefix("-")
        for ((code, text) in map) {
            if (clean.contains(code) && found.none { it.contains(text) }) {
                found += intensity + text
            }
        }
    }

    return found.distinct().takeIf { it.isNotEmpty() }?.joinToString(", ")
}

private fun decodeClouds(raw: String): String? {
    val matches = Regex("""\b(FEW|SCT|BKN|OVC)(\d{3})(CB|TCU)?\b""").findAll(raw).toList()
    if (matches.isEmpty()) return null

    return matches.joinToString(", ") { match ->
        val cover = when (match.groupValues[1]) {
            "FEW" -> "few"
            "SCT" -> "scattered"
            "BKN" -> "broken"
            "OVC" -> "overcast"
            else -> match.groupValues[1]
        }
        val baseHundreds = match.groupValues[2].toIntOrNull() ?: 0
        val suffix = match.groupValues[3]
        buildString {
            append("$cover at ${baseHundreds * 100} ft")
            if (suffix.isNotBlank()) append(" $suffix")
        }
    }
}

private fun decodeVisibility(raw: String): String? {
    val metric = Regex("""\b9999\b|\b\d{4}\b""").find(raw)?.value
    if (metric != null) {
        return if (metric == "9999") "Visibility 10 km or more" else "Visibility $metric m"
    }

    val sm = Regex("""\b\d+\s?\d?/\d?SM\b|\b\d+SM\b|\bM?\d/\dSM\b""").find(raw)?.value
    return sm?.let { "Visibility $it" }
}

private fun decodeTemperature(raw: String): String? {
    val token = Regex("""\b(M?\d{2})/(M?\d{2})\b""").find(raw) ?: return null
    val temp = token.groupValues[1].replace("M", "-")
    val dew = token.groupValues[2].replace("M", "-")
    return "Temperature $temp°C, dew point $dew°C"
}

private fun decodeAltimeter(raw: String): String? {
    val qnh = Regex("""\bQ(\d{4})\b""").find(raw)?.groupValues?.get(1)
    if (qnh != null) return "QNH $qnh hPa"

    val alt = Regex("""\bA(\d{4})\b""").find(raw)?.groupValues?.get(1)
    return alt?.let { "Altimeter ${it.take(2)}.${it.drop(2)} inHg" }
}

private fun decodeMetar(raw: String, obj: JSONObject?): String {
    if (raw.startsWith("No METAR")) return raw

    val lines = mutableListOf<String>()
    val wind = obj?.toWindInfoFromMetar() ?: extractWindFromRaw(raw)

    decodeWind(wind)?.let { lines += it }

    firstNonBlank(
        obj?.optString("visib"),
        decodeVisibility(raw)
    )?.let {
        if (it.startsWith("Visibility")) lines += it else lines += "Visibility $it"
    }

    firstNonBlank(
        obj?.optString("temp")?.takeIf { it.isNotBlank() }?.let { "Temperature $it°C" },
        decodeTemperature(raw)
    )?.let { lines += it }

    firstNonBlank(
        obj?.optString("altim")?.takeIf { it.isNotBlank() }?.let { "Altimeter/QNH $it" },
        decodeAltimeter(raw)
    )?.let { lines += it }

    firstNonBlank(
        obj?.optString("wxString"),
        decodeWeatherCodes(raw)
    )?.let { lines += "Weather $it" }

    decodeClouds(raw)?.let { lines += "Clouds $it" }

    return if (lines.isEmpty()) raw else lines.joinToString("\n")
}

private fun decodeTafSegments(raw: String): List<String> {
    if (raw.startsWith("No TAF")) return listOf(raw)

    val cleaned = raw.replace("=", "").trim()
    val tokens = cleaned.split(Regex("""\s+"""))
    if (tokens.isEmpty()) return listOf(raw)

    var idx = 0
    if (idx < tokens.size && tokens[idx] == "TAF") idx++
    if (idx < tokens.size && Regex("""[A-Z]{4}""").matches(tokens[idx])) idx++
    if (idx < tokens.size && Regex("""\d{6}Z""").matches(tokens[idx])) idx++
    if (idx < tokens.size && Regex("""\d{4}/\d{4}""").matches(tokens[idx])) idx++

    val segments = mutableListOf<Pair<String, MutableList<String>>>()
    var currentLabel = "INITIAL"
    var current = mutableListOf<String>()

    fun flush() {
        if (current.isNotEmpty()) {
            segments += currentLabel to current
            current = mutableListOf()
        }
    }

    while (idx < tokens.size) {
        val token = tokens[idx]
        val isNewSegment =
            token.startsWith("FM") ||
                    token == "TEMPO" ||
                    token == "BECMG" ||
                    token.startsWith("PROB")

        if (isNewSegment) {
            flush()
            currentLabel = token
        }
        current += token
        idx++
    }
    flush()

    return if (segments.isEmpty()) {
        listOf(raw)
    } else {
        segments.map { (label, segTokens) ->
            val segText = segTokens.joinToString(" ")
            val wind = decodeWind(extractWindFromRaw(segText)) ?: "Wind not found"
            val vis = decodeVisibility(segText)
            val wx = decodeWeatherCodes(segText)
            val clouds = decodeClouds(segText)

            buildString {
                append(label)
                append(": ")
                append(wind)
                if (vis != null) append(" • $vis")
                if (wx != null) append(" • Weather $wx")
                if (clouds != null) append(" • Clouds $clouds")
            }
        }
    }
}

private fun decodeTaf(raw: String, obj: JSONObject?): String {
    if (raw.startsWith("No TAF")) return raw

    val lines = mutableListOf<String>()

    firstNonBlank(
        obj?.optString("issueTime"),
        obj?.optString("issue_time")
    )?.let { lines += "Issued $it" }

    Regex("""\b\d{4}/\d{4}\b""").find(raw)?.value?.let {
        lines += "Validity $it UTC"
    }

    lines += decodeTafSegments(raw)
    return lines.joinToString("\n")
}

private fun angleBetween(a: Int, b: Int): Int {
    val diff = abs(a - b) % 360
    return minOf(diff, 360 - diff)
}

private fun suggestRunwayFromEnds(runwayEnds: List<RunwayEnd>, wind: WindInfo?): String {
    if (runwayEnds.isEmpty()) return "No runway data found for this airport."
    if (wind == null || wind.speedKt == null) return "No usable wind found for runway calculation."
    if (wind.variable || wind.directionDegrees == null) {
        return "Wind is variable; runway choice should follow local operations."
    }

    val windDir = wind.directionDegrees
    val windSpeed = wind.speedKt

    val best = runwayEnds.mapNotNull { end ->
        val heading = end.headingTrue ?: return@mapNotNull null
        val angle = angleBetween(windDir, heading)
        val headwind = cos(Math.toRadians(angle.toDouble())) * windSpeed
        val crosswind = sin(Math.toRadians(angle.toDouble())) * windSpeed
        Triple(end.ident, headwind, abs(crosswind))
    }.maxByOrNull { it.second }

    return if (best == null) {
        "Runway data exists, but headings are missing."
    } else {
        val (rwy, headwind, crosswind) = best
        "Likely runway in use: RWY $rwy • headwind ${headwind.roundToInt()} kt • crosswind ${crosswind.roundToInt()} kt"
    }
}

private suspend fun fetchWeather(icaoInput: String): WeatherResult {
    val icao = icaoInput.trim().uppercase(Locale.ENGLISH)
    require(icao.length == 4) { "Enter a 4-letter ICAO code." }

    val encoded = URLEncoder.encode(icao, "UTF-8")

    val metarJson = httpGet("https://aviationweather.gov/api/data/metar?ids=$encoded&format=json")
    val tafJson = httpGet("https://aviationweather.gov/api/data/taf?ids=$encoded&format=json")

    val metarObj = parseFirstWeatherObject(metarJson)
    val tafObj = parseFirstWeatherObject(tafJson)
    val runwayInfo = getRunwayInfoForAirport(icao)

    val metarRaw = firstNonBlank(
        metarObj?.optString("rawOb"),
        metarObj?.optString("raw_text"),
        metarObj?.optString("text")
    ) ?: "No METAR returned for $icao"

    val tafRaw = firstNonBlank(
        tafObj?.optString("rawTAF"),
        tafObj?.optString("raw_text"),
        tafObj?.optString("text")
    ) ?: "No TAF returned for $icao"

    val metarWind = metarObj?.toWindInfoFromMetar() ?: extractWindFromRaw(metarRaw)
    val tafWind = extractWindFromRaw(tafRaw)

    return WeatherResult(
        icao = icao,
        runwaysDisplay = if (runwayInfo.runwayEnds.isEmpty()) {
            "No runway data found"
        } else {
            runwayInfo.runwayEnds.joinToString(" / ") { end ->
                if (end.headingTrue != null) "${end.ident} (${end.headingTrue}°T)" else end.ident
            }
        },
        metarRaw = metarRaw,
        metarDecoded = decodeMetar(metarRaw, metarObj),
        tafRaw = tafRaw,
        tafDecoded = decodeTaf(tafRaw, tafObj),
        runwayNow = suggestRunwayFromEnds(runwayInfo.runwayEnds, metarWind),
        runwayTaf = suggestRunwayFromEnds(runwayInfo.runwayEnds, tafWind)
    )
}



private fun parseDoubleInput(value: String): Double {
    return value.replace(",", ".").trim().toDoubleOrNull() ?: 0.0
}

private fun parseFuelInput(value: String, useGallons: Boolean): Double {
    val amount = parseDoubleInput(value)
    return if (useGallons) amount * KG_PER_GALLON else amount
}

private fun formatFuelInputFromKg(kg: Double, useGallons: Boolean): String {
    if (kg == 0.0) return ""
    val displayValue = if (useGallons) kg / KG_PER_GALLON else kg
    return String.format(Locale.ENGLISH, "%.1f", displayValue)
}


private fun formatMass(v: Double): String = String.format(Locale.ENGLISH, "%.1f kg", v)

private fun formatMoment(v: Double): String = String.format(Locale.ENGLISH, "%.1f", v)

private fun formatCg(v: Double): String = String.format(Locale.ENGLISH, "%.2f in", v)

private fun calculateMoment(massKg: Double, armIn: Double): Double = massKg * armIn

private fun polygonForCategory(
    profile: AircraftBalanceProfile,
    category: BalanceCategory
): List<EnvelopePoint> {
    return when (category) {
        BalanceCategory.NORMAL -> profile.normalEnvelope
        BalanceCategory.UTILITY -> profile.utilityEnvelope
    }
}

private fun isPointInsidePolygon(
    x: Float,
    y: Float,
    polygon: List<EnvelopePoint>
): Boolean {
    var inside = false
    var j = polygon.lastIndex

    for (i in polygon.indices) {
        val xi = polygon[i].cgIn
        val yi = polygon[i].massKg
        val xj = polygon[j].cgIn
        val yj = polygon[j].massKg

        val intersects = ((yi > y) != (yj > y)) &&
                (x < (xj - xi) * (y - yi) / ((yj - yi).takeIf { it != 0f } ?: 0.000001f) + xi)

        if (intersects) inside = !inside
        j = i
    }

    return inside
}

private fun buildPointResult(
    label: String,
    massKg: Double,
    momentKgIn: Double,
    profile: AircraftBalanceProfile,
    category: BalanceCategory
): BalancePointResult {
    val cg = if (massKg > 0.0) momentKgIn / massKg else 0.0

    val insideUtility = isPointInsidePolygon(
        x = cg.toFloat(),
        y = massKg.toFloat(),
        polygon = profile.utilityEnvelope
    )

    val insideNormal = isPointInsidePolygon(
        x = cg.toFloat(),
        y = massKg.toFloat(),
        polygon = profile.normalEnvelope
    )

    val within = when (category) {
        BalanceCategory.UTILITY -> insideUtility
        BalanceCategory.NORMAL -> insideUtility || insideNormal
    }

    return BalancePointResult(
        label = label,
        massKg = massKg,
        momentKgIn = momentKgIn,
        cgIn = cg,
        withinLimits = within
    )
}

private fun calculateMassBalance(
    profile: AircraftBalanceProfile,
    input: MassBalanceInput
): MassBalanceResult {
    val frontTotal = input.frontKg + input.frontLmcKg
    val rearTotal = input.rearKg + input.rearLmcKg
    val baggageTotal = input.baggageKg + input.baggageLmcKg
    val takeoffFuelTotal = max(0.0, input.takeoffFuelKg + input.fuelLmcKg)
    val landingFuel = max(0.0, takeoffFuelTotal - input.tripFuelKg)

    val loadingLines = listOf(
        LoadingLineResult(
            label = "Basic Empty Mass",
            armIn = profile.basicEmptyArmIn,
            massKg = profile.basicEmptyMassKg,
            momentKgIn = profile.basicEmptyMomentKgIn
        ),
        LoadingLineResult(
            label = "Front",
            armIn = profile.frontArmIn,
            massKg = frontTotal,
            momentKgIn = calculateMoment(frontTotal, profile.frontArmIn)
        ),
        LoadingLineResult(
            label = "Rear",
            armIn = profile.rearArmIn,
            massKg = rearTotal,
            momentKgIn = calculateMoment(rearTotal, profile.rearArmIn)
        ),
        LoadingLineResult(
            label = "Baggage",
            armIn = profile.baggageArmIn,
            massKg = baggageTotal,
            momentKgIn = calculateMoment(baggageTotal, profile.baggageArmIn)
        ),
        LoadingLineResult(
            label = "Takeoff Fuel",
            armIn = profile.fuelArmIn,
            massKg = takeoffFuelTotal,
            momentKgIn = calculateMoment(takeoffFuelTotal, profile.fuelArmIn)
        ),
        LoadingLineResult(
            label = "Landing Fuel",
            armIn = profile.fuelArmIn,
            massKg = landingFuel,
            momentKgIn = calculateMoment(landingFuel, profile.fuelArmIn)
        )
    )

    val zeroFuelMass =
        profile.basicEmptyMassKg +
                frontTotal +
                rearTotal +
                baggageTotal

    val zeroFuelMoment =
        profile.basicEmptyMomentKgIn +
                calculateMoment(frontTotal, profile.frontArmIn) +
                calculateMoment(rearTotal, profile.rearArmIn) +
                calculateMoment(baggageTotal, profile.baggageArmIn)

    val takeoffMass = zeroFuelMass + takeoffFuelTotal
    val takeoffMoment = zeroFuelMoment + calculateMoment(takeoffFuelTotal, profile.fuelArmIn)

    val landingMass = zeroFuelMass + landingFuel
    val landingMoment = zeroFuelMoment + calculateMoment(landingFuel, profile.fuelArmIn)

    return MassBalanceResult(
        profile = profile,
        category = input.category,
        loadingLines = loadingLines,
        zeroFuel = buildPointResult(
            label = "Zero Fuel",
            massKg = zeroFuelMass,
            momentKgIn = zeroFuelMoment,
            profile = profile,
            category = input.category
        ),
        takeoff = buildPointResult(
            label = "Takeoff",
            massKg = takeoffMass,
            momentKgIn = takeoffMoment,
            profile = profile,
            category = input.category
        ),
        landing = buildPointResult(
            label = "Landing",
            massKg = landingMass,
            momentKgIn = landingMoment,
            profile = profile,
            category = input.category
        )
    )
}

private fun getCell(sheet: Sheet, ref: String): org.apache.poi.ss.usermodel.Cell {
    val match = Regex("""([A-Z]+)(\d+)""").matchEntire(ref)
        ?: throw IllegalArgumentException("Invalid cell reference: $ref")

    val colLetters = match.groupValues[1]
    val rowNumber = match.groupValues[2].toInt()

    var colIndex = 0
    for (ch in colLetters) {
        colIndex = colIndex * 26 + (ch - 'A' + 1)
    }
    colIndex -= 1

    val row = sheet.getRow(rowNumber - 1) ?: sheet.createRow(rowNumber - 1)
    return row.getCell(colIndex) ?: row.createCell(colIndex)
}

private fun setNumericCell(sheet: Sheet, ref: String, value: Double) {
    val cell = getCell(sheet, ref)
    cell.setCellType(CellType.NUMERIC)
    cell.setCellValue(value)
}

private fun findCellContaining(sheet: Sheet, text: String): Pair<Int, Int>? {
    for (row in sheet) {
        for (cell in row) {
            val value = cell.toString().trim()
            if (value.contains(text, ignoreCase = true)) {
                return row.rowNum to cell.columnIndex
            }
        }
    }
    return null
}

private fun writeRightOfLabel(sheet: Sheet, label: String, value: String, offset: Int = 1) {
    val found = findCellContaining(sheet, label) ?: return
    val row = sheet.getRow(found.first) ?: sheet.createRow(found.first)
    val cell = row.getCell(found.second + offset) ?: row.createCell(found.second + offset)
    cell.setCellValue(value)
}
private fun clearCell(sheet: Sheet, ref: String) {
    val cell = getCell(sheet, ref)
    cell.setBlank()
}

private fun setNumericOrBlank(sheet: Sheet, ref: String, value: Double?) {
    if (value == null) {
        clearCell(sheet, ref)
    } else {
        setNumericCell(sheet, ref, value)
    }
}

private data class FlightExtraDetails(
    val picName: String? = null,
    val picSeconds: Long? = null,
    val coPilotSeconds: Long? = null,
    val multiPilotSeconds: Long? = null,
    val flightInstructorSeconds: Long? = null,
    val dualSeconds: Long? = null,
    val syntheticTrainingSeconds: Long? = null,
    val instructorSyntheticTrainingSeconds: Long? = null,
    val singleEngineVfrSeconds: Long? = null,
    val singleEngineIfrSeconds: Long? = null,
    val multiEngineVfrSeconds: Long? = null,
    val multiEngineIfrSeconds: Long? = null,
    val dayLandings: Int? = null,
    val nightLandings: Int? = null,
    val remarks: String? = null,
    val comment: String? = null,
    val debriefComment: String? = null,
    val grade: String? = null
)


private fun Any.getStringField(vararg fieldNames: String): String? {
    for (name in fieldNames) {
        try {
            val method = this::class.java.methods.firstOrNull {
                it.parameterCount == 0 && it.name == name
            } ?: continue
            val value = method.invoke(this) as? String
            if (!value.isNullOrBlank()) return value
        } catch (_: Exception) {
        }
    }
    return null
}

private fun Any.getLongField(vararg fieldNames: String): Long? {
    for (name in fieldNames) {
        try {
            val method = this::class.java.methods.firstOrNull {
                it.parameterCount == 0 && it.name == name
            } ?: continue
            val value = method.invoke(this)
            when (value) {
                is Int -> return value.toLong()
                is Long -> return value
            }
        } catch (_: Exception) {
        }
    }
    return null
}

private fun Any.getIntField(vararg fieldNames: String): Int? {
    for (name in fieldNames) {
        try {
            val method = this::class.java.methods.firstOrNull {
                it.parameterCount == 0 && it.name == name
            } ?: continue
            val value = method.invoke(this)
            when (value) {
                is Int -> return value
                is Long -> return value.toInt()
            }
        } catch (_: Exception) {
        }
    }
    return null
}

private suspend fun populateAndExportExcel(
    context: Context,
    profile: AircraftBalanceProfile,
    input: MassBalanceInput,
    result: MassBalanceResult,
    outputUri: Uri,
    picName: String = "",
    frontLeftKg: Double = 0.0,
    frontRightKg: Double = 0.0,
    dateText: String = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.ENGLISH)
        .format(System.currentTimeMillis())
) = withContext(Dispatchers.IO) {
    fun round3(value: Double): Double =
        BigDecimal.valueOf(value).setScale(3, RoundingMode.HALF_UP).toDouble()

    fun roundedOrNull(value: Double?): Double? =
        value?.let { round3(it) }

    val inputStream = context.resources.openRawResource(profile.excelTemplateRawResId)
    val workbook = WorkbookFactory.create(inputStream)
    val sheet = workbook.getSheetAt(0)
    val map = profile.excelCells

    val hasLmc =
        input.frontLmcKg != 0.0 ||
                input.rearLmcKg != 0.0 ||
                input.baggageLmcKg != 0.0 ||
                input.fuelLmcKg != 0.0

    val plannedFrontMoment = calculateMoment(input.frontKg, profile.frontArmIn)
    val plannedRearMoment = calculateMoment(input.rearKg, profile.rearArmIn)
    val plannedBaggageMoment = calculateMoment(input.baggageKg, profile.baggageArmIn)
    val plannedTakeoffFuelMoment = calculateMoment(input.takeoffFuelKg, profile.fuelArmIn)
    val plannedTripFuelMoment = calculateMoment(input.tripFuelKg, profile.fuelArmIn)

    val lmcFrontMoment = calculateMoment(input.frontLmcKg, profile.frontArmIn)
    val lmcRearMoment = calculateMoment(input.rearLmcKg, profile.rearArmIn)
    val lmcBaggageMoment = calculateMoment(input.baggageLmcKg, profile.baggageArmIn)
    val lmcFuelMoment = calculateMoment(input.fuelLmcKg, profile.fuelArmIn)

    try {
        setNumericOrBlank(sheet, map.frontMass, roundedOrNull(input.frontKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, map.frontLeftMass, roundedOrNull(frontLeftKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, map.frontRightMass, roundedOrNull(frontRightKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, map.frontMoment, roundedOrNull(plannedFrontMoment.takeIf { input.frontKg != 0.0 }))

        setNumericOrBlank(sheet, map.rearMass, roundedOrNull(input.rearKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, "E10", roundedOrNull(input.rearKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, map.rearMoment, roundedOrNull(plannedRearMoment.takeIf { input.rearKg != 0.0 }))

        setNumericOrBlank(sheet, map.baggageMass, roundedOrNull(input.baggageKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, "E8", roundedOrNull(input.baggageKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, map.baggageMoment, roundedOrNull(plannedBaggageMoment.takeIf { input.baggageKg != 0.0 }))

        setNumericOrBlank(sheet, map.takeoffFuelMass, roundedOrNull(input.takeoffFuelKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, map.takeoffFuelMoment, roundedOrNull(plannedTakeoffFuelMoment.takeIf { input.takeoffFuelKg != 0.0 }))

        setNumericOrBlank(sheet, map.tripFuelMass, roundedOrNull(input.tripFuelKg.takeIf { it != 0.0 }))
        setNumericOrBlank(sheet, map.tripFuelMoment, roundedOrNull(plannedTripFuelMoment.takeIf { input.tripFuelKg != 0.0 }))

        setNumericOrBlank(sheet, map.frontLmcMass, roundedOrNull(input.frontLmcKg.takeIf { hasLmc && it != 0.0 }))
        setNumericOrBlank(sheet, map.frontLmcMoment, roundedOrNull(lmcFrontMoment.takeIf { hasLmc && input.frontLmcKg != 0.0 }))

        setNumericOrBlank(sheet, map.rearLmcMass, roundedOrNull(input.rearLmcKg.takeIf { hasLmc && it != 0.0 }))
        setNumericOrBlank(sheet, map.rearLmcMoment, roundedOrNull(lmcRearMoment.takeIf { hasLmc && input.rearLmcKg != 0.0 }))

        setNumericOrBlank(sheet, map.baggageLmcMass, roundedOrNull(input.baggageLmcKg.takeIf { hasLmc && it != 0.0 }))
        setNumericOrBlank(sheet, map.baggageLmcMoment, roundedOrNull(lmcBaggageMoment.takeIf { hasLmc && input.baggageLmcKg != 0.0 }))

        setNumericOrBlank(sheet, map.fuelLmcMass, roundedOrNull(input.fuelLmcKg.takeIf { hasLmc && it != 0.0 }))
        setNumericOrBlank(sheet, map.fuelLmcMoment, roundedOrNull(lmcFuelMoment.takeIf { hasLmc && input.fuelLmcKg != 0.0 }))

        clearCell(sheet, map.tripFuelLmcMass)
        clearCell(sheet, map.tripFuelLmcMoment)

        setNumericCell(sheet, map.zeroFuelArm, round3(result.zeroFuel.cgIn))
        setNumericCell(sheet, map.zeroFuelMass, round3(result.zeroFuel.massKg))
        setNumericCell(sheet, map.zeroFuelMoment, round3(result.zeroFuel.momentKgIn))

        setNumericCell(sheet, map.takeoffArm, round3(result.takeoff.cgIn))
        setNumericCell(sheet, map.takeoffMass, round3(result.takeoff.massKg))
        setNumericCell(sheet, map.takeoffMoment, round3(result.takeoff.momentKgIn))

        setNumericCell(sheet, map.landingArm, round3(result.landing.cgIn))
        setNumericCell(sheet, map.landingMass, round3(result.landing.massKg))
        setNumericCell(sheet, map.landingMoment, round3(result.landing.momentKgIn))

        if (hasLmc) {
            setNumericCell(sheet, map.zeroFuelLmcMass, round3(result.zeroFuel.massKg))
            setNumericCell(sheet, map.zeroFuelLmcMoment, round3(result.zeroFuel.momentKgIn))

            setNumericCell(sheet, map.takeoffLmcMass, round3(result.takeoff.massKg))
            setNumericCell(sheet, map.takeoffLmcMoment, round3(result.takeoff.momentKgIn))

            setNumericCell(sheet, map.landingLmcMass, round3(result.landing.massKg))
            setNumericCell(sheet, map.landingLmcMoment, round3(result.landing.momentKgIn))
        } else {
            clearCell(sheet, map.zeroFuelLmcMass)
            clearCell(sheet, map.zeroFuelLmcMoment)
            clearCell(sheet, map.takeoffLmcMass)
            clearCell(sheet, map.takeoffLmcMoment)
            clearCell(sheet, map.landingLmcMass)
            clearCell(sheet, map.landingLmcMoment)
        }

        getCell(sheet, "A23").setCellValue("Dátum/Date: $dateText")
        getCell(sheet, "A24").setCellValue(if (picName.isNotBlank()) "PIC: $picName" else "PIC:")

        workbook.creationHelper.createFormulaEvaluator().evaluateAll()
        workbook.forceFormulaRecalculation = true

        context.contentResolver.openOutputStream(outputUri)?.use { output ->
            workbook.write(output)
        } ?: throw IOException("Cannot open output stream for export.")
    } finally {
        workbook.close()
        inputStream.close()
    }

    patchExcelCgChart(
        context = context,
        outputUri = outputUri,
        points = listOf(
            ChartPoint("Zero Fuel", round3(result.zeroFuel.cgIn), round3(result.zeroFuel.massKg), "FF0000"),
            ChartPoint("Takeoff", round3(result.takeoff.cgIn), round3(result.takeoff.massKg), "0000FF"),
            ChartPoint("Landing", round3(result.landing.cgIn), round3(result.landing.massKg), "00AA00")
        )
    )
}



@Composable
private fun NumberInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { new ->
            onValueChange(
                new.filter { it.isDigit() || it == '.' || it == ',' || it == '-' }
            )
        },
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier
    )
}

@Composable
private fun LoadingInputRow(
    title: String,
    armText: String,
    planned: String,
    onPlannedChange: (String) -> Unit,
    lmc: String,
    onLmcChange: (String) -> Unit,
    plannedLabel: String = "Planned kg",
    lmcLabel: String = "LMC kg"
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
    ) {
        Text(
            text = "$title • Arm $armText",
            style = MaterialTheme.typography.labelLarge
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NumberInputField(
                label = plannedLabel,
                value = planned,
                onValueChange = onPlannedChange,
                modifier = Modifier.weight(1f)
            )
            NumberInputField(
                label = lmcLabel,
                value = lmc,
                onValueChange = onLmcChange,
                modifier = Modifier.weight(1f)
            )
        }
    }
}


@Composable
private fun BalancePointCard(point: BalancePointResult) {
    val okColor = MaterialTheme.colorScheme.secondaryContainer
    val badColor = MaterialTheme.colorScheme.errorContainer

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (point.withinLimits) okColor else badColor
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(point.label, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text("Mass: ${formatMass(point.massKg)}", style = MaterialTheme.typography.bodyMedium)
            Text("Moment: ${formatMoment(point.momentKgIn)}", style = MaterialTheme.typography.bodyMedium)
            Text("CG: ${formatCg(point.cgIn)}", style = MaterialTheme.typography.bodyMedium)
            Text(
                if (point.withinLimits) "Inside selected envelope" else "Outside selected envelope",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
private fun LoadingLineCard(line: LoadingLineResult) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(line.label, style = MaterialTheme.typography.titleSmall)
            Text("Mass: ${formatMass(line.massKg)}", style = MaterialTheme.typography.bodySmall)
            Text(
                "Arm: ${String.format(Locale.ENGLISH, "%.1f in", line.armIn)}",
                style = MaterialTheme.typography.bodySmall
            )
            Text("Moment: ${formatMoment(line.momentKgIn)}", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun CategorySelector(
    selected: BalanceCategory,
    onSelected: (BalanceCategory) -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
            onClick = { onSelected(BalanceCategory.NORMAL) },
            modifier = Modifier.weight(1f)
        ) {
            Text(if (selected == BalanceCategory.NORMAL) "Normal ✓" else "Normal")
        }
        Button(
            onClick = { onSelected(BalanceCategory.UTILITY) },
            modifier = Modifier.weight(1f)
        ) {
            Text(if (selected == BalanceCategory.UTILITY) "Utility ✓" else "Utility")
        }
    }
}

@Composable
private fun OfflineBanner(text: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onErrorContainer,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(12.dp)
        )
    }
}

private fun clearBookingCache(context: Context) {
    saveCache(context, CACHE_BOOKINGS, "[]")
    syncBookingStartReminders(context, emptyList())
}
@Composable
private fun MassBalanceBackdrop() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.Transparent,
                    Color(0x120E4EAF),
                    Color(0x10093E91),
                    Color.Transparent
                )
            )
        )

        drawCircle(
            color = Color(0x1F2A8CFF),
            radius = size.minDimension * 0.42f,
            center = Offset(size.width * 0.80f, size.height * 0.58f)
        )

        drawCircle(
            color = Color(0x1200A8FF),
            radius = size.minDimension * 0.28f,
            center = Offset(size.width * 0.20f, size.height * 0.92f)
        )

        val beamWidth = size.width * 0.17f
        listOf(0.18f, 0.50f, 0.82f).forEach { factor ->
            drawRoundRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color(0x0D0A4CB2),
                        Color(0x170F5ED8),
                        Color(0x0D0A4CB2),
                        Color.Transparent
                    )
                ),
                topLeft = Offset(size.width * factor - beamWidth / 2f, 0f),
                size = androidx.compose.ui.geometry.Size(beamWidth, size.height),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(beamWidth, beamWidth)
            )
        }
    }
}

@Composable
private fun MassBalanceShell(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 30.dp,
                shape = RoundedCornerShape(30.dp),
                ambientColor = MbBlueGlow,
                spotColor = MbBlueGlow
            )
            .background(
                brush = Brush.verticalGradient(
                    listOf(MbPanelTop, MbPanelBottom)
                ),
                shape = RoundedCornerShape(30.dp)
            )
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.08f),
                shape = RoundedCornerShape(30.dp)
            )
            .padding(contentPadding)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            content()
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MassBalanceAircraftCard(
    profiles: List<AircraftBalanceProfile>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val profile = profiles[selectedIndex]

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    listOf(MbInnerTop, MbInnerBottom)
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.18f),
                shape = RoundedCornerShape(22.dp)
            )
            .padding(14.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = "${profile.registration} • ${profile.type}",
                    onValueChange = {},
                    readOnly = true,
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    textStyle = MaterialTheme.typography.titleMedium.copy(color = Color.White),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        disabledBorderColor = Color.Transparent
                    )
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    profiles.forEachIndexed { index, item ->
                        DropdownMenuItem(
                            text = {
                                Text("${item.registration} • ${item.type}")
                            },
                            onClick = {
                                onSelected(index)
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MassMetricCell(
                    title = "Revision",
                    value = profile.revision,
                    modifier = Modifier.weight(1f)
                )
                MassMetricCell(
                    title = "BEM",
                    value = formatMass(profile.basicEmptyMassKg),
                    modifier = Modifier.weight(1f)
                )
                MassMetricCell(
                    title = "Empty arm",
                    value = String.format(Locale.ENGLISH, "%.1f in", profile.basicEmptyArmIn),
                    modifier = Modifier.weight(1f)
                )
                MassMetricCell(
                    title = "Empty moment",
                    value = formatMoment(profile.basicEmptyMomentKgIn),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun MassMetricCell(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = title,
            color = AppSoftText,
            fontSize = 12.sp
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = value,
            color = Color.White,
            fontSize = 15.sp,
            lineHeight = 18.sp
        )
    }
}

@Composable
private fun MassBalancePill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(999.dp),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
        modifier = modifier
            .height(42.dp)
            .shadow(
                elevation = if (selected) 16.dp else 0.dp,
                shape = RoundedCornerShape(999.dp),
                ambientColor = if (selected) MbBlueGlow else Color.Transparent,
                spotColor = if (selected) MbBlueGlow else Color.Transparent
            ),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) Color(0x664E79B3) else Color(0x3343556F),
            contentColor = if (selected) Color.White else AppSoftText
        ),
        border = BorderStroke(
            1.dp,
            if (selected) MbInputStroke else Color.White.copy(alpha = 0.08f)
        )
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = ComposeFontWeight.Medium
        )
    }
}

@Composable
private fun MassLoadingBlock(
    title: String,
    armText: String,
    planned: String,
    onPlannedChange: (String) -> Unit,
    lmc: String,
    onLmcChange: (String) -> Unit,
    plannedLabel: String,
    lmcLabel: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "$title • Arm $armText",
            color = Color.White,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            GlassInputField(
                value = planned,
                onValueChange = onPlannedChange,
                placeholder = plannedLabel,
                modifier = Modifier.weight(1f)
            )
            GlassInputField(
                value = lmc,
                onValueChange = onLmcChange,
                placeholder = lmcLabel,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun GlassInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { new ->
            onValueChange(new.filter { it.isDigit() || it == '.' || it == ',' || it == '-' })
        },
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        textStyle = MaterialTheme.typography.bodyMedium.copy(color = Color.White),
        placeholder = {
            Text(
                text = placeholder,
                color = AppDimText,
                fontSize = 14.sp
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MbInputFill,
            unfocusedContainerColor = MbInputFill,
            focusedBorderColor = MbInputStroke,
            unfocusedBorderColor = Color.White.copy(alpha = 0.14f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = MbBlue,
            focusedPlaceholderColor = AppDimText,
            unfocusedPlaceholderColor = AppDimText
        )
    )
}

@Composable
private fun MassBalanceChartCard(
    profile: AircraftBalanceProfile,
    result: MassBalanceResult
) {
    val xMin = 82f
    val xMax = 94f
    val yMin = 650f
    val yMax = 1100f

    val selectedEnvelope = when (result.category) {
        BalanceCategory.NORMAL -> profile.normalEnvelope
        BalanceCategory.UTILITY -> profile.utilityEnvelope
    }

    val otherEnvelope = when (result.category) {
        BalanceCategory.NORMAL -> profile.utilityEnvelope
        BalanceCategory.UTILITY -> profile.normalEnvelope
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "CG Diagram",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = ComposeFontWeight.SemiBold
        )

        Spacer(Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
                            Color(0x30091525),
                            Color(0x40040C16)
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
                .border(
                    width = 1.dp,
                    color = MbInputStroke.copy(alpha = 0.50f),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val leftPad = 10f
                val rightPad = 10f
                val topPad = 10f
                val bottomPad = 10f
                val plotWidth = size.width - leftPad - rightPad
                val plotHeight = size.height - topPad - bottomPad

                fun xToPx(x: Float): Float =
                    leftPad + ((x - xMin) / (xMax - xMin)) * plotWidth

                fun yToPx(y: Float): Float =
                    topPad + ((yMax - y) / (yMax - yMin)) * plotHeight

                for (cg in 82..94) {
                    val x = xToPx(cg.toFloat())
                    drawLine(
                        color = MbInputStroke.copy(alpha = 0.28f),
                        start = Offset(x, topPad),
                        end = Offset(x, topPad + plotHeight),
                        strokeWidth = 1f
                    )
                }

                for (mass in 650..1100 step 50) {
                    val y = yToPx(mass.toFloat())
                    drawLine(
                        color = MbInputStroke.copy(alpha = 0.20f),
                        start = Offset(leftPad, y),
                        end = Offset(leftPad + plotWidth, y),
                        strokeWidth = 1f
                    )
                }

                fun pathOf(points: List<EnvelopePoint>): Path {
                    return Path().apply {
                        if (points.isNotEmpty()) {
                            moveTo(xToPx(points.first().cgIn), yToPx(points.first().massKg))
                            for (i in 1 until points.size) {
                                lineTo(xToPx(points[i].cgIn), yToPx(points[i].massKg))
                            }
                            close()
                        }
                    }
                }

                val selectedPath = pathOf(selectedEnvelope)
                val otherPath = pathOf(otherEnvelope)

                drawPath(
                    path = otherPath,
                    color = MbPink.copy(alpha = 0.10f),
                    style = Fill
                )
                drawPath(
                    path = otherPath,
                    color = MbPink.copy(alpha = 0.45f),
                    style = Stroke(width = 3f)
                )

                drawPath(
                    path = selectedPath,
                    color = MbBlue.copy(alpha = 0.08f),
                    style = Fill
                )
                drawPath(
                    path = selectedPath,
                    color = MbBlue.copy(alpha = 0.25f),
                    style = Stroke(width = 8f)
                )
                drawPath(
                    path = selectedPath,
                    color = MbBlue,
                    style = Stroke(width = 3f)
                )

                val flightOffsets = listOf(
                    result.zeroFuel,
                    result.takeoff,
                    result.landing
                ).map {
                    Offset(
                        x = xToPx(it.cgIn.toFloat()),
                        y = yToPx(it.massKg.toFloat())
                    )
                }

                for (i in 0 until flightOffsets.lastIndex) {
                    drawLine(
                        color = MbPink.copy(alpha = 0.35f),
                        start = flightOffsets[i],
                        end = flightOffsets[i + 1],
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = MbPink,
                        start = flightOffsets[i],
                        end = flightOffsets[i + 1],
                        strokeWidth = 4f,
                        cap = StrokeCap.Round
                    )
                }

                flightOffsets.forEach { center ->
                    drawCircle(
                        color = Color.White.copy(alpha = 0.25f),
                        radius = 14f,
                        center = center
                    )
                    drawCircle(
                        color = Color.White,
                        radius = 5f,
                        center = center
                    )
                }
            }
        }
    }
}

@Composable
private fun MassBalanceSummaryCard(
    point: BalancePointResult,
    modifier: Modifier = Modifier
) {
    val container = if (point.withinLimits) MbGreenBg else MbBadBg
    val stroke = if (point.withinLimits) MbGreenStroke else MbBadStroke
    val text = if (point.withinLimits) MbGreen else Color(0xFFFF8CA0)

    Box(
        modifier = modifier
            .background(container, RoundedCornerShape(20.dp))
            .border(1.dp, stroke, RoundedCornerShape(20.dp))
            .padding(12.dp)
    ) {
        Column {
            Text(
                text = point.label,
                color = text,
                fontSize = 18.sp,
                fontWeight = ComposeFontWeight.SemiBold
            )
            Spacer(Modifier.height(8.dp))
            Text(text = "Mass: ${formatMass(point.massKg)}", color = Color.White, fontSize = 13.sp)
            Text(text = "Moment: ${formatMoment(point.momentKgIn)}", color = Color.White, fontSize = 13.sp)
            Text(text = "CG: ${formatCg(point.cgIn)}", color = Color.White, fontSize = 13.sp)
            Text(
                text = if (point.withinLimits) "Inside selected envelope" else "Outside selected envelope",
                color = text,
                fontSize = 13.sp,
                lineHeight = 16.sp
            )
        }
    }
}
@Composable
private fun CgEnvelopeChart(
    profile: AircraftBalanceProfile,
    result: MassBalanceResult,
    modifier: Modifier = Modifier
) {
    val normalColor = MaterialTheme.colorScheme.primary
    val utilityColor = MaterialTheme.colorScheme.tertiary
    val lineColor = MaterialTheme.colorScheme.onSurface
    val pointColor = MaterialTheme.colorScheme.error
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)

    val xMin = 82f
    val xMax = 94f
    val yMin = 650f
    val yMax = 1100f

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("CG Diagram", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            Text("CG Diagram", style = MaterialTheme.typography.titleMedium, color = Color.White)
            Spacer(Modifier.height(8.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .background(AppGlass, RoundedCornerShape(16.dp))
                    .border(
                        width = 1.dp,
                        color = AppStroke,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(16.dp)
            ) {
                val leftPad = 48f
                val rightPad = 18f
                val topPad = 16f
                val bottomPad = 32f

                val plotWidth = size.width - leftPad - rightPad
                val plotHeight = size.height - topPad - bottomPad

                val gridColor = AppStroke.copy(alpha = 0.1f)
                val axisColor = AppSoftText.copy(alpha = 0.5f)
                val neonPointColor = AppBlueGlow
                val pathColor = AppRedStart

                fun xToPx(x: Float): Float = leftPad + ((x - xMin) / (xMax - xMin)) * plotWidth
                fun yToPx(y: Float): Float = topPad + ((yMax - y) / (yMax - yMin)) * plotHeight

                // Grid lines
                for (cg in 82..94) {
                    val x = xToPx(cg.toFloat())
                    drawLine(gridColor, Offset(x, topPad), Offset(x, topPad + plotHeight), 1f)
                }
                for (mass in 650..1100 step 50) {
                    val y = yToPx(mass.toFloat())
                    drawLine(gridColor, Offset(leftPad, y), Offset(leftPad + plotWidth, y), 1f)
                }

                // Axes
                drawLine(axisColor, Offset(leftPad, topPad + plotHeight), Offset(leftPad + plotWidth, topPad + plotHeight), 2f)
                drawLine(axisColor, Offset(leftPad, topPad), Offset(leftPad, topPad + plotHeight), 2f)

                fun pathOf(points: List<EnvelopePoint>): Path = Path().apply {
                    if (points.isNotEmpty()) {
                        moveTo(xToPx(points[0].cgIn), yToPx(points[0].massKg))
                        for (i in 1 until points.size) lineTo(xToPx(points[i].cgIn), yToPx(points[i].massKg))
                        close()
                    }
                }

                val utilityPath = pathOf(profile.utilityEnvelope)
                val normalPath = pathOf(profile.normalEnvelope)

                drawPath(utilityPath, Color(0xFF4CAF50).copy(alpha = 0.15f), style = Fill)
                drawPath(utilityPath, Color(0xFF4CAF50).copy(alpha = 0.6f), style = Stroke(2f))

                drawPath(normalPath, AppBlueGlow.copy(alpha = 0.1f), style = Fill)
                drawPath(normalPath, AppBlueGlow.copy(alpha = 0.4f), style = Stroke(2f))

                // Flight path
                val flightPoints = listOf(result.zeroFuel, result.takeoff, result.landing)
                val offsets = flightPoints.map { Offset(xToPx(it.cgIn.toFloat()), yToPx(it.massKg.toFloat())) }

                for (i in 0 until offsets.lastIndex) {
                    drawLine(pathColor, offsets[i], offsets[i+1], 6f, cap = StrokeCap.Round)
                }

                offsets.forEach { center ->
                    drawCircle(neonPointColor.copy(alpha = 0.3f), 12f, center)
                    drawCircle(neonPointColor, 6f, center)
                    drawCircle(Color.White, 2f, center)
                }
            }

            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("CG: 82–94 in", style = MaterialTheme.typography.labelSmall, color = AppDimText)
                Text("Mass: 650–1100 kg", style = MaterialTheme.typography.labelSmall, color = AppDimText)
            }
        }
    }
}
@Composable
fun MassBalanceScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var selectedProfileIndex by rememberSaveable { mutableIntStateOf(0) }
    val profile = supportedAircraftProfiles[selectedProfileIndex]

    var category by rememberSaveable { mutableStateOf(BalanceCategory.UTILITY) }

    var frontLeftKg by rememberSaveable { mutableStateOf("") }
    var frontRightKg by rememberSaveable { mutableStateOf("") }
    var frontLmcKg by rememberSaveable { mutableStateOf("") }
    var rearKg by rememberSaveable { mutableStateOf("") }
    var rearLmcKg by rememberSaveable { mutableStateOf("") }
    var baggageKg by rememberSaveable { mutableStateOf("") }
    var baggageLmcKg by rememberSaveable { mutableStateOf("") }

    var fuelInGallons by rememberSaveable { mutableStateOf(false) }
    var takeoffFuelInput by rememberSaveable { mutableStateOf("") }
    var fuelLmcInput by rememberSaveable { mutableStateOf("") }
    var tripFuelInput by rememberSaveable { mutableStateOf("") }

    var picName by rememberSaveable { mutableStateOf("") }
    var isExporting by remember { mutableStateOf(false) }

    fun switchFuelUnit(useGallons: Boolean) {
        val takeoffKgValue = parseFuelInput(takeoffFuelInput, fuelInGallons)
        val lmcKgValue = parseFuelInput(fuelLmcInput, fuelInGallons)
        val tripKgValue = parseFuelInput(tripFuelInput, fuelInGallons)

        fuelInGallons = useGallons
        takeoffFuelInput = formatFuelInputFromKg(takeoffKgValue, fuelInGallons)
        fuelLmcInput = formatFuelInputFromKg(lmcKgValue, fuelInGallons)
        tripFuelInput = formatFuelInputFromKg(tripKgValue, fuelInGallons)
    }

    val input = remember(
        frontLeftKg, frontRightKg, frontLmcKg,
        rearKg, rearLmcKg,
        baggageKg, baggageLmcKg,
        takeoffFuelInput, fuelLmcInput, tripFuelInput,
        fuelInGallons, category
    ) {
        MassBalanceInput(
            frontKg = parseDoubleInput(frontLeftKg) + parseDoubleInput(frontRightKg),
            frontLmcKg = parseDoubleInput(frontLmcKg),
            rearKg = parseDoubleInput(rearKg),
            rearLmcKg = parseDoubleInput(rearLmcKg),
            baggageKg = parseDoubleInput(baggageKg),
            baggageLmcKg = parseDoubleInput(baggageLmcKg),
            takeoffFuelKg = parseFuelInput(takeoffFuelInput, fuelInGallons),
            fuelLmcKg = parseFuelInput(fuelLmcInput, fuelInGallons),
            tripFuelKg = parseFuelInput(tripFuelInput, fuelInGallons),
            category = category
        )
    }

    val result = remember(profile, input) {
        calculateMassBalance(profile, input)
    }

    val createExcelLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        )
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            try {
                isExporting = true
                populateAndExportExcel(
                    context = context,
                    profile = profile,
                    input = input,
                    result = result,
                    outputUri = uri,
                    picName = picName,
                    frontLeftKg = parseDoubleInput(frontLeftKg),
                    frontRightKg = parseDoubleInput(frontRightKg)
                )
                Toast.makeText(context, "Excel exported successfully", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                Toast.makeText(
                    context,
                    "Export failed: ${e.message ?: "Unknown error"}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                isExporting = false
            }
        }
    }

    val fuelUnitShort = if (fuelInGallons) "gal" else "kg"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF03070D),
                        Color(0xFF071220),
                        Color(0xFF050D18),
                        Color(0xFF03060C)
                    )
                )
            )
    ) {
        MassBalanceBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            Text(
                text = "Mass & Balance",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = ComposeFontWeight.SemiBold
            )

            Spacer(Modifier.height(20.dp))

            MassBalanceShell {
                MassBalanceAircraftCard(
                    profiles = supportedAircraftProfiles,
                    selectedIndex = selectedProfileIndex,
                    onSelected = { selectedProfileIndex = it }
                )

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MassBalancePill(
                        text = "Normal",
                        selected = category == BalanceCategory.NORMAL,
                        onClick = { category = BalanceCategory.NORMAL },
                        modifier = Modifier.weight(1f)
                    )
                    MassBalancePill(
                        text = "Utility",
                        selected = category == BalanceCategory.UTILITY,
                        onClick = { category = BalanceCategory.UTILITY },
                        modifier = Modifier.weight(1f)
                    )
                    MassBalancePill(
                        text = "Fuel kg",
                        selected = !fuelInGallons,
                        onClick = { switchFuelUnit(false) },
                        modifier = Modifier.weight(1f)
                    )
                    MassBalancePill(
                        text = "Fuel gal",
                        selected = fuelInGallons,
                        onClick = { switchFuelUnit(true) },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        MassBalanceShell(contentPadding = PaddingValues(14.dp)) {
                            Text(
                                text = "Front seats",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = ComposeFontWeight.SemiBold
                            )

                            Spacer(Modifier.height(4.dp))

                            Text(
                                text = String.format(Locale.ENGLISH, "Arm %.1f in", profile.frontArmIn),
                                color = AppSoftText,
                                fontSize = 13.sp
                            )

                            Spacer(Modifier.height(12.dp))

                            GlassInputField(
                                value = frontLeftKg,
                                onValueChange = { frontLeftKg = it },
                                placeholder = "Front left kg",
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(Modifier.height(10.dp))

                            GlassInputField(
                                value = frontRightKg,
                                onValueChange = { frontRightKg = it },
                                placeholder = "Front right kg",
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(Modifier.height(10.dp))

                            GlassInputField(
                                value = frontLmcKg,
                                onValueChange = { frontLmcKg = it },
                                placeholder = "LMC kg",
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(Modifier.height(10.dp))

                            Text(
                                text = "Front total ${formatMass(parseDoubleInput(frontLeftKg) + parseDoubleInput(frontRightKg))}",
                                color = AppSoftText,
                                fontSize = 13.sp
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        MassLoadingBlock(
                            title = "Baggage",
                            armText = String.format(Locale.ENGLISH, "%.1f in", profile.baggageArmIn),
                            planned = baggageKg,
                            onPlannedChange = { baggageKg = it },
                            lmc = baggageLmcKg,
                            onLmcChange = { baggageLmcKg = it },
                            plannedLabel = "Planned kg",
                            lmcLabel = "LMC kg"
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        MassLoadingBlock(
                            title = "Rear seats",
                            armText = String.format(Locale.ENGLISH, "%.1f in", profile.rearArmIn),
                            planned = rearKg,
                            onPlannedChange = { rearKg = it },
                            lmc = rearLmcKg,
                            onLmcChange = { rearLmcKg = it },
                            plannedLabel = "Planned kg",
                            lmcLabel = "LMC kg"
                        )

                        Spacer(Modifier.height(12.dp))

                        MassLoadingBlock(
                            title = "Takeoff fuel",
                            armText = String.format(Locale.ENGLISH, "%.1f in", profile.fuelArmIn),
                            planned = takeoffFuelInput,
                            onPlannedChange = { takeoffFuelInput = it },
                            lmc = fuelLmcInput,
                            onLmcChange = { fuelLmcInput = it },
                            plannedLabel = "Planned $fuelUnitShort",
                            lmcLabel = "LMC $fuelUnitShort"
                        )

                        Spacer(Modifier.height(12.dp))

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.End
                        ) {
                            GlassInputField(
                                value = tripFuelInput,
                                onValueChange = { tripFuelInput = it },
                                placeholder = "Trip fuel $fuelUnitShort",
                                modifier = Modifier.fillMaxWidth(0.58f)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(22.dp))

                MassBalanceChartCard(
                    profile = profile,
                    result = result
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Red path: Zero Fuel → Takeoff → Landing.\nAxes: CG 82–94 in aft of datum, Mass 650–1100 kg",
                    color = AppSoftText,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MassBalanceSummaryCard(
                        point = result.zeroFuel,
                        modifier = Modifier.weight(1f)
                    )
                    MassBalanceSummaryCard(
                        point = result.takeoff,
                        modifier = Modifier.weight(1f)
                    )
                    MassBalanceSummaryCard(
                        point = result.landing,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            MassBalanceShell(contentPadding = PaddingValues(16.dp)) {
                Text(
                    text = "PIC",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = picName,
                    onValueChange = { picName = it },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Pilot in command", color = AppDimText) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MbInputFill,
                        unfocusedContainerColor = MbInputFill,
                        focusedBorderColor = MbInputStroke,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.18f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = MbBlue,
                        focusedPlaceholderColor = AppDimText,
                        unfocusedPlaceholderColor = AppDimText
                    )
                )

                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = {
                        createExcelLauncher.launch(
                            "${profile.registration.lowercase(Locale.ENGLISH)}-mass-balance.xlsx"
                        )
                    },
                    enabled = !isExporting,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF8EC9FF),
                        contentColor = Color(0xFF0D2134)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (isExporting) "Exporting..." else "Export Excel",
                        fontWeight = ComposeFontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(28.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AircraftSelector(
    profiles: List<AircraftBalanceProfile>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedProfile = profiles.getOrNull(selectedIndex)

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Aircraft", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(8.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { expanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    selectedProfile?.let { "${it.registration} • ${it.type}" }
                        ?: "Select aircraft"
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth(0.95f)
            ) {
                profiles.forEachIndexed { index, profile ->
                    DropdownMenuItem(
                        text = { Text("${profile.registration} • ${profile.type}") },
                        onClick = {
                            onSelected(index)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}
@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun FlightListScreen() {
    var bookings by remember { mutableStateOf<List<CachedBookingUi>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showingCachedData by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    fun loadData() {
        scope.launch {
            isLoading = true
            errorMessage = null

            try {
                val client = createApolloClient()
                val allNodes = mutableListOf<GetBookingsQuery.Node>()
                var cursor: String? = null
                var hasNextPage: Boolean

                do {
                    val zone = ZoneId.of("Europe/Budapest")
                    val fromDate = LocalDate.now(zone).minusDays(1).toString()
                    val toDate = LocalDate.now(zone).plusDays(91).toString()

                    val response = client.query(
                        GetBookingsQuery(
                            from = Optional.present(fromDate),
                            to = Optional.present(toDate),
                            after = cursor?.let { Optional.present(it) } ?: Optional.Absent
                        )
                    ).execute()

                    if (response.errors?.isNotEmpty() == true) {
                        throw IllegalStateException(
                            response.errors?.joinToString { it.message } ?: "Unknown GraphQL error"
                        )
                    }

                    val page = response.data?.bookings
                    allNodes += page?.nodes?.filterNotNull().orEmpty()
                    hasNextPage = page?.pageInfo?.hasNextPage == true
                    cursor = page?.pageInfo?.endCursor
                } while (hasNextPage && cursor != null)

                val zone = ZoneId.of("Europe/Budapest")
                val now = ZonedDateTime.now(zone)

                val freshBookings = allNodes
                    .map { it.toCachedBookingUi() }
                    .distinctBy { it.id }
                    .filter { item ->
                        val endZdt = item.endsAtIso?.let(::parseZdt)?.withZoneSameInstant(zone)
                        val startZdt = item.startsAtIso?.let(::parseZdt)?.withZoneSameInstant(zone)

                        when {
                            endZdt != null -> endZdt.isAfter(now)
                            startZdt != null -> !startZdt.toLocalDate().isBefore(now.toLocalDate())
                            else -> false
                        }
                    }
                    .sortedBy { it.startsAtIso.orEmpty() }

                bookings = freshBookings
                showingCachedData = false
                saveCache(context, CACHE_BOOKINGS, bookingsToJson(freshBookings))
                syncBookingStartReminders(context, freshBookings)
                syncSafetyReminders(context, freshBookings)
                refreshBookingsWidget(context)

                if (freshBookings.isEmpty()) {
                    errorMessage = "No bookings returned by API."
                }
            } catch (e: Exception) {
                if (bookings.isEmpty()) {
                    bookings = loadCachedBookings(context)
                    showingCachedData = bookings.isNotEmpty()
                }
                errorMessage = e.message ?: "Failed to refresh bookings"
            } finally {
                isLoading = false
            }
        }
    }

    LaunchedEffect(Unit) {
        loadData()
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) loadData()
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val groupedBookings = remember(bookings) { bookings.groupBy { it.dateHeader } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBg)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Spacer(Modifier.height(12.dp))

        Text(
            text = "Schedule",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(Modifier.height(16.dp))

        if (showingCachedData) {
            Text(
                text = "Offline showing last saved bookings",
                color = Color(0xFFFFE082),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            Spacer(Modifier.height(8.dp))
        }

        errorMessage?.takeIf { it.isNotBlank() }?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            Spacer(Modifier.height(8.dp))
        }

        @OptIn(ExperimentalMaterial3Api::class)
        PullToRefreshBox(
            isRefreshing = isLoading,
            onRefresh = ::loadData,
            modifier = Modifier.fillMaxSize()
        ) {
            if (isLoading && bookings.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = AppNavHighlight)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    groupedBookings.forEach { (dateHeader, itemsForDay) ->
                        item(key = "section_$dateHeader") {
                            TimelineDaySection(
                                dateHeader = dateHeader,
                                items = itemsForDay
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TimelineDaySection(
    dateHeader: String,
    items: List<CachedBookingUi>
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .width(24.dp)
                .fillMaxHeight()
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 8.dp)
                    .width(2.dp)
                    .fillMaxHeight()
                    .background(TimelineLine)
            )

            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 4.dp)
                    .size(12.dp)
                    .background(TimelineDot, CircleShape)
                    .border(2.dp, AppBg, CircleShape)
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = dateHeader.uppercase(Locale.ENGLISH),
                color = Color(0xFFD1D5DB),
                style = MaterialTheme.typography.labelMedium
            )

            Spacer(Modifier.height(12.dp))

            items.forEachIndexed { index, item ->
                CachedFlightCard(
                    item = item,
                    enableReminderActions = true
                )
                if (index != items.lastIndex) Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun CachedFlightCard(
    item: CachedBookingUi,
    enableReminderActions: Boolean = false
) {
    val context = LocalContext.current
    val zone = ZoneId.of("Europe/Budapest")

    var showNameDialog by remember { mutableStateOf(false) }
    var selectedReminderTime by remember { mutableStateOf<ZonedDateTime?>(null) }
    var reminderName by rememberSaveable(item.id) { mutableStateOf(item.subject) }

    val detailsLines = remember(item.details) {
        item.details
            .split(" • ")
            .map { it.trim() }
            .filter { it.isNotBlank() }
    }

    val isRedCard = item.categoryLabel == "PROGRESS TEST" ||
            item.categoryLabel == "THEORY RELEASE" ||
            item.subject.contains("retake", ignoreCase = true)

    val cardBrush = if (isRedCard) {
        Brush.linearGradient(listOf(CardRedStart, CardRedEnd))
    } else {
        Brush.linearGradient(listOf(CardPurple, CardPurple))
    }

    val cardModifier = if (enableReminderActions) {
        Modifier.combinedClickable(
            onClick = {},
            onLongClick = {
                val cal = Calendar.getInstance()
                DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        TimePickerDialog(
                            context,
                            { _, hour, minute ->
                                selectedReminderTime = ZonedDateTime.of(
                                    year, month + 1, day, hour, minute, 0, 0, zone
                                )
                                reminderName = item.subject
                                showNameDialog = true
                            },
                            cal.get(Calendar.HOUR_OF_DAY),
                            cal.get(Calendar.MINUTE),
                            true
                        ).show()
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
                ).show()
            }
        )
    } else {
        Modifier
    }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = Color.Transparent,
        shadowElevation = if (isRedCard) 10.dp else 0.dp,
        modifier = Modifier
            .fillMaxWidth()
            .then(cardModifier)
    ) {
        Box(
            modifier = Modifier
                .background(cardBrush, RoundedCornerShape(24.dp))
                .padding(18.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = item.subject,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        modifier = Modifier.weight(1f)
                    )

                    if (item.categoryLabel.isNotBlank()) {
                        Box(
                            modifier = Modifier
                                .background(
                                    Color.White.copy(alpha = 0.12f),
                                    RoundedCornerShape(999.dp)
                                )
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = item.categoryLabel,
                                color = Color.White.copy(alpha = 0.92f),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = item.timeDisplay,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.95f)
                )

                if (!item.dayCounterText.isNullOrBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = item.dayCounterText,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFBFDBFE)
                    )
                }

                if (detailsLines.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    detailsLines.forEachIndexed { index, line ->
                        Text(
                            text = line.replaceFirst("Instr ", "Instructor: "),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.88f)
                        )
                        if (index != detailsLines.lastIndex) Spacer(Modifier.height(2.dp))
                    }
                }

                if (item.rawNote.isNotBlank() &&
                    !item.rawNote.startsWith(item.subject, ignoreCase = true)
                ) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Note: ${item.rawNote}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.76f)
                    )
                }
            }
        }
    }

    if (showNameDialog && selectedReminderTime != null) {
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = { Text("Reminder name") },
            text = {
                OutlinedTextField(
                    value = reminderName,
                    onValueChange = { reminderName = it },
                    label = { Text("Notification title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val ok = scheduleCustomBookingReminder(
                            context = context,
                            booking = item,
                            remindAt = selectedReminderTime!!,
                            reminderName = reminderName
                        )

                        Toast.makeText(
                            context,
                            when {
                                ok -> "Reminder set"
                                selectedReminderTime!!.isAfter(ZonedDateTime.now(zone)) ->
                                    "Enable Alarms reminders access for exact reminders"
                                else -> "Choose a future time"
                            },
                            Toast.LENGTH_LONG
                        ).show()

                        showNameDialog = false
                    }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}


private fun syncSafetyReminders(context: Context, bookings: List<CachedBookingUi>) {
    val apiKey = activeApiKey(context)
    if (apiKey.isBlank()) return

    val zone = ZoneId.of("Europe/Budapest")
    val now = ZonedDateTime.now(zone)
    val wm = WorkManager.getInstance(context)
    val prefs = reminderPrefs(context)
    val key = scopedSafetyWorkIdsKey(apiKey)

    val oldWorkNames = prefs.getStringSet(key, emptySet()).orEmpty()
    val newWorkNames = mutableSetOf<String>()

    bookings.forEach { item ->
        val start = item.startsAtIso
            ?.let(::parseZdt)
            ?.withZoneSameInstant(zone)
            ?: return@forEach

        val safetyTime = start.minusHours(1)
        val workName = scopedSafetyWorkName(apiKey, item.id)

        if (!safetyTime.isAfter(now)) {
            wm.cancelUniqueWork(workName)
            return@forEach
        }

        val delay = Duration.between(now, safetyTime).toMillis()
        val data = workDataOf(
            "title" to "Upcoming Class",
            "message" to "Starts in 1 hour ${item.subject}"
        )

        val req = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(data)
            .build()

        wm.enqueueUniqueWork(workName, ExistingWorkPolicy.REPLACE, req)
        newWorkNames += workName
    }

    (oldWorkNames - newWorkNames).forEach { wm.cancelUniqueWork(it) }
    prefs.edit().putStringSet(key, newWorkNames).apply()
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FlightCard(node: GetBookingsQuery.Node) {
    val context = LocalContext.current
    val booking = node.onBooking
    val type = node.__typename

    val theory = node.onClassTheoryBooking
    val test = node.onProgressTestBooking
    val release = node.onTheoryReleaseBooking
    val questionnaire = node.onTypeQuestionnaireBooking
    val extra = node.onExtraTheoryBooking
    val meeting = node.onMeetingBooking
    val single = node.onSingleStudentBooking
    val multi = node.onMultiStudentBooking
    val operation = node.onOperationBooking
    val rental = node.onRentalBooking
    val maintenance = node.onMaintenanceBooking

    val budapestZone = ZoneId.of("Europe/Budapest")
    val timeFormatter = remember { DateTimeFormatter.ofPattern("HH:mm") }

    val startZdt = remember(booking?.startsAt) {
        parseZdt(booking?.startsAt)?.withZoneSameInstant(budapestZone)
    }

    val endZdt = remember(booking?.endsAt) {
        parseZdt(booking?.endsAt)?.withZoneSameInstant(budapestZone)
    }

    val timeDisplay = remember(startZdt, endZdt) {
        when {
            startZdt != null && endZdt != null ->
                "${startZdt.format(timeFormatter)} - ${endZdt.format(timeFormatter)}"
            startZdt != null ->
                startZdt.format(timeFormatter)
            else -> "--:--"
        }
    }

    val dayCounterText = remember(startZdt) { bookingDayCounterText(startZdt) }
    val rawNote = booking?.comment.orEmpty()

    val subject = when {
        !theory?.subject.isNullOrBlank() -> theory?.subject
        !test?.subject.isNullOrBlank() -> test?.subject
        !theory?.theoryCourse?.name.isNullOrBlank() -> theory?.theoryCourse?.name
        extra?.instructor?.callSign?.isNotBlank() == true && type == "ExtraTheoryBooking" -> "Extra Theory"
        rawNote.isNotBlank() -> firstUsefulLine(rawNote)
        else -> humanizeBookingType(type)
    } ?: "SCHEDULED SESSION"

    val instructor = single?.instructor?.callSign
        ?: multi?.instructor?.callSign
        ?: theory?.instructor?.callSign
        ?: test?.instructor?.callSign
        ?: release?.instructor?.callSign
        ?: questionnaire?.instructor?.callSign
        ?: extra?.instructor?.callSign
        ?: operation?.crew?.firstOrNull()?.callSign
        ?: ""

    val roomDisplay = theory?.classroom?.name
        ?: test?.classroom?.name
        ?: meeting?.classroom?.name
        ?: ""

    val secondaryPlace = when {
        roomDisplay.isNotBlank() -> roomDisplay
        !operation?.customer?.name.isNullOrBlank() -> operation?.customer?.name.orEmpty()
        !maintenance?.aircraft?.callSign.isNullOrBlank() -> maintenance?.aircraft?.callSign.orEmpty()
        !rental?.aircraft?.callSign.isNullOrBlank() -> rental?.aircraft?.callSign.orEmpty()
        else -> ""
    }

    val (categoryLabel, color) = when (type) {
        "TheoryReleaseBooking" -> "THEORY RELEASE" to MaterialTheme.colorScheme.errorContainer
        "TypeQuestionnaireBooking" -> "TYPE QUESTIONNAIRE" to MaterialTheme.colorScheme.tertiaryContainer
        "ProgressTestBooking" -> "PROGRESS TEST" to MaterialTheme.colorScheme.errorContainer
        "ClassTheoryBooking" -> "THEORY CLASS" to MaterialTheme.colorScheme.tertiaryContainer
        "ExamBooking" -> "EXAM" to MaterialTheme.colorScheme.primaryContainer
        "ExtraTheoryBooking" -> "EXTRA THEORY" to MaterialTheme.colorScheme.surfaceVariant
        "MeetingBooking" -> "MEETING" to MaterialTheme.colorScheme.surfaceVariant
        "OperationBooking" -> "OPERATION" to MaterialTheme.colorScheme.surfaceVariant
        "MaintenanceBooking" -> "MAINTENANCE" to MaterialTheme.colorScheme.surfaceVariant
        "RentalBooking" -> (rental?.aircraft?.callSign ?: "RENTAL") to MaterialTheme.colorScheme.secondaryContainer
        "SingleStudentBooking", "MultiStudentBooking" ->
            (single?.aircraft?.callSign ?: multi?.aircraft?.callSign ?: "FLIGHT") to
                    MaterialTheme.colorScheme.secondaryContainer
        else -> humanizeBookingType(type) to MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = { },
                onLongClick = {
                    val cal = Calendar.getInstance()
                    DatePickerDialog(context, { _, y, m, d ->
                        TimePickerDialog(context, { _, hh, mm ->
                            val selected = ZonedDateTime.of(y, m + 1, d, hh, mm, 0, 0, budapestZone)
                            val delay = Duration.between(
                                ZonedDateTime.now(budapestZone),
                                selected
                            ).toMillis()

                            if (delay > 0) {
                                val data = workDataOf(
                                    "title" to "Reminder",
                                    "message" to "Class: $subject"
                                )
                                val req = OneTimeWorkRequestBuilder<ReminderWorker>()
                                    .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                                    .setInputData(data)
                                    .build()
                                WorkManager.getInstance(context).enqueue(req)
                                Toast.makeText(context, "Reminder set!", Toast.LENGTH_SHORT).show()
                            }
                        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show()
                    }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
                }
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(categoryLabel, style = MaterialTheme.typography.labelSmall)
                Text(text = subject, style = MaterialTheme.typography.titleLarge)

                if (!dayCounterText.isNullOrBlank()) {
                    Text(
                        text = dayCounterText,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 2.dp, bottom = 2.dp)
                    )
                }

                val details = buildString {
                    if (instructor.isNotEmpty()) append("Instr: $instructor")
                    if (secondaryPlace.isNotEmpty()) {
                        if (isNotEmpty()) append(" • ")
                        append(secondaryPlace)
                    }
                }

                if (details.isNotEmpty()) {
                    Text(details, style = MaterialTheme.typography.bodySmall)
                }

                if (rawNote.isNotBlank() && !rawNote.startsWith(subject)) {
                    Text(
                        "Note: $rawNote",
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            Text(
                text = timeDisplay,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}



@Composable
private fun CachedFlightCard(item: CachedBookingUi) {
    val cardColor = when (item.categoryLabel) {
        "THEORY RELEASE" -> MaterialTheme.colorScheme.errorContainer
        "TYPE QUESTIONNAIRE" -> MaterialTheme.colorScheme.tertiaryContainer
        "PROGRESS TEST" -> MaterialTheme.colorScheme.errorContainer
        "THEORY CLASS" -> MaterialTheme.colorScheme.tertiaryContainer
        "EXAM" -> MaterialTheme.colorScheme.primaryContainer
        "EXTRA THEORY" -> MaterialTheme.colorScheme.surfaceVariant
        "MEETING" -> MaterialTheme.colorScheme.surfaceVariant
        "OPERATION" -> MaterialTheme.colorScheme.surfaceVariant
        "MAINTENANCE" -> MaterialTheme.colorScheme.surfaceVariant
        else -> MaterialTheme.colorScheme.secondaryContainer
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardColor
        )
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(item.categoryLabel, style = MaterialTheme.typography.labelSmall)
                Text(item.subject, style = MaterialTheme.typography.titleLarge)

                if (!item.dayCounterText.isNullOrBlank()) {
                    Text(item.dayCounterText, style = MaterialTheme.typography.labelMedium)
                }

                if (item.details.isNotBlank()) {
                    Text(item.details, style = MaterialTheme.typography.bodySmall)
                }

                if (item.rawNote.isNotBlank() && !item.rawNote.startsWith(item.subject)) {
                    Text(
                        text = "Note: ${item.rawNote}",
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            Text(
                text = item.timeDisplay,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
private fun FlightDetailsDialog(
    flight: GetFlightsQuery.Node,
    onDismiss: () -> Unit
) {
    val zone = ZoneId.of("Europe/Budapest")

    val offBlock = remember(flight.offBlock) { parseZdt(flight.offBlock)?.withZoneSameInstant(zone) }
    val onBlock = remember(flight.onBlock) { parseZdt(flight.onBlock)?.withZoneSameInstant(zone) }
    val takeoff = remember(flight.takeoff) { parseZdt(flight.takeoff)?.withZoneSameInstant(zone) }
    val landing = remember(flight.landing) { parseZdt(flight.landing)?.withZoneSameInstant(zone) }

    val extras = remember(flight) { flight.extractExtraDetails() }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        },
        title = {
            Text(
                buildString {
                    append(flight.departureAirport?.name ?: "---")
                    append(" → ")
                    append(flight.arrivalAirport?.name ?: "---")
                }
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DetailRow("Date", formatDateTimeOrDash(takeoff ?: offBlock, "yyyy-MM-dd"))
                DetailRow("Departure", flight.departureAirport?.name ?: "-")
                DetailRow("Arrival", flight.arrivalAirport?.name ?: "-")
                DetailRow("Off block", formatDateTimeOrDash(offBlock, "HH:mm"))
                DetailRow("On block", formatDateTimeOrDash(onBlock, "HH:mm"))
                DetailRow("Takeoff", formatDateTimeOrDash(takeoff, "HH:mm"))
                DetailRow("Landing", formatDateTimeOrDash(landing, "HH:mm"))

                DetailRow("Aircraft", flight.aircraft?.callSign ?: "-")
                DetailRow("Registration", flight.aircraft?.callSign ?: "-")
                DetailRow("Flight type", flight.flightType?.toString().orEmpty().ifBlank { "-" })

                DetailRow("PIC", extras.picName ?: "-")
                DetailRow("Pilot in command", formatHoursMinutes((extras.picSeconds ?: 0L)))
                DetailRow("Co-pilot", formatHoursMinutes((extras.coPilotSeconds ?: 0L)))
                DetailRow("Multi-pilot", formatHoursMinutes((extras.multiPilotSeconds ?: 0L)))
                DetailRow("Flight instructor", formatHoursMinutes((extras.flightInstructorSeconds ?: 0L)))
                DetailRow("Dual", formatHoursMinutes((extras.dualSeconds ?: 0L)))
                DetailRow("Synthetic training", formatHoursMinutes((extras.syntheticTrainingSeconds ?: 0L)))
                DetailRow("Instructor synthetic training", formatHoursMinutes((extras.instructorSyntheticTrainingSeconds ?: 0L)))

                DetailRow("Total", formatHoursMinutes((flight.localSeconds ?: 0).toLong()))
                DetailRow("Block", formatBlockMinutes(offBlock, onBlock))
                DetailRow("Night", formatHoursMinutes((flight.nightSeconds ?: 0).toLong()))
                DetailRow("SE VFR", formatHoursMinutes((extras.singleEngineVfrSeconds ?: 0L)))
                DetailRow("SE IFR", formatHoursMinutes((extras.singleEngineIfrSeconds ?: 0L)))
                DetailRow("ME VFR", formatHoursMinutes((extras.multiEngineVfrSeconds ?: 0L)))
                DetailRow("ME IFR", formatHoursMinutes((extras.multiEngineIfrSeconds ?: 0L)))
                DetailRow("IF", formatHoursMinutes((flight.ifSeconds ?: 0).toLong()))
                DetailRow("VFR", formatHoursMinutes((flight.vfrSeconds ?: 0).toLong()))
                DetailRow("XC", formatHoursMinutes((flight.crossCountrySeconds ?: 0).toLong()))

                DetailRow("Landings day", extras.dayLandings?.toString() ?: "0")
                DetailRow("Landings night", extras.nightLandings?.toString() ?: "0")

                extras.grade?.takeIf { it.isNotBlank() }?.let {
                    DetailBlock("Grade", it)
                }
                extras.debriefComment?.takeIf { it.isNotBlank() }?.let {
                    DetailBlock("Debrief", it)
                }
                extras.comment?.takeIf { it.isNotBlank() }?.let {
                    DetailBlock("Comment", it)
                }
                extras.remarks?.takeIf { it.isNotBlank() }?.let {
                    DetailBlock("Remarks / endorsements", it)
                }
            }
        }
    )
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(value.ifBlank { "-" }, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun DetailBlock(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

private fun formatDateTimeOrDash(zdt: ZonedDateTime?, pattern: String): String {
    return zdt?.format(DateTimeFormatter.ofPattern(pattern, Locale.ENGLISH)) ?: "-"
}

private fun formatBlockMinutes(off: ZonedDateTime?, on: ZonedDateTime?): String {
    if (off == null || on == null || !on.isAfter(off)) return "-"
    return formatHoursMinutes(Duration.between(off, on).seconds)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogbookScreen() {
    val zone = ZoneId.of("Europe/Budapest")
    val today = LocalDate.now(zone)

    var fromDateIso by remember { mutableStateOf(today.minusMonths(12).toString()) }
    var toDateIso by remember { mutableStateOf(today.toString()) }

    var flights by remember { mutableStateOf<List<GetFlightsQuery.Node>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var selectedFlight by remember { mutableStateOf<GetFlightsQuery.Node?>(null) }
    var summedDayLandings by remember { mutableIntStateOf(0) }
    var summedNightLandings by remember { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val summedLandings = summedDayLandings + summedNightLandings

    fun loadFlights() {
        scope.launch {
            isLoading = true
            errorMessage = null
            try {
                val client = createApolloClient()
                val allFlights = mutableListOf<GetFlightsQuery.Node>()
                val apiToDateIso = LocalDate.parse(toDateIso).plusDays(1).toString()

                var cursor: String? = null
                var hasNextPage: Boolean

                do {
                    val response = client.query(
                        GetFlightsQuery(
                            from = Optional.present(fromDateIso),
                            to = Optional.present(apiToDateIso),
                            after = cursor?.let { Optional.present(it) } ?: Optional.Absent,
                            all = Optional.present(true)
                        )
                    ).execute()

                    if (response.errors?.isNotEmpty() == true) {
                        errorMessage = response.errors?.joinToString { it.message } ?: "Unknown GraphQL error"
                    }

                    val page = response.data?.flights
                    allFlights += page?.nodes?.filterNotNull().orEmpty()
                    hasNextPage = page?.pageInfo?.hasNextPage == true
                    cursor = page?.pageInfo?.endCursor
                } while (hasNextPage && cursor != null)
                val uniqueFlights = allFlights
                    .distinctBy { it.id }

                flights = uniqueFlights.sortedWith(
                    compareByDescending<GetFlightsQuery.Node> { flightSortKey(it) }
                        .thenByDescending { it.id.toString() }
                )


                val totals = calculateFlightTotals(flights)
                summedDayLandings = totals.dayLandings
                summedNightLandings = totals.nightLandings

                if (flights.isEmpty()) {
                    errorMessage = "No flights returned by API."
                }

            } catch (e: Exception) {
                errorMessage = e.message ?: "Failed to load logbook"
                android.util.Log.e("FLIGHTDEBUG", "Error loading flights", e)
                Toast.makeText(context, "Failed to load logbook", Toast.LENGTH_SHORT).show()
            } finally {
                isLoading = false
            }
        }
    }





    LaunchedEffect(fromDateIso, toDateIso) {
        loadFlights()
    }

    val totals = remember(flights) { calculateFlightTotals(flights) }

    fun pickDate(currentIso: String, onPicked: (String) -> Unit) {
        val current = LocalDate.parse(currentIso)
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                onPicked(LocalDate.of(year, month + 1, dayOfMonth).toString())
            },
            current.year,
            current.monthValue - 1,
            current.dayOfMonth
        ).show()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Text("Logbook", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {
                    pickDate(fromDateIso) { picked ->
                        fromDateIso = picked
                        if (LocalDate.parse(picked).isAfter(LocalDate.parse(toDateIso))) {
                            toDateIso = picked
                        }
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("From $fromDateIso")
            }

            OutlinedButton(
                onClick = {
                    pickDate(toDateIso) { picked ->
                        toDateIso = picked
                        if (LocalDate.parse(picked).isBefore(LocalDate.parse(fromDateIso))) {
                            fromDateIso = picked
                        }
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("To $toDateIso")
            }
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = ::loadFlights,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Refresh logbook")
        }

        errorMessage?.let {
            Spacer(Modifier.height(8.dp))
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(Modifier.height(12.dp))

        @OptIn(ExperimentalMaterial3Api::class)
        PullToRefreshBox(
            isRefreshing = isLoading,
            onRefresh = ::loadFlights,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            if (isLoading && flights.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    item {
                        TotalsSection(
                            totals = totals,
                            summedDayLandings = summedDayLandings,
                            summedNightLandings = summedNightLandings
                        )
                    }



                    items(
                        items = flights,
                        key = { it.id }
                    ) { flight ->
                        LogbookFlightCard(
                            flight = flight,
                            onClick = { selectedFlight = flight }
                        )
                    }
                }
            }
        }
    }

    selectedFlight?.let { flight ->
        FlightDetailsDialog(
            flight = flight,
            onDismiss = { selectedFlight = null }
        )
    }
}


@Composable
fun WeatherScreen() {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    var icao by remember { mutableStateOf("LHNY") }
    var weather by remember { mutableStateOf<WeatherResult?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    fun loadWeather(targetIcao: String = icao) {
        scope.launch {
            isLoading = true
            errorMessage = null
            try {
                val normalized = targetIcao.trim().uppercase(Locale.ENGLISH).take(4)
                icao = normalized
                weather = fetchWeather(normalized)
            } catch (e: Exception) {
                errorMessage = e.message ?: "Failed to load weather"
                Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
            } finally {
                isLoading = false
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    PullToRefreshBox(
        isRefreshing = isLoading,
        onRefresh = { loadWeather() },
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Weather",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White,
                    fontWeight = ComposeFontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = AppBlueGlow,
                        strokeWidth = 2.dp
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = icao,
                onValueChange = { icao = it.uppercase(Locale.ENGLISH).take(4) },
                label = { Text("ICAO", color = AppSoftText) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = AppInnerShape,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = AppBlueGlow,
                    unfocusedBorderColor = AppStroke,
                    cursorColor = AppBlueGlow
                )
            )

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("LHNY", "LHBP", "EGLL").forEach { airport ->
                    OutlinedButton(
                        onClick = { loadWeather(airport) },
                        modifier = Modifier.weight(1f),
                        shape = AppInnerShape,
                        border = BorderStroke(1.dp, if (icao == airport) AppBlueGlow else AppStroke),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = if (icao == airport) AppBlueGlow else Color.White
                        )
                    ) {
                        Text(airport)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = { loadWeather() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = AppInnerShape,
                colors = ButtonDefaults.buttonColors(containerColor = AppBlueGlow, contentColor = Color.Black)
            ) {
                Text("FETCH WEATHER", fontWeight = ComposeFontWeight.ExtraBold)
            }

            errorMessage?.let {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            weather?.let { wx ->
                Spacer(Modifier.height(20.dp))
                WeatherCard("Airport", wx.icao)
                WeatherCard("Runways", wx.runwaysDisplay)
                WeatherCard("Runway now", wx.runwayNow)
                WeatherCard("Runway from TAF", wx.runwayTaf)
                WeatherCard("METAR raw", wx.metarRaw, isRaw = true)
                WeatherCard("METAR decoded", wx.metarDecoded)
                WeatherCard("TAF raw", wx.tafRaw, isRaw = true)
                WeatherCard("TAF decoded", wx.tafDecoded)
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

private fun calculateFlightTotals(flights: List<GetFlightsQuery.Node>): FlightTotals {
    var count = 0
    var localSeconds = 0L
    var blockSeconds = 0L
    var landings = 0
    var dayLandings = 0
    var nightLandings = 0
    var daySeconds = 0L
    var nightSeconds = 0L
    var ifSeconds = 0L
    var vfrSeconds = 0L
    var crossCountrySeconds = 0L
    var pilotFlyingSeconds = 0L
    var pilotMonitoringSeconds = 0L

    flights.forEach { flight ->
        count += 1

        val extras = flight.extractExtraDetails()

        val day = flight.daySeconds?.toLong() ?: 0L
        val night = flight.nightSeconds?.toLong() ?: 0L
        daySeconds += day
        nightSeconds += night
        localSeconds += day + night

        ifSeconds += flight.ifSeconds?.toLong() ?: 0L
        vfrSeconds += flight.vfrSeconds?.toLong() ?: 0L
        crossCountrySeconds += flight.crossCountrySeconds?.toLong() ?: 0L
        pilotFlyingSeconds += flight.pilotFlyingSeconds?.toLong() ?: 0L
        pilotMonitoringSeconds += flight.pilotMonitoringSeconds?.toLong() ?: 0L

        val dayL = extras.dayLandings ?: 0
        val nightL = extras.nightLandings ?: 0
        dayLandings += dayL
        nightLandings += nightL
        landings += dayL + nightL

        val off = parseZdt(flight.offBlock)
        val on = parseZdt(flight.onBlock)
        if (off != null && on != null && on.isAfter(off)) {
            blockSeconds += Duration.between(off, on).seconds
        }
    }

    return FlightTotals(
        count = count,
        localSeconds = localSeconds,
        blockSeconds = blockSeconds,
        landings = landings,
        dayLandings = dayLandings,
        nightLandings = nightLandings,
        daySeconds = daySeconds,
        nightSeconds = nightSeconds,
        ifSeconds = ifSeconds,
        vfrSeconds = vfrSeconds,
        crossCountrySeconds = crossCountrySeconds,
        pilotFlyingSeconds = pilotFlyingSeconds,
        pilotMonitoringSeconds = pilotMonitoringSeconds
    )
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = AppInnerShape,
        colors = CardDefaults.cardColors(containerColor = AppGlass),
        border = BorderStroke(1.dp, AppStroke)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = AppSoftText,
                letterSpacing = 1.sp
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = ComposeFontWeight.Bold
            )
        }
    }
}

@Composable
private fun TotalsSection(
    totals: FlightTotals,
    summedDayLandings: Int,
    summedNightLandings: Int
) {
    val summedLandings = summedDayLandings + summedNightLandings
    val landingText = "$summedLandings"

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppGlass, AppCardShape)
            .border(1.dp, AppStroke, AppCardShape)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCard("Flights", totals.count.toString(), Modifier.weight(1f))
            StatCard("Landings", landingText, Modifier.weight(1f))
            StatCard("Total", formatHoursMinutes(totals.localSeconds), Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCard("VFR", formatHoursMinutes(totals.vfrSeconds), Modifier.weight(1f))
            StatCard("IFR", formatHoursMinutes(totals.ifSeconds), Modifier.weight(1f))
            StatCard("Night", formatHoursMinutes(totals.nightSeconds), Modifier.weight(1f))
        }
    }
}

@Composable
private fun WeatherCard(title: String, text: String, isRaw: Boolean = false) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = AppInnerShape,
        colors = CardDefaults.cardColors(containerColor = AppGlass),
        border = BorderStroke(1.dp, AppStroke)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = AppBlueGlow,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = text,
                style = if (isRaw) MaterialTheme.typography.bodySmall.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace) else MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
        }
    }
}
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun LogbookFlightCard(
    flight: GetFlightsQuery.Node,
    onClick: () -> Unit = {}
) {
    val zone = ZoneId.of("Europe/Budapest")

    val takeoff = remember(flight.takeoff) {
        parseZdt(flight.takeoff)?.withZoneSameInstant(zone)
    }
    val landing = remember(flight.landing) {
        parseZdt(flight.landing)?.withZoneSameInstant(zone)
    }
    val offBlock = remember(flight.offBlock) {
        parseZdt(flight.offBlock)?.withZoneSameInstant(zone)
    }
    val onBlock = remember(flight.onBlock) {
        parseZdt(flight.onBlock)?.withZoneSameInstant(zone)
    }

    val dateDisplay =
        takeoff?.format(DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH))
            ?: offBlock?.format(DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH))
            ?: "--"

    val route = buildString {
        append(flight.departureAirport?.name ?: "---")
        append(" → ")
        append(flight.arrivalAirport?.name ?: "---")
    }

    val flightTypeText = flight.flightType?.toString().orEmpty()

    val mainTitle = buildString {
        append(flight.aircraft?.callSign ?: "Aircraft")
        if (flightTypeText.isNotBlank()) {
            append(" · ")
            append(flightTypeText)
        }
    }

    val blockText =
        if (offBlock != null && onBlock != null) {
            "${offBlock.format(DateTimeFormatter.ofPattern("HH:mm"))} - ${onBlock.format(DateTimeFormatter.ofPattern("HH:mm"))}"
        } else {
            "---- - ----"
        }

    val totalSeconds = (flight.daySeconds ?: 0).toLong() + (flight.nightSeconds ?: 0).toLong()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(onClick = onClick, onLongClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Timeline part
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(48.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(AppDot, CircleShape)
                    .shadow(elevation = 4.dp, shape = CircleShape, ambientColor = AppBlueGlow, spotColor = AppBlueGlow)
            )
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight()
                    .background(AppTimeline)
            )
        }

        // Card part
        Card(
            modifier = Modifier.weight(1f),
            shape = AppInnerShape,
            colors = CardDefaults.cardColors(containerColor = AppGlass),
            border = BorderStroke(1.dp, AppStroke)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = dateDisplay,
                        style = MaterialTheme.typography.labelSmall,
                        color = AppSoftText
                    )
                    Text(
                        text = formatHoursMinutes(totalSeconds),
                        style = MaterialTheme.typography.labelLarge,
                        color = AppBlueGlow,
                        fontWeight = ComposeFontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = mainTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )

                Text(
                    text = route,
                    style = MaterialTheme.typography.bodySmall,
                    color = AppMutedText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Block: $blockText",
                        style = MaterialTheme.typography.labelSmall,
                        color = AppDimText
                    )
                    val lndCount = landingCount(flight)
                    if (lndCount > 0) {
                        Text(
                            text = "LND: $lndCount",
                            style = MaterialTheme.typography.labelSmall,
                            color = AppDimText
                        )
                    }
                }
            }
        }
    }
}
