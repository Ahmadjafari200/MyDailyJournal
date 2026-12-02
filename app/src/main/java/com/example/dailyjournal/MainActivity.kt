/*
 * =========================================================
 * Project       : MyDailyJournal
 * Developer     : Ahmad Jafari
 * Copyright     : © 2026 Ahmad Jafari
 *
 * Designed & Developed by Ahmad Jafari
 *
 * A Persian-English Personal Daily Journal Application
 * =========================================================
 */
package com.example.dailyjournal

import android.Manifest
import android.app.AlarmManager
import android.app.DatePickerDialog
import android.app.KeyguardManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.hardware.biometrics.BiometricManager
import android.hardware.biometrics.BiometricPrompt
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.CancellationSignal
import android.provider.OpenableColumns
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.webkit.MimeTypeMap
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

val VazirmatnFontFamily = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

private val defaultTypography = Typography()
val AppTypography = Typography(
    displayLarge = defaultTypography.displayLarge.copy(fontFamily = VazirmatnFontFamily),
    displayMedium = defaultTypography.displayMedium.copy(fontFamily = VazirmatnFontFamily),
    displaySmall = defaultTypography.displaySmall.copy(fontFamily = VazirmatnFontFamily),
    headlineLarge = defaultTypography.headlineLarge.copy(fontFamily = VazirmatnFontFamily),
    headlineMedium = defaultTypography.headlineMedium.copy(fontFamily = VazirmatnFontFamily),
    headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = VazirmatnFontFamily),
    titleLarge = defaultTypography.titleLarge.copy(fontFamily = VazirmatnFontFamily),
    titleMedium = defaultTypography.titleMedium.copy(fontFamily = VazirmatnFontFamily),
    titleSmall = defaultTypography.titleSmall.copy(fontFamily = VazirmatnFontFamily),
    bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = VazirmatnFontFamily),
    bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = VazirmatnFontFamily),
    bodySmall = defaultTypography.bodySmall.copy(fontFamily = VazirmatnFontFamily),
    labelLarge = defaultTypography.labelLarge.copy(fontFamily = VazirmatnFontFamily),
    labelMedium = defaultTypography.labelMedium.copy(fontFamily = VazirmatnFontFamily),
    labelSmall = defaultTypography.labelSmall.copy(fontFamily = VazirmatnFontFamily)
)

fun getAppColorScheme(themeIndex: Int, isDarkMode: Boolean): ColorScheme {
    if (isDarkMode) {
        val primaryDark = when (themeIndex) {
            1 -> Color(0xFFF59E0B)
            2 -> Color(0xFF34D399)
            3 -> Color(0xFFC084FC)
            else -> Color(0xFF60A5FA)
        }
        return darkColorScheme(
            primary = primaryDark,
            onPrimary = Color(0xFF0F172A),
            primaryContainer = Color(0xFF1E293B),
            onPrimaryContainer = primaryDark,
            secondaryContainer = Color(0xFF451A03),
            onSecondaryContainer = Color(0xFFFDE68A),
            background = Color(0xFF0F172A),
            surface = Color(0xFF1E293B),
            surfaceVariant = Color(0xFF334155),
            onBackground = Color(0xFFF8FAFC),
            onSurface = Color(0xFFF8FAFC)
        )
    }

    return when (themeIndex) {
        1 -> lightColorScheme(
            primary = Color(0xFF9A3412),
            onPrimary = Color.White,
            primaryContainer = Color(0xFFFED7AA),
            onPrimaryContainer = Color(0xFF7C2D12),
            secondaryContainer = Color(0xFFFEF3C7),
            onSecondaryContainer = Color(0xFF78350F),
            background = Color(0xFFFAF6EE),
            surface = Color(0xFFFFFDF8),
            surfaceVariant = Color(0xFFF3ECE0),
            onBackground = Color(0xFF292524),
            onSurface = Color(0xFF292524)
        )
        2 -> lightColorScheme(
            primary = Color(0xFF059669),
            onPrimary = Color.White,
            primaryContainer = Color(0xFFD1FAE5),
            onPrimaryContainer = Color(0xFF065F46),
            secondaryContainer = Color(0xFFFEF3C7),
            onSecondaryContainer = Color(0xFF78350F),
            background = Color(0xFFF0FDF4),
            surface = Color(0xFFFFFFFF),
            surfaceVariant = Color(0xFFDCFCE7),
            onBackground = Color(0xFF0F172A),
            onSurface = Color(0xFF0F172A)
        )
        3 -> lightColorScheme(
            primary = Color(0xFF7C3AED),
            onPrimary = Color.White,
            primaryContainer = Color(0xFFEDE9FE),
            onPrimaryContainer = Color(0xFF4C1D95),
            secondaryContainer = Color(0xFFFEF3C7),
            onSecondaryContainer = Color(0xFF78350F),
            background = Color(0xFFFAF5FF),
            surface = Color(0xFFFFFFFF),
            surfaceVariant = Color(0xFFF3E8FF),
            onBackground = Color(0xFF0F172A),
            onSurface = Color(0xFF0F172A)
        )
        else -> lightColorScheme(
            primary = Color(0xFF2563EB),
            onPrimary = Color.White,
            primaryContainer = Color(0xFFDBEAFE),
            onPrimaryContainer = Color(0xFF1E3A8A),
            secondaryContainer = Color(0xFFFEF3C7),
            onSecondaryContainer = Color(0xFF78350F),
            background = Color(0xFFF8FAFC),
            surface = Color(0xFFFFFFFF),
            surfaceVariant = Color(0xFFF1F5F9),
            onBackground = Color(0xFF0F172A),
            onSurface = Color(0xFF0F172A)
        )
    }
}

fun getBackgroundGradient(themeIndex: Int, isDarkMode: Boolean): Brush {
    if (isDarkMode) {
        val colors = when (themeIndex) {
            1 -> listOf(Color(0xFF1C1917), Color(0xFF292524), Color(0xFF1F1612))
            2 -> listOf(Color(0xFF061B15), Color(0xFF0F2922), Color(0xFF0A1916))
            3 -> listOf(Color(0xFF170E28), Color(0xFF22143B), Color(0xFF120C21))
            else -> listOf(Color(0xFF0B132B), Color(0xFF1C2541), Color(0xFF0F172A))
        }
        return Brush.verticalGradient(colors)
    }

    val colors = when (themeIndex) {
        1 -> listOf(Color(0xFFFFF7ED), Color(0xFFFAF2E4), Color(0xFFF5E6D3))
        2 -> listOf(Color(0xFFECFDF5), Color(0xFFD1FAE5), Color(0xFFF0FDF4))
        3 -> listOf(Color(0xFFF5F3FF), Color(0xFFEDE9FE), Color(0xFFFCE7F3))
        else -> listOf(Color(0xFFEFF6FF), Color(0xFFDBEAFE), Color(0xFFF0F9FF))
    }
    return Brush.verticalGradient(colors)
}

fun getSmartGreeting(isEnglish: Boolean): Pair<String, String> {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return if (isEnglish) {
        when (hour) {
            in 5..11 -> "Good Morning ☀️" to "A fresh page awaits your story today."
            in 12..16 -> "Good Afternoon 🌤️" to "Take a moment to capture today's highlights."
            in 17..20 -> "Good Evening 🌇" to "How has your day been unfolding?"
            else -> "Good Night 🌙" to "Unwind and write down your thoughts before sleep."
        }
    } else {
        when (hour) {
            in 5..11 -> "صبح بخیر ☀️" to "یک صفحه تازه منتظر ثبت خاطرات امروزت است."
            in 12..16 -> "ظهر بخیر 🌤️" to "لحظه‌ای مکث کن و اتفاقات خوب امروز را بنویس."
            in 17..20 -> "عصر بخیر 🌇" to "امروزت تا این لحظه چطور گذشته؟"
            else -> "شب بخیر 🌙" to "قبل از خواب، خیال و خاطرات امروز را روی کاغذ بیاور."
        }
    }
}

