-keep class kotlin.** { *; }
-dontwarn kotlin.**
-keep class okhttp3.** { *; }
-dontwarn okhttp3.**
# Android komponentlari (Activity, Service, BroadcastReceiver, ContentProvider)
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver
-keep public class * extends android.content.ContentProvider

# Jetpack Compose uchun
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# JSON va reflection uchun (masalan, org.json)
-keep class org.json.** { *; }
-dontwarn org.json.**

-keep class java.net.** { *; }
-dontwarn java.net.**

# MainActivity va SessionFileManager obfuskatsiyadan mustasno (agar kerak bo'lsa, o'chirib tashlashingiz mumkin)
#-keep class ctf.mobil.session_hijacking.MainActivity { *; }
#-keep class ctf.mobil.session_hijacking.SessionFileManager { *; }

# Debug uchun kerakli bo'lsa, quyidagilarni oching:
#-keepattributes SourceFile,LineNumberTable
#-renamesourcefileattribute SourceFile