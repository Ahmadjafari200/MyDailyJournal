# MyDailyJournal — دفترچه خاطرات روزانه

یک اپلیکیشن شخصی دفترچه خاطرات دوزبانه (فارسی با تقویم جلالی / انگلیسی با تقویم میلادی) برای اندروید که با **Kotlin** و **Jetpack Compose** ساخته شده است.

A bilingual (Persian with Jalali calendar / English with Gregorian calendar) personal daily journal application for Android built with **Kotlin** and **Jetpack Compose**.

---

## ویژگی‌ها | Key Features

* **پشتیبانی دوزبانه و راست‌به‌چپ (RTL / LTR):** جابه‌جایی سریع میان زبان‌های فارسی و انگلیسی همراه با چیدمان مناسب رابط کاربری و فونت وزیرمتن.
* **ذخیره خودکار (Auto-Save):** ذخیره خودکار متن، حال‌وهوا، برچسب‌ها و فایل‌های ضمیمه بدون نیاز به دکمه ذخیره دستی.
* **ضبط و پخش صدا:** امکان ضبط یادداشت صوتی روزانه و پخش یا مکث آن از داخل برنامه.
* **پیوست فایل و گالری تصاویر:** افزودن عکس، سند و فایل به خاطرات هر روز و مشاهده پیش‌نمایش آن‌ها.
* **خروجی PDF و بکاپ ZIP:** استخراج آرشیو خاطرات به صورت فایل PDF، تهیه نسخه پشتیبان کامل ZIP و بازیابی اطلاعات.
* **امنیت و یادآور:** قفل ورود با اثر انگشت یا رمز گوشی و تنظیم یادآور روزانه برای نوشتن خاطرات.
* **شخصی‌سازی و آمار:** انتخاب تم رنگی، حالت شب (Dark Mode)، تنظیم اندازه فونت و مشاهده آمار نوشتن و حال‌وهوا.

---

## ساختار پوشه‌ها | Project Structure

```text
MyDailyJournal/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/dailyjournal/
│           │   ├── MainActivity.kt
│           │   ├── JournalDbHelper.kt
│           │   └── ReminderReceiver.kt
│           └── res/
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── .gitignore