data class AppStrings(
    val appTitle: String,
    val searchTitle: String,
    val today: String,
    val prevDay: String,
    val nextDay: String,
    val pastMemoriesTitle: String,
    val moodLabel: String,
    val notePlaceholder: String,
    val attachFile: String,
    val recordVoice: String,
    val stopRecording: String,
    val voiceSaved: String,
    val micPermissionDenied: String,
    val recordError: String,
    val saving: String,
    val autoSaved: String,
    val words: String,
    val chars: String,
    val photosHeader: String,
    val filesHeader: String,
    val tapToOpen: String,
    val playAudio: String,
    val pauseAudio: String,
    val audioPlaying: String,
    val audioPaused: String,
    val audioPlayError: String,
    val delete: String,
    val fileAttached: String,
    val fileDeleted: String,
    val fileNotFound: String,
    val noAppToOpen: String,
    val openWith: String,
    val backupTitle: String,
    val backupDesc: String,
    val createBackup: String,
    val restoreBackup: String,
    val exportPdf: String,
    val pdfSuccess: String,
    val pdfError: String,
    val pdfEmpty: String,
    val backupSuccess: String,
    val backupError: String,
    val restoreSuccess: String,
    val restoreError: String,
    val settingsTitle: String,
    val languageLabel: String,
    val themeLabel: String,
    val themeNames: List<String>,
    val darkModeLabel: String,
    val fontSizeLabel: String,
    val biometricLockLabel: String,
    val biometricLockDesc: String,
    val noDeviceLockError: String,
    val lockEnabledMsg: String,
    val lockDisabledMsg: String,
    val reminderLabel: String,
    val reminderTimeBtn: String,
    val reminderEnabledMsg: String,
    val reminderDisabledMsg: String,
    val permissionDeniedMsg: String,
    val close: String,
    val searchPlaceholder: String,
    val allTags: String,
    val noEntriesFound: String,
    val filesCount: String,
    val lockScreenTitle: String,
    val lockScreenDesc: String,
    val unlockButton: String,
    val biometricPromptTitle: String,
    val biometricPromptSubtitle: String,
    val statsTitle: String,
    val totalEntriesLabel: String,
    val streakLabel: String,
    val totalFilesLabel: String,
    val moodStatsLabel: String,
    val daysUnit: String,
    val aboutTitle: String,
    val aboutVersionLabel: String,
    val aboutDeveloperLabel: String,
    val aboutCopyrightLabel: String,
    val aboutDesc: String,
    val moods: List<String>,
    val tags: List<String>
)

private val PersianStrings = AppStrings(
    appTitle = "دفترچه خاطرات",
    searchTitle = "فهرست و جستجو",
    today = "امروز",
    prevDay = "❮ قبل",
    nextDay = "بعد ❯",
    pastMemoriesTitle = "در چنین روزی در سال‌های گذشته:",
    moodLabel = "حال‌وهوای امروز:",
    notePlaceholder = "امروز چه گذشت؟ خاطره خود را اینجا بنویسید...",
    attachFile = "فایل",
    recordVoice = "🎙️ ویس",
    stopRecording = "⏹️ %02d:%02d",
    voiceSaved = "خاطره صوتی ذخیره و ضمیمه شد",
    micPermissionDenied = "مجوز دسترسی به میکروفون داده نشد",
    recordError = "خطا در ضبط صدا",
    saving = "در حال ذخیره...",
    autoSaved = "ذخیره خودکار ✓",
    words = "کلمه",
    chars = "کاراکتر",
    photosHeader = "گالری تصاویر امروز (%d):",
    filesHeader = "فایل‌ها و صداهای ضمیمه (%d):",
    tapToOpen = "برای مشاهده لمس کنید",
    playAudio = "پخش",
    pauseAudio = "مکث",
    audioPlaying = "در حال پخش...",
    audioPaused = "متوقف‌شده (مکث)",
    audioPlayError = "خطا در پخش فایل صوتی",
    delete = "حذف",
    fileAttached = "فایل «%s» ضمیمه شد",
    fileDeleted = "فایل حذف شد",
    fileNotFound = "فایل در حافظه پیدا نشد",
    noAppToOpen = "برنامه‌ای برای باز کردن این فایل روی گوشی پیدا نشد",
    openWith = "باز کردن فایل با...",
    backupTitle = "پشتیبان‌گیری و خروجی PDF",
    backupDesc = "می‌توانید از تمام خاطرات فایل PDF بگیرید، بکاپ کامل ZIP تهیه کنید یا بکاپ قبلی را بازیابی نمایید.",
    createBackup = "بکاپ ZIP",
    restoreBackup = "بازیابی ZIP",
    exportPdf = "📄 خروجی PDF تمام خاطرات",
    pdfSuccess = "فایل PDF با موفقیت ذخیره شد",
    pdfError = "خطا در ساخت فایل PDF",
    pdfEmpty = "هنوز خاطره‌ای برای خروجی PDF ثبت نشده است",
    backupSuccess = "بکاپ با موفقیت ذخیره شد",
    backupError = "خطا در تهیه بکاپ",
    restoreSuccess = "اطلاعات با موفقیت بازیابی شد",
    restoreError = "خطا در بازیابی بکاپ",
    settingsTitle = "تنظیمات برنامه",
    languageLabel = "زبان برنامه (Language)",
    themeLabel = "تم رنگی دفترچه",
    themeNames = listOf("آبی", "کاغذی", "زمردی", "بنفش"),
    darkModeLabel = "حالت شب (تیره)",
    fontSizeLabel = "اندازه متن نوشتن: %d",
    biometricLockLabel = "قفل با اثر انگشت / رمز گوشی",
    biometricLockDesc = "ورود به برنامه با سیستم امنیتی گوشی",
    noDeviceLockError = "ابتدا قفل صفحه گوشی را در تنظیمات اندروید فعال کنید",
    lockEnabledMsg = "قفل بیومتریک فعال شد",
    lockDisabledMsg = "قفل برنامه غیرفعال شد",
    reminderLabel = "یادآور روزانه",
    reminderTimeBtn = "ساعت یادآور: %02d:%02d (تغییر)",
    reminderEnabledMsg = "یادآور روزانه برای ساعت %02d:%02d فعال شد",
    reminderDisabledMsg = "یادآور غیرفعال شد",
    permissionDeniedMsg = "مجوز نمایش نوتیفیکیشن داده نشد",
    close = "بستن",
    searchPlaceholder = "جستجو در متن، تاریخ یا حال‌وهوا...",
    allTags = "همه",
    noEntriesFound = "خاطره‌ای پیدا نشد",
    filesCount = "%d فایل",
    lockScreenTitle = "دفترچه خاطرات قفل است",
    lockScreenDesc = "برای ورود، اثر انگشت یا رمز گوشی خود را تأیید کنید",
    unlockButton = "باز کردن قفل",
    biometricPromptTitle = "ورود به دفترچه خاطرات",
    biometricPromptSubtitle = "هویت خود را با اثر انگشت یا رمز گوشی تأیید کنید",
    statsTitle = "آمار و حال‌وهوا",
    totalEntriesLabel = "کل خاطرات ثبت‌شده",
    streakLabel = "روزهای متوالی نوشتن",
    totalFilesLabel = "کل فایل‌های ضمیمه",
    moodStatsLabel = "خلاصه حال‌وهوای شما:",
    daysUnit = "روز",
    aboutTitle = "درباره برنامه",
    aboutVersionLabel = "نسخه %1\$s (کد ساخت %2\$d)",
    aboutDeveloperLabel = "طراحی و توسعه: Ahmad Jafari",
    aboutCopyrightLabel = "© 2026 Ahmad Jafari",
    aboutDesc = "اپلیکیشن شخصی دفترچه خاطرات دوزبانه (فارسی / انگلیسی) با ذخیره خودکار، یادآور روزانه، ضبط صدا، خروجی PDF و بکاپ ZIP.",
    moods = listOf("😊 عالی", "💪 پرانرژی", "😐 معمولی", "😴 خسته", "😔 ناراحت"),
    tags = listOf("شخصی", "کار", "خانواده", "ورزش", "سفر", "ایده", "مهم")
)

