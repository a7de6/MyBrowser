# Keep WebView JavaScript Interfaces
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

# Keep Room Entities/DAOs
-keep class com.example.mybrowser.data.** { *; }

# Keep DataStore Serializers
-keep class com.example.mybrowser.data.SettingsSerializer { *; }

# Keep Compose generated code
-keep class androidx.compose.runtime.** { *; }
-keep class androidx.compose.ui.** { *; }

# Okio
-dontwarn okio.**
-keep class okio.** { *; }

# Coil
-dontwarn coil.**
-keep class coil.** { *; }

# Accompanist
-dontwarn com.google.accompanist.**
-keep class com.google.accompanist.** { *; }