package com.example.dailyjournal

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class JournalEntry(
    val date: String,             // فرمت: YYYY-MM-DD
    val monthDay: String,         // فرمت: MM-DD
    val content: String,          // متن خاطره
    val attachments: List<String>,// لیست فایل‌های ضمیمه
    val mood: String = "",        // حال‌وهوای روز
    val tags: List<String> = emptyList() // برچسب‌ها
)

class JournalDbHelper(context: Context) : SQLiteOpenHelper(context, "DailyJournal.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE entries (
                date TEXT PRIMARY KEY,
                month_day TEXT,
                content TEXT,
                attachments TEXT,
                mood TEXT DEFAULT '',
                tags TEXT DEFAULT ''
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE entries ADD COLUMN mood TEXT DEFAULT ''")
            db.execSQL("ALTER TABLE entries ADD COLUMN tags TEXT DEFAULT ''")
        }
    }

    fun saveEntry(
        date: String,
        content: String,
        attachments: List<String>,
        mood: String = "",
        tags: List<String> = emptyList()
    ) {
        val db = writableDatabase
        val monthDay = if (date.length >= 10) date.substring(5, 10) else ""
        val values = ContentValues().apply {
            put("date", date)
            put("month_day", monthDay)
            put("content", content)
            put("attachments", attachments.joinToString("|"))
            put("mood", mood)
            put("tags", tags.joinToString("|"))
        }
        db.insertWithOnConflict("entries", null, values, SQLiteDatabase.CONFLICT_REPLACE)
    }

    fun getEntryByDate(date: String): JournalEntry? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT date, month_day, content, attachments, mood, tags FROM entries WHERE date = ?",
            arrayOf(date)
        )
        var entry: JournalEntry? = null
        if (cursor.moveToFirst()) {
            entry = cursorToEntry(cursor)
        }
        cursor.close()
        return entry
    }

    fun getPastYearsMemories(todayDate: String): List<JournalEntry> {
        val list = mutableListOf<JournalEntry>()
        if (todayDate.length < 10) return list
        val monthDay = todayDate.substring(5, 10)

        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT date, month_day, content, attachments, mood, tags FROM entries WHERE month_day = ? AND date != ? ORDER BY date DESC",
            arrayOf(monthDay, todayDate)
        )
        while (cursor.moveToNext()) {
            list.add(cursorToEntry(cursor))
        }
        cursor.close()
        return list
    }

    // دریافت تمام خاطرات برای صفحه فهرست و جستجو
    fun getAllEntries(): List<JournalEntry> {
        val list = mutableListOf<JournalEntry>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT date, month_day, content, attachments, mood, tags FROM entries ORDER BY date DESC",
            null
        )
        while (cursor.moveToNext()) {
            val entry = cursorToEntry(cursor)
            if (entry.content.isNotBlank() || entry.attachments.isNotEmpty() || entry.mood.isNotBlank() || entry.tags.isNotEmpty()) {
                list.add(entry)
            }
        }
        cursor.close()
        return list
    }

    private fun cursorToEntry(cursor: android.database.Cursor): JournalEntry {
        val attStr = cursor.getString(3) ?: ""
        val attList = if (attStr.isBlank()) emptyList() else attStr.split("|")
        val moodStr = cursor.getString(4) ?: ""
        val tagsStr = cursor.getString(5) ?: ""
        val tagsList = if (tagsStr.isBlank()) emptyList() else tagsStr.split("|")

        return JournalEntry(
            date = cursor.getString(0),
            monthDay = cursor.getString(1),
            content = cursor.getString(2) ?: "",
            attachments = attList,
            mood = moodStr,
            tags = tagsList
        )
    }
}