private val EnglishStrings = AppStrings(
    appTitle = "Daily Journal",
    searchTitle = "Timeline & Search",
    today = "Today",
    prevDay = "❮ Prev",
    nextDay = "Next ❯",
    pastMemoriesTitle = "On This Day in Past Years:",
    moodLabel = "Today's Mood:",
    notePlaceholder = "What happened today? Write your thoughts here...",
    attachFile = "File",
    recordVoice = "🎙️ Voice",
    stopRecording = "⏹️ %02d:%02d",
    voiceSaved = "Voice note recorded & attached",
    micPermissionDenied = "Microphone permission denied",
    recordError = "Failed to record audio",
    saving = "Saving...",
    autoSaved = "Auto-saved ✓",
    words = "words",
    chars = "chars",
    photosHeader = "Today's Photos (%d):",
    filesHeader = "Files & Voice Notes (%d):",
    tapToOpen = "Tap to view",
    playAudio = "Play",
    pauseAudio = "Pause",
    audioPlaying = "Playing...",
    audioPaused = "Paused",
    audioPlayError = "Failed to play audio file",
    delete = "Delete",
    fileAttached = "Attached \"%s\"",
    fileDeleted = "File removed",
    fileNotFound = "File not found in storage",
    noAppToOpen = "No app found on device to open this file",
    openWith = "Open file with...",
    backupTitle = "Backup & PDF Export",
    backupDesc = "Export all your entries to a clean PDF, create a full ZIP backup, or restore a previous backup.",
    createBackup = "ZIP Backup",
    restoreBackup = "Restore ZIP",
    exportPdf = "📄 Export All to PDF",
    pdfSuccess = "PDF exported successfully",
    pdfError = "Failed to export PDF",
    pdfEmpty = "No journal entries available to export",
    backupSuccess = "Backup saved successfully",
    backupError = "Failed to create backup",
    restoreSuccess = "Data restored successfully",
    restoreError = "Failed to restore backup",
    settingsTitle = "Settings",
    languageLabel = "Language / زبان",
    themeLabel = "Color Theme",
    themeNames = listOf("Blue", "Paper", "Emerald", "Purple"),
    darkModeLabel = "Dark Mode",
    fontSizeLabel = "Editor Font Size: %d",
    biometricLockLabel = "Fingerprint / Device Lock",
    biometricLockDesc = "Unlock app using your phone's security",
    noDeviceLockError = "Please set up a screen lock in Android Settings first",
    lockEnabledMsg = "Device lock enabled",
    lockDisabledMsg = "Device lock disabled",
    reminderLabel = "Daily Reminder",
    reminderTimeBtn = "Reminder Time: %02d:%02d (Change)",
    reminderEnabledMsg = "Daily reminder set for %02d:%02d",
    reminderDisabledMsg = "Daily reminder disabled",
    permissionDeniedMsg = "Notification permission denied",
    close = "Close",
    searchPlaceholder = "Search notes, dates, or moods...",
    allTags = "All",
    noEntriesFound = "No entries found",
    filesCount = "%d files",
    lockScreenTitle = "Daily Journal is Locked",
    lockScreenDesc = "Authenticate using your fingerprint or device PIN to continue",
    unlockButton = "Unlock",
    biometricPromptTitle = "Unlock Daily Journal",
    biometricPromptSubtitle = "Confirm your fingerprint or device screen lock",
    statsTitle = "Stats & Moods",
    totalEntriesLabel = "Total Entries",
    streakLabel = "Current Streak",
    totalFilesLabel = "Total Attachments",
    moodStatsLabel = "Your Mood Summary:",
    daysUnit = "days",
    aboutTitle = "About the App",
    aboutVersionLabel = "Version %1\$s (Build %2\$d)",
    aboutDeveloperLabel = "Designed & Developed by Ahmad Jafari",
    aboutCopyrightLabel = "© 2026 Ahmad Jafari",
    aboutDesc = "A bilingual (Persian / English) personal daily journal app with auto-save, daily reminders, voice recording, PDF export, and ZIP backup.",
    moods = listOf("😊 Great", "💪 Energetic", "😐 Okay", "😴 Tired", "😔 Down"),
    tags = listOf("Personal", "Work", "Family", "Fitness", "Travel", "Idea", "Important")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val prefs = remember { getSharedPreferences("journal_prefs", Context.MODE_PRIVATE) }
            var isDarkMode by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
            var themeIndex by remember { mutableIntStateOf(prefs.getInt("theme_index", 1)) }
            var fontSize by remember { mutableFloatStateOf(prefs.getFloat("font_size", 16f)) }
            var isEnglish by remember { mutableStateOf(prefs.getBoolean("is_english", false)) }
            var isLockEnabled by remember { mutableStateOf(prefs.getBoolean("biometric_lock", false)) }
            var isUnlocked by remember { mutableStateOf(!isLockEnabled) }

            val strings = if (isEnglish) EnglishStrings else PersianStrings
            val layoutDirection = if (isEnglish) LayoutDirection.Ltr else LayoutDirection.Rtl

            MaterialTheme(
                colorScheme = getAppColorScheme(themeIndex, isDarkMode),
                typography = AppTypography
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    if (!isUnlocked && isLockEnabled) {
                        BiometricLockScreen(
                            strings = strings,
                            themeIndex = themeIndex,
                            isDarkMode = isDarkMode,
                            onUnlock = { isUnlocked = true }
                        )
                    } else {
                        JournalScreen(
                            strings = strings,
                            isEnglish = isEnglish,
                            onToggleLanguage = { english ->
                                isEnglish = english
                                prefs.edit().putBoolean("is_english", english).apply()
                            },
                            isDarkMode = isDarkMode,
                            onToggleDarkMode = { dark ->
                                isDarkMode = dark
                                prefs.edit().putBoolean("dark_mode", dark).apply()
                            },
                            themeIndex = themeIndex,
                            onThemeChange = { idx ->
                                themeIndex = idx
                                prefs.edit().putInt("theme_index", idx).apply()
                            },
                            fontSize = fontSize,
                            onFontSizeChange = { size ->
                                fontSize = size
                                prefs.edit().putFloat("font_size", size).apply()
                            },
                            isLockEnabled = isLockEnabled,
                            onToggleLock = { enabled ->
                                isLockEnabled = enabled
                                prefs.edit().putBoolean("biometric_lock", enabled).apply()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BiometricLockScreen(
    strings: AppStrings,
    themeIndex: Int,
    isDarkMode: Boolean,
    onUnlock: () -> Unit
) {
    val context = LocalContext.current
    var errorText by remember { mutableStateOf("") }

    fun triggerAuth() {
        errorText = ""
        authenticateWithDevice(
            context = context,
            title = strings.biometricPromptTitle,
            subtitle = strings.biometricPromptSubtitle,
            onSuccess = onUnlock,
            onError = { err -> errorText = err }
        )
    }

    LaunchedEffect(Unit) {
        delay(200)
        triggerAuth()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(getBackgroundGradient(themeIndex, isDarkMode))
            .imePadding(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = if (isDarkMode) 0.78f else 0.85f)
            ),
            border = BorderStroke(1.dp, Color.White.copy(alpha = if (isDarkMode) 0.12f else 0.7f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    modifier = Modifier.size(80.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(38.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
                Text(text = strings.lockScreenTitle, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = strings.lockScreenDesc,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = { triggerAuth() },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(strings.unlockButton, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                if (errorText.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = errorText, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
                }
            }
        }
    }
}

fun isDeviceSecure(context: Context): Boolean {
    val km = context.getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager
    return km.isDeviceSecure
}

fun authenticateWithDevice(
    context: Context,
    title: String,
    subtitle: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    if (!isDeviceSecure(context)) {
        onSuccess()
        return
    }
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        try {
            val builder = BiometricPrompt.Builder(context)
                .setTitle(title)
                .setSubtitle(subtitle)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                builder.setAllowedAuthenticators(
                    BiometricManager.Authenticators.BIOMETRIC_WEAK or
                            BiometricManager.Authenticators.DEVICE_CREDENTIAL
                )
            } else {
                @Suppress("DEPRECATION")
                builder.setDeviceCredentialAllowed(true)
            }

            val prompt = builder.build()
            prompt.authenticate(
                CancellationSignal(),
                context.mainExecutor,
                object : BiometricPrompt.AuthenticationCallback() {
                    override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult?) {
                        onSuccess()
                    }

                    override fun onAuthenticationError(errorCode: Int, errString: CharSequence?) {
                        onError(errString?.toString() ?: "")
                    }
                }
            )
        } catch (e: Exception) {
            onError(e.localizedMessage ?: "Error")
        }
    } else {
        onSuccess()
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun JournalScreen(
    strings: AppStrings,
    isEnglish: Boolean,
    onToggleLanguage: (Boolean) -> Unit,
    isDarkMode: Boolean,
    onToggleDarkMode: (Boolean) -> Unit,
    themeIndex: Int,
    onThemeChange: (Int) -> Unit,
    fontSize: Float,
    onFontSizeChange: (Float) -> Unit,
    isLockEnabled: Boolean,
    onToggleLock: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("journal_prefs", Context.MODE_PRIVATE) }
    val dbHelper = remember { JournalDbHelper(context) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()
    val editorBringIntoView = remember { BringIntoViewRequester() }

    val dateFormat = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US) }
    val englishDisplayFormat = remember { SimpleDateFormat("EEE, MMM dd, yyyy", Locale.US) }
    val todayString = remember { dateFormat.format(Calendar.getInstance().time) }

    var calendar by remember { mutableStateOf(Calendar.getInstance()) }
    val currentDate = dateFormat.format(calendar.time)
    val primaryDateText = remember(currentDate, isEnglish) {
        if (isEnglish) englishDisplayFormat.format(calendar.time) else formatJalaliDate(currentDate)
    }
    val isToday = currentDate == todayString
    val (greetingTitle, greetingSubtitle) = remember(isEnglish) { getSmartGreeting(isEnglish) }

    var noteText by remember { mutableStateOf("") }
    var attachments by remember { mutableStateOf<List<String>>(emptyList()) }
    var selectedMood by remember { mutableStateOf("") }
    var selectedTags by remember { mutableStateOf<List<String>>(emptyList()) }
    var pastMemories by remember { mutableStateOf<List<JournalEntry>>(emptyList()) }

    var isLoaded by remember { mutableStateOf(false) }
    var saveStatus by remember { mutableStateOf("") }
    var reloadTrigger by remember { mutableIntStateOf(0) }
    var showBackupDialog by remember { mutableStateOf(false) }
    var showSettingsDialog by remember { mutableStateOf(false) }
    var showStatsDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var isTimelineMode by remember { mutableStateOf(false) }

    var isRecording by remember { mutableStateOf(false) }
    var recordingSeconds by remember { mutableIntStateOf(0) }
    var mediaRecorder by remember { mutableStateOf<MediaRecorder?>(null) }
    var currentAudioFileName by remember { mutableStateOf<String?>(null) }

    var playingFileName by remember { mutableStateOf<String?>(null) }
    var isPlaying by remember { mutableStateOf(false) }
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    var reminderEnabled by remember { mutableStateOf(prefs.getBoolean("reminder_enabled", false)) }
    var reminderHour by remember { mutableIntStateOf(prefs.getInt("reminder_hour", 22)) }
    var reminderMinute by remember { mutableIntStateOf(prefs.getInt("reminder_minute", 0)) }

    val glassCardColor = MaterialTheme.colorScheme.surface.copy(alpha = if (isDarkMode) 0.72f else 0.80f)
    val glassBorder = BorderStroke(1.dp, Color.White.copy(alpha = if (isDarkMode) 0.10f else 0.65f))
    val lineColor = MaterialTheme.colorScheme.onSurface.copy(alpha = if (isDarkMode) 0.12f else 0.10f)

    fun showMessage(msg: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg, duration = SnackbarDuration.Short)
        }
    }

    fun releasePlayer() {
        try {
            mediaPlayer?.stop()
        } catch (_: Exception) { }
        try {
            mediaPlayer?.release()
        } catch (_: Exception) { }
        mediaPlayer = null
        playingFileName = null
        isPlaying = false
    }

    fun toggleAudioPlayback(fileName: String) {
        val file = File(context.filesDir, fileName)
        if (!file.exists()) {
            showMessage(strings.fileNotFound)
            return
        }
        if (playingFileName == fileName) {
            val activePlayer = mediaPlayer
            if (activePlayer != null && isPlaying) {
                try {
                    activePlayer.pause()
                    isPlaying = false
                } catch (_: Exception) {
                    releasePlayer()
                    showMessage(strings.audioPlayError)
                }
            } else if (activePlayer != null) {
                try {
                    activePlayer.start()
                    isPlaying = true
                } catch (_: Exception) {
                    releasePlayer()
                    showMessage(strings.audioPlayError)
                }
            }
            return
        }

        releasePlayer()
        try {
            val player = MediaPlayer().apply {
                setDataSource(file.absolutePath)
                setOnCompletionListener {
                    releasePlayer()
                }
                prepare()
                start()
            }
            mediaPlayer = player
            playingFileName = fileName
            isPlaying = true
        } catch (e: Exception) {
            e.printStackTrace()
            releasePlayer()
            showMessage(strings.audioPlayError)
        }
    }

    LaunchedEffect(isRecording) {
        if (isRecording) {
            recordingSeconds = 0
            while (isRecording) {
                delay(1000)
                recordingSeconds++
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            try {
                mediaRecorder?.stop()
                mediaRecorder?.release()
            } catch (_: Exception) { }
            releasePlayer()
        }
    }

    fun startVoiceRecording() {
        try {
            val timeStamp = SimpleDateFormat("HHmmss", Locale.US).format(Calendar.getInstance().time)
            val fileName = "Voice_${currentDate}_$timeStamp.m4a"
            val outputFile = File(context.filesDir, fileName)
            val recorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }
            recorder.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioEncodingBitRate(128000)
                setAudioSamplingRate(44100)
                setOutputFile(outputFile.absolutePath)
                prepare()
                start()
            }
            mediaRecorder = recorder
            currentAudioFileName = fileName
            isRecording = true
        } catch (e: Exception) {
            e.printStackTrace()
            showMessage(strings.recordError)
        }
    }

    fun stopVoiceRecording() {
        try {
            mediaRecorder?.stop()
            mediaRecorder?.release()
        } catch (_: Exception) { }
        mediaRecorder = null
        isRecording = false
        currentAudioFileName?.let { fileName ->
            val file = File(context.filesDir, fileName)
            if (file.exists() && file.length() > 0) {
                attachments = attachments + fileName
                dbHelper.saveEntry(currentDate, noteText, attachments, selectedMood, selectedTags)
                showMessage(strings.voiceSaved)
            }
        }
        currentAudioFileName = null
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startVoiceRecording()
        } else {
            showMessage(strings.micPermissionDenied)
        }
    }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            scheduleDailyReminder(context, reminderHour, reminderMinute)
            reminderEnabled = true
            prefs.edit().putBoolean("reminder_enabled", true).apply()
            showMessage(strings.reminderEnabledMsg.format(reminderHour, reminderMinute))
        } else {
            showMessage(strings.permissionDeniedMsg)
        }
    }

    LaunchedEffect(currentDate, reloadTrigger) {
        releasePlayer()
        isLoaded = false
        val entry = dbHelper.getEntryByDate(currentDate)
        noteText = entry?.content ?: ""
        attachments = entry?.attachments ?: emptyList()
        selectedMood = entry?.mood ?: ""
        selectedTags = entry?.tags ?: emptyList()
        pastMemories = dbHelper.getPastYearsMemories(currentDate)
        saveStatus = ""
        isLoaded = true
    }

    LaunchedEffect(noteText, selectedMood, selectedTags, attachments, isLoaded) {
        if (!isLoaded) return@LaunchedEffect
        if (noteText.isBlank() && attachments.isEmpty() && selectedMood.isBlank() && selectedTags.isEmpty()) {
            return@LaunchedEffect
        }
        saveStatus = strings.saving
        delay(900)
        dbHelper.saveEntry(currentDate, noteText, attachments, selectedMood, selectedTags)
        saveStatus = strings.autoSaved
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            val savedFileName = copyFileToInternalStorage(context, it)
            if (savedFileName != null) {
                attachments = attachments + savedFileName
                dbHelper.saveEntry(currentDate, noteText, attachments, selectedMood, selectedTags)
                showMessage(strings.fileAttached.format(savedFileName))
            }
        }
    }

    val backupLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/zip")
    ) { uri: Uri? ->
        uri?.let {
            dbHelper.close()
            val success = createBackupZip(context, it)
            showMessage(if (success) strings.backupSuccess else strings.backupError)
        }
    }

    val restoreLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            dbHelper.close()
            val success = restoreBackupZip(context, it)
            if (success) {
                reloadTrigger++
                showMessage(strings.restoreSuccess)
            } else {
                showMessage(strings.restoreError)
            }
        }
    }

    val pdfExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri: Uri? ->
        uri?.let { destUri ->
            scope.launch {
                val entries = withContext(Dispatchers.IO) { dbHelper.getAllEntries() }
                if (entries.isEmpty()) {
                    showMessage(strings.pdfEmpty)
                } else {
                    val success = withContext(Dispatchers.IO) {
                        exportJournalToPdf(context, destUri, entries, isEnglish)
                    }
                    showMessage(if (success) strings.pdfSuccess else strings.pdfError)
                }
            }
        }
    }

    fun openDatePicker() {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                val newCal = Calendar.getInstance()
                newCal.set(year, month, dayOfMonth)
                calendar = newCal
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    val imageAttachments = remember(attachments) { attachments.filter { isImageFile(it) } }
    val otherAttachments = remember(attachments) { attachments.filter { !isImageFile(it) } }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(getBackgroundGradient(themeIndex, isDarkMode))
            .imePadding()
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = if (isTimelineMode) strings.searchTitle else strings.appTitle,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = MaterialTheme.colorScheme.onBackground
                    ),
                    actions = {
                        if (!isTimelineMode && !isToday) {
                            TextButton(onClick = { calendar = Calendar.getInstance() }) {
                                Text(strings.today, fontWeight = FontWeight.Bold)
                            }
                        }
                        IconButton(onClick = { isTimelineMode = !isTimelineMode }) {
                            Icon(
                                imageVector = if (isTimelineMode) Icons.Default.Edit else Icons.Default.Search,
                                contentDescription = strings.searchTitle
                            )
                        }
                        IconButton(onClick = { showStatsDialog = true }) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = strings.statsTitle
                            )
                        }
                        IconButton(onClick = { showBackupDialog = true }) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = strings.backupTitle
                            )
                        }
                        IconButton(onClick = { showSettingsDialog = true }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = strings.settingsTitle
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            if (isTimelineMode) {
                TimelineSearchView(
                    modifier = Modifier.padding(innerPadding),
                    strings = strings,
                    isEnglish = isEnglish,
                    glassCardColor = glassCardColor,
                    glassBorder = glassBorder,
                    dbHelper = dbHelper,
                    onSelectDate = { dateStr ->
                        try {
                            val parsed = dateFormat.parse(dateStr)
                            if (parsed != null) {
                                val newCal = Calendar.getInstance()
                                newCal.time = parsed
                                calendar = newCal
                            }
                        } catch (_: Exception) { }
                        isTimelineMode = false
                    }
                )
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .verticalScroll(scrollState),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 4.dp)) {
                        Text(
                            text = greetingTitle,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = greetingSubtitle,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                        )
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = glassCardColor),
                        border = glassBorder
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(onClick = {
                                val newCal = calendar.clone() as Calendar
                                newCal.add(Calendar.DAY_OF_YEAR, -1)
                                calendar = newCal
                            }) {
                                Text(strings.prevDay, fontWeight = FontWeight.Bold)
                            }

                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
                                modifier = Modifier.clickable { openDatePicker() }
                            ) {
                                AnimatedContent(
                                    targetState = primaryDateText,
                                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                                    label = "date_anim"
                                ) { targetDate ->
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.DateRange,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = targetDate,
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                            if (!isEnglish) {
                                                Text(
                                                    text = currentDate,
                                                    fontSize = 11.sp,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            TextButton(onClick = {
                                val newCal = calendar.clone() as Calendar
                                newCal.add(Calendar.DAY_OF_YEAR, 1)
                                calendar = newCal
                            }) {
                                Text(strings.nextDay, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    AnimatedVisibility(visible = pastMemories.isNotEmpty()) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                            ),
                            border = glassBorder
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = strings.pastMemoriesTitle,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                pastMemories.forEach { memory ->
                                    val memDate = if (isEnglish) memory.date else "${formatJalaliDate(memory.date)} (${memory.date})"
                                    Text(
                                        text = "$memDate ${memory.mood}",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                    Text(
                                        text = memory.content,
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                    if (memory.attachments.isNotEmpty()) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        memory.attachments.forEach { fileName ->
                                            AttachmentItemCard(
                                                fileName = fileName,
                                                strings = strings,
                                                glassCardColor = glassCardColor,
                                                glassBorder = glassBorder,
                                                isCurrentPlaying = playingFileName == fileName && isPlaying,
                                                isCurrentPaused = playingFileName == fileName && !isPlaying,
                                                onTogglePlay = { toggleAudioPlayback(fileName) },
                                                onOpen = { openAttachedFile(context, fileName, strings) { showMessage(it) } },
                                                onDelete = null
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                }
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = strings.moodLabel,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f)
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(strings.moods) { mood ->
                                val isSelected = selectedMood == mood
                                val scale by animateFloatAsState(
                                    targetValue = if (isSelected) 1.08f else 1.0f,
                                    label = "mood_scale"
                                )
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        selectedMood = if (isSelected) "" else mood
                                    },
                                    modifier = Modifier.scale(scale),
                                    shape = RoundedCornerShape(14.dp),
                                    label = { Text(mood, fontSize = 13.sp) }
                                )
                            }
                        }
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .bringIntoViewRequester(editorBringIntoView),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = glassCardColor),
                        border = glassBorder
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            val lineHeightSp = (fontSize + 10).sp
                            OutlinedTextField(
                                value = noteText,
                                onValueChange = { noteText = it },
                                textStyle = TextStyle(
                                    fontFamily = VazirmatnFontFamily,
                                    fontSize = fontSize.sp,
                                    lineHeight = lineHeightSp
                                ),
                                placeholder = {
                                    Text(
                                        text = strings.notePlaceholder,
                                        fontSize = fontSize.sp,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 160.dp, max = 300.dp)
                                    .onFocusChanged { focusState ->
                                        if (focusState.isFocused) {
                                            scope.launch {
                                                delay(150)
                                                editorBringIntoView.bringIntoView()
                                            }
                                        }
                                    }
                                    .drawBehind {
                                        val stepPx = lineHeightSp.toPx()
                                        var y = stepPx + 14.dp.toPx()
                                        while (y < size.height - 8.dp.toPx()) {
                                            drawLine(
                                                color = lineColor,
                                                start = Offset(10.dp.toPx(), y),
                                                end = Offset(size.width - 10.dp.toPx(), y),
                                                strokeWidth = 1.dp.toPx()
                                            )
                                            y += stepPx
                                        }
                                    },
                                shape = RoundedCornerShape(16.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                    unfocusedBorderColor = Color.Transparent,
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent
                                )
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(strings.tags) { tag ->
                                    val isSelected = selectedTags.contains(tag)
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = {
                                            selectedTags = if (isSelected) selectedTags - tag else selectedTags + tag
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        label = { Text("#$tag", fontSize = 12.sp) }
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    FilledTonalButton(
                                        onClick = { filePickerLauncher.launch(arrayOf("*/*")) },
                                        shape = RoundedCornerShape(14.dp),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Add,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(strings.attachFile, fontSize = 13.sp)
                                    }

                                    Button(
                                        onClick = {
                                            if (isRecording) {
                                                stopVoiceRecording()
                                            } else {
                                                val hasPermission = ContextCompat.checkSelfPermission(
                                                    context,
                                                    Manifest.permission.RECORD_AUDIO
                                                ) == PackageManager.PERMISSION_GRANTED
                                                if (hasPermission) {
                                                    startVoiceRecording()
                                                } else {
                                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                                }
                                            }
                                        },
                                        shape = RoundedCornerShape(14.dp),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (isRecording) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                                        )
                                    ) {
                                        val mins = recordingSeconds / 60
                                        val secs = recordingSeconds % 60
                                        Text(
                                            text = if (isRecording) strings.stopRecording.format(mins, secs) else strings.recordVoice,
                                            fontSize = 13.sp
                                        )
                                    }
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    if (saveStatus.isNotEmpty()) {
                                        Text(
                                            text = saveStatus,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    val wordCount = if (noteText.isBlank()) 0 else noteText.trim().split(Regex("\\s+")).size
                                    Text(
                                        text = "$wordCount ${strings.words} | ${noteText.length} ${strings.chars}",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = imageAttachments.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = strings.photosHeader.format(imageAttachments.size),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(imageAttachments) { fileName ->
                                    PhotoGalleryCard(
                                        fileName = fileName,
                                        onOpen = { openAttachedFile(context, fileName, strings) { showMessage(it) } },
                                        onDelete = {
                                            attachments = attachments - fileName
                                            dbHelper.saveEntry(currentDate, noteText, attachments, selectedMood, selectedTags)
                                            showMessage(strings.fileDeleted)
                                        }
                                    )
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = otherAttachments.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = strings.filesHeader.format(otherAttachments.size),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            otherAttachments.forEach { fileName ->
                                AttachmentItemCard(
                                    fileName = fileName,
                                    strings = strings,
                                    glassCardColor = glassCardColor,
                                    glassBorder = glassBorder,
                                    isCurrentPlaying = playingFileName == fileName && isPlaying,
                                    isCurrentPaused = playingFileName == fileName && !isPlaying,
                                    onTogglePlay = { toggleAudioPlayback(fileName) },
                                    onOpen = { openAttachedFile(context, fileName, strings) { showMessage(it) } },
                                    onDelete = {
                                        if (playingFileName == fileName) {
                                            releasePlayer()
                                        }
                                        attachments = attachments - fileName
                                        dbHelper.saveEntry(currentDate, noteText, attachments, selectedMood, selectedTags)
                                        showMessage(strings.fileDeleted)
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }

    if (showStatsDialog) {
        val allEntries = remember { dbHelper.getAllEntries() }
        val streak = remember(allEntries) { calculateStreak(allEntries) }
        val totalFiles = remember(allEntries) { allEntries.sumOf { it.attachments.size } }
        val moodCounts = remember(allEntries) {
            allEntries.map { it.mood }.filter { it.isNotBlank() }.groupingBy { it }.eachCount()
        }

        AlertDialog(
            onDismissRequest = { showStatsDialog = false },
            title = { Text(strings.statsTitle, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatRow(strings.totalEntriesLabel, "${allEntries.size}")
                    StatRow(strings.streakLabel, "$streak ${strings.daysUnit}")
                    StatRow(strings.totalFilesLabel, "$totalFiles")
                    if (moodCounts.isNotEmpty()) {
                        HorizontalDivider()
                        Text(strings.moodStatsLabel, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        moodCounts.entries.sortedByDescending { it.value }.forEach { (mood, count) ->
                            StatRow(mood, "$count")
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = { showStatsDialog = false }) {
                    Text(strings.close)
                }
            }
        )
    }

    if (showBackupDialog) {
        AlertDialog(
            onDismissRequest = { showBackupDialog = false },
            title = { Text(strings.backupTitle, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(strings.backupDesc, fontSize = 13.sp)
                    Button(
                        onClick = {
                            showBackupDialog = false
                            pdfExportLauncher.launch("DailyJournal_$currentDate.pdf")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(strings.exportPdf)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                showBackupDialog = false
                                backupLauncher.launch("DailyJournal_Backup_$currentDate.zip")
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(strings.createBackup, fontSize = 12.sp)
                        }
                        OutlinedButton(
                            onClick = {
                                showBackupDialog = false
                                restoreLauncher.launch(arrayOf("application/zip", "application/octet-stream", "*/*"))
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(strings.restoreBackup, fontSize = 12.sp)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showBackupDialog = false }) {
                    Text(strings.close)
                }
            }
        )
    }

    if (showSettingsDialog) {
        AlertDialog(
            onDismissRequest = { showSettingsDialog = false },
            title = { Text(strings.settingsTitle, fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(strings.themeLabel, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(strings.themeNames.indices.toList()) { idx ->
                            FilterChip(
                                selected = themeIndex == idx,
                                onClick = { onThemeChange(idx) },
                                label = { Text(strings.themeNames[idx], fontSize = 12.sp) }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(strings.darkModeLabel, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Switch(checked = isDarkMode, onCheckedChange = onToggleDarkMode)
                    }

                    Column {
                        Text(
                            text = strings.fontSizeLabel.format(fontSize.toInt()),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Slider(
                            value = fontSize,
                            onValueChange = onFontSizeChange,
                            valueRange = 13f..22f,
                            steps = 8
                        )
                    }

                    HorizontalDivider()

                    Text(strings.languageLabel, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = !isEnglish,
                            onClick = { onToggleLanguage(false) },
                            label = { Text("فارسی") },
                            modifier = Modifier.weight(1f)
                        )
                        FilterChip(
                            selected = isEnglish,
                            onClick = { onToggleLanguage(true) },
                            label = { Text("English") },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    HorizontalDivider()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(strings.biometricLockLabel, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(
                                text = strings.biometricLockDesc,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
                            )
                        }
                        Switch(
                            checked = isLockEnabled,
                            onCheckedChange = { checked ->
                                if (checked) {
                                    if (isDeviceSecure(context)) {
                                        onToggleLock(true)
                                        showMessage(strings.lockEnabledMsg)
                                    } else {
                                        showMessage(strings.noDeviceLockError)
                                    }
                                } else {
                                    onToggleLock(false)
                                    showMessage(strings.lockDisabledMsg)
                                }
                            }
                        )
                    }

                    HorizontalDivider()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(strings.reminderLabel, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Switch(
                            checked = reminderEnabled,
                            onCheckedChange = { checked ->
                                if (checked) {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        scheduleDailyReminder(context, reminderHour, reminderMinute)
                                        reminderEnabled = true
                                        prefs.edit().putBoolean("reminder_enabled", true).apply()
                                        showMessage(strings.reminderEnabledMsg.format(reminderHour, reminderMinute))
                                    }
                                } else {
                                    cancelDailyReminder(context)
                                    reminderEnabled = false
                                    prefs.edit().putBoolean("reminder_enabled", false).apply()
                                    showMessage(strings.reminderDisabledMsg)
                                }
                            }
                        )
                    }

                    if (reminderEnabled) {
                        OutlinedButton(
                            onClick = {
                                TimePickerDialog(
                                    context,
                                    { _, hour, minute ->
                                        reminderHour = hour
                                        reminderMinute = minute
                                        prefs.edit()
                                            .putInt("reminder_hour", hour)
                                            .putInt("reminder_minute", minute)
                                            .apply()
                                        scheduleDailyReminder(context, hour, minute)
                                        showMessage(strings.reminderEnabledMsg.format(hour, minute))
                                    },
                                    reminderHour,
                                    reminderMinute,
                                    true
                                ).show()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(strings.reminderTimeBtn.format(reminderHour, reminderMinute))
                        }
                    }

                    HorizontalDivider()

                    OutlinedButton(
                        onClick = { showAboutDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.aboutTitle)
                    }
                }
            },
            confirmButton = {
                Button(onClick = { showSettingsDialog = false }) {
                    Text(strings.close)
                }
            }
        )
    }

    if (showAboutDialog) {
        val packageInfo = remember(context) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    context.packageManager.getPackageInfo(
                        context.packageName,
                        PackageManager.PackageInfoFlags.of(0)
                    )
                } else {
                    @Suppress("DEPRECATION")
                    context.packageManager.getPackageInfo(context.packageName, 0)
                }
            } catch (_: Exception) {
                null
            }
        }
        val versionName = packageInfo?.versionName ?: "1.0"
        val versionCode = if (packageInfo != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                packageInfo.longVersionCode
            } else {
                @Suppress("DEPRECATION")
                packageInfo.versionCode.toLong()
            }
        } else {
            1L
        }

        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text(strings.aboutTitle, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = strings.appTitle,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = strings.aboutVersionLabel.format(versionName, versionCode),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(text = strings.aboutDeveloperLabel, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Text(
                        text = strings.aboutCopyrightLabel,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    HorizontalDivider()
                    Text(text = strings.aboutDesc, fontSize = 13.sp, lineHeight = 20.sp)
                }
            },
            confirmButton = {
                Button(onClick = { showAboutDialog = false }) {
                    Text(strings.close)
                }
            }
        )
    }
}

fun exportJournalToPdf(
    context: Context,
    destUri: Uri,
    entries: List<JournalEntry>,
    isEnglish: Boolean
): Boolean {
    return try {
        val pdfDocument = PdfDocument()
        val pageWidth = 595
        val pageHeight = 842
        val margin = 40f
        val contentWidth = (pageWidth - 2 * margin).toInt()

        val regularTypeface = ResourcesCompat.getFont(context, R.font.vazirmatn_regular) ?: Typeface.DEFAULT
        val boldTypeface = ResourcesCompat.getFont(context, R.font.vazirmatn_bold) ?: Typeface.DEFAULT_BOLD

        val titlePaint = TextPaint().apply {
            color = android.graphics.Color.parseColor("#1E3A8A")
            textSize = 18f
            typeface = boldTypeface
            isAntiAlias = true
        }
        val datePaint = TextPaint().apply {
            color = android.graphics.Color.parseColor("#9A3412")
            textSize = 13f
            typeface = boldTypeface
            isAntiAlias = true
        }
        val bodyPaint = TextPaint().apply {
            color = android.graphics.Color.parseColor("#1F2937")
            textSize = 12f
            typeface = regularTypeface
            isAntiAlias = true
        }
        val linePaint = android.graphics.Paint().apply {
            color = android.graphics.Color.parseColor("#E5E7EB")
            strokeWidth = 1f
        }

        val alignment = if (isEnglish) Layout.Alignment.ALIGN_NORMAL else Layout.Alignment.ALIGN_OPPOSITE

        var pageNumber = 1
        var page = pdfDocument.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
        var canvas = page.canvas
        var y = margin

        fun drawTextLayout(text: String, paint: TextPaint, spacingAfter: Float) {
            val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, contentWidth)
                .setAlignment(alignment)
                .setLineSpacing(4f, 1.1f)
                .build()

            if (y + layout.height > pageHeight - margin) {
                pdfDocument.finishPage(page)
                pageNumber++
                page = pdfDocument.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
                canvas = page.canvas
                y = margin
            }

            canvas.save()
            canvas.translate(margin, y)
            layout.draw(canvas)
            canvas.restore()
            y += layout.height + spacingAfter
        }

        val docTitle = if (isEnglish) "Daily Journal Archive" else "آرشیو دفترچه خاطرات"
        drawTextLayout(docTitle, titlePaint, 16f)
        canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
        y += 16f

        entries.forEach { entry ->
            val dateHeader = if (isEnglish) {
                "${entry.date}   ${entry.mood}"
            } else {
                "${formatJalaliDate(entry.date)} (${entry.date})   ${entry.mood}"
            }
            drawTextLayout(dateHeader, datePaint, 6f)

            if (entry.content.isNotBlank()) {
                drawTextLayout(entry.content, bodyPaint, 8f)
            }

            if (entry.tags.isNotEmpty()) {
                val tagsLine = entry.tags.joinToString("  ") { "#$it" }
                drawTextLayout(tagsLine, bodyPaint, 6f)
            }

            if (y + 16f < pageHeight - margin) {
                canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
                y += 14f
            }
        }

        pdfDocument.finishPage(page)
        context.contentResolver.openOutputStream(destUri)?.use { out ->
            pdfDocument.writeTo(out)
        }
        pdfDocument.close()
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    }
}

@Composable
fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 14.sp)
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

fun calculateStreak(entries: List<JournalEntry>): Int {
    if (entries.isEmpty()) return 0
    val dateSet = entries.map { it.date }.toSet()
    val df = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val cal = Calendar.getInstance()
    var streak = 0
    if (!dateSet.contains(df.format(cal.time))) {
        cal.add(Calendar.DAY_OF_YEAR, -1)
    }
    while (dateSet.contains(df.format(cal.time))) {
        streak++
        cal.add(Calendar.DAY_OF_YEAR, -1)
    }
    return streak
}

@Composable
fun PhotoGalleryCard(
    fileName: String,
    onOpen: () -> Unit,
    onDelete: () -> Unit
) {
    val context = LocalContext.current
    val thumbnail by produceState<ImageBitmap?>(initialValue = null, key1 = fileName) {
        value = withContext(Dispatchers.IO) {
            loadScaledBitmap(File(context.filesDir, fileName), 400)?.asImageBitmap()
        }
    }

    Box(
        modifier = Modifier
            .size(124.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .clickable { onOpen() }
    ) {
        if (thumbnail != null) {
            Image(
                bitmap = thumbnail!!,
                contentDescription = fileName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        IconButton(
            onClick = onDelete,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(5.dp)
                .size(26.dp)
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.55f))
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(15.dp)
            )
        }
    }
}

fun scheduleDailyReminder(context: Context, hour: Int, minute: Int) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    val intent = Intent(context, ReminderReceiver::class.java)
    val pendingIntent = PendingIntent.getBroadcast(
        context,
        1001,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val cal = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, hour)
        set(Calendar.MINUTE, minute)
        set(Calendar.SECOND, 0)
        if (timeInMillis <= System.currentTimeMillis()) {
            add(Calendar.DAY_OF_YEAR, 1)
        }
    }

    alarmManager.setInexactRepeating(
        AlarmManager.RTC_WAKEUP,
        cal.timeInMillis,
        AlarmManager.INTERVAL_DAY,
        pendingIntent
    )
}

fun cancelDailyReminder(context: Context) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    val intent = Intent(context, ReminderReceiver::class.java)
    val pendingIntent = PendingIntent.getBroadcast(
        context,
        1001,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )
    alarmManager.cancel(pendingIntent)
}

@Composable
fun TimelineSearchView(
    modifier: Modifier = Modifier,
    strings: AppStrings,
    isEnglish: Boolean,
    glassCardColor: Color,
    glassBorder: BorderStroke,
    dbHelper: JournalDbHelper,
    onSelectDate: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedTagFilter by remember { mutableStateOf<String?>(null) }
    val allEntries = remember { dbHelper.getAllEntries() }

    val filteredEntries = remember(searchQuery, selectedTagFilter, allEntries) {
        allEntries.filter { entry ->
            val matchesQuery = searchQuery.isBlank() ||
                    entry.content.contains(searchQuery, ignoreCase = true) ||
                    entry.date.contains(searchQuery, ignoreCase = true) ||
                    formatJalaliDate(entry.date).contains(searchQuery, ignoreCase = true) ||
                    entry.mood.contains(searchQuery, ignoreCase = true)
            val matchesTag = selectedTagFilter == null || entry.tags.contains(selectedTagFilter)
            matchesQuery && matchesTag
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(strings.searchPlaceholder) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = glassCardColor,
                unfocusedContainerColor = glassCardColor
            )
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                FilterChip(
                    selected = selectedTagFilter == null,
                    onClick = { selectedTagFilter = null },
                    label = { Text(strings.allTags) }
                )
            }
            items(strings.tags) { tag ->
                FilterChip(
                    selected = selectedTagFilter == tag,
                    onClick = {
                        selectedTagFilter = if (selectedTagFilter == tag) null else tag
                    },
                    label = { Text("#$tag") }
                )
            }
        }

        if (filteredEntries.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = strings.noEntriesFound,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(filteredEntries) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectDate(entry.date) },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = glassCardColor),
                        border = glassBorder
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isEnglish) entry.date else formatJalaliDate(entry.date),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (entry.mood.isNotBlank()) {
                                    Text(text = entry.mood, fontSize = 13.sp)
                                }
                            }
                            if (entry.content.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = entry.content,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis,
                                    fontSize = 14.sp
                                )
                            }
                            if (entry.tags.isNotEmpty() || entry.attachments.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = entry.tags.joinToString(" ") { "#$it" },
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
                                    )
                                    if (entry.attachments.isNotEmpty()) {
                                        Text(
                                            text = strings.filesCount.format(entry.attachments.size),
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun formatJalaliDate(gregorianDate: String): String {
    return try {
        val parts = gregorianDate.split("-")
        val gy = parts[0].toInt()
        val gm = parts[1].toInt()
        val gd = parts[2].toInt()

        val gdm = intArrayOf(0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334)
        val gy2 = if (gm > 2) gy + 1 else gy
        var days = 355666 + (365 * gy) + ((gy2 + 3) / 4) - ((gy2 + 99) / 100) + ((gy2 + 399) / 400) + gd + gdm[gm - 1]
        var jy = -1595 + (33 * (days / 12053))
        days %= 12053
        jy += 4 * (days / 1461)
        days %= 1461
        if (days > 365) {
            jy += (days - 1) / 365
            days = (days - 1) % 365
        }
        val jm: Int
        val jd: Int
        if (days < 186) {
            jm = 1 + (days / 31)
            jd = 1 + (days % 31)
        } else {
            jm = 7 + ((days - 186) / 30)
            jd = 1 + ((days - 186) % 30)
        }
        val months = arrayOf(
            "", "فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور",
            "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"
        )
        "$jd ${months[jm]} $jy"
    } catch (e: Exception) {
        gregorianDate
    }
}

@Composable
fun AttachmentItemCard(
    fileName: String,
    strings: AppStrings,
    glassCardColor: Color,
    glassBorder: BorderStroke,
    isCurrentPlaying: Boolean = false,
    isCurrentPaused: Boolean = false,
    onTogglePlay: (() -> Unit)? = null,
    onOpen: () -> Unit,
    onDelete: (() -> Unit)?
) {
    val context = LocalContext.current
    val isImage = remember(fileName) { isImageFile(fileName) }
    val isAudio = remember(fileName) { isAudioFile(fileName) }
    val thumbnail by produceState<ImageBitmap?>(initialValue = null, key1 = fileName) {
        if (isImage) {
            value = withContext(Dispatchers.IO) {
                loadScaledBitmap(File(context.filesDir, fileName), 300)?.asImageBitmap()
            }
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable {
                if (isAudio && onTogglePlay != null) {
                    onTogglePlay()
                } else {
                    onOpen()
                }
            },
        shape = RoundedCornerShape(16.dp),
        color = glassCardColor,
        border = glassBorder
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (thumbnail != null) {
                Image(
                    bitmap = thumbnail!!,
                    contentDescription = fileName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            } else {
                Surface(
                    modifier = Modifier.size(44.dp),
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        val iconEmoji = when {
                            isAudio -> "🎙️"
                            isImage -> "🖼️"
                            else -> "📄"
                        }
                        Text(text = iconEmoji, fontSize = 18.sp)
                    }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = fileName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                val statusText = when {
                    isAudio && isCurrentPlaying -> strings.audioPlaying
                    isAudio && isCurrentPaused -> strings.audioPaused
                    isAudio -> "${strings.playAudio} / ${strings.pauseAudio}"
                    else -> strings.tapToOpen
                }
                Text(
                    text = statusText,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (isAudio && onTogglePlay != null) {
                FilledTonalButton(
                    onClick = onTogglePlay,
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isCurrentPlaying) "⏸ ${strings.pauseAudio}" else "▶ ${strings.playAudio}",
                        fontSize = 12.sp
                    )
                }
            }

            if (onDelete != null) {
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = strings.delete,
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

fun isImageFile(fileName: String): Boolean {
    val ext = fileName.substringAfterLast('.', "").lowercase(Locale.ROOT)
    return ext in listOf("jpg", "jpeg", "png", "webp", "bmp", "gif")
}

fun isAudioFile(fileName: String): Boolean {
    val ext = fileName.substringAfterLast('.', "").lowercase(Locale.ROOT)
    return ext in listOf("m4a", "mp3", "wav", "ogg", "aac")
}

fun loadScaledBitmap(file: File, maxSize: Int = 300): Bitmap? {
    if (!file.exists()) return null
    return try {
        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(file.absolutePath, options)
        var sampleSize = 1
        while (options.outWidth / sampleSize > maxSize || options.outHeight / sampleSize > maxSize) {
            sampleSize *= 2
        }
        val decodeOptions = BitmapFactory.Options().apply { inSampleSize = sampleSize }
        BitmapFactory.decodeFile(file.absolutePath, decodeOptions)
    } catch (e: Exception) {
        null
    }
}

fun openAttachedFile(context: Context, fileName: String, strings: AppStrings, onError: (String) -> Unit) {
    val file = File(context.filesDir, fileName)
    if (!file.exists()) {
        onError(strings.fileNotFound)
        return
    }
    try {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val extension = file.extension.lowercase(Locale.ROOT)
        val mimeType = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension) ?: "*/*"

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, mimeType)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(Intent.createChooser(intent, strings.openWith))
    } catch (e: Exception) {
        e.printStackTrace()
        onError(strings.noAppToOpen)
    }
}

fun copyFileToInternalStorage(context: Context, uri: Uri): String? {
    return try {
        var fileName = "file_${System.currentTimeMillis()}"
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (cursor.moveToFirst() && nameIndex >= 0) {
                fileName = cursor.getString(nameIndex)
            }
        }
        var destFile = File(context.filesDir, fileName)
        if (destFile.exists()) {
            val nameWithoutExt = fileName.substringBeforeLast('.', fileName)
            val ext = fileName.substringAfterLast('.', "")
            fileName = if (ext.isNotEmpty() && fileName.contains('.')) {
                "${nameWithoutExt}_${System.currentTimeMillis()}.$ext"
            } else {
                "${fileName}_${System.currentTimeMillis()}"
            }
            destFile = File(context.filesDir, fileName)
        }
        context.contentResolver.openInputStream(uri)?.use { input ->
            destFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        fileName
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

fun createBackupZip(context: Context, destUri: Uri): Boolean {
    return try {
        context.contentResolver.openOutputStream(destUri)?.use { outputStream ->
            ZipOutputStream(outputStream).use { zos ->
                val dbFile = context.getDatabasePath("DailyJournal.db")
                if (dbFile.exists()) {
                    zos.putNextEntry(ZipEntry("db/DailyJournal.db"))
                    FileInputStream(dbFile).use { it.copyTo(zos) }
                    zos.closeEntry()
                }
                context.filesDir.listFiles()?.forEach { file ->
                    if (file.isFile) {
                        zos.putNextEntry(ZipEntry("files/${file.name}"))
                        FileInputStream(file).use { it.copyTo(zos) }
                        zos.closeEntry()
                    }
                }
            }
        }
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    }
}

fun restoreBackupZip(context: Context, srcUri: Uri): Boolean {
    return try {
        context.contentResolver.openInputStream(srcUri)?.use { inputStream ->
            ZipInputStream(inputStream).use { zis ->
                var entry = zis.nextEntry
                while (entry != null) {
                    if (entry.name == "db/DailyJournal.db") {
                        val dbFile = context.getDatabasePath("DailyJournal.db")
                        dbFile.parentFile?.mkdirs()
                        FileOutputStream(dbFile).use { zis.copyTo(it) }
                    } else if (entry.name.startsWith("files/")) {
                        val fileName = entry.name.removePrefix("files/")
                        if (fileName.isNotEmpty()) {
                            val outFile = File(context.filesDir, fileName)
                            FileOutputStream(outFile).use { zis.copyTo(it) }
                        }
                    }
                    zis.closeEntry()
                    entry = zis.nextEntry
                }
            }
        }
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    }
}