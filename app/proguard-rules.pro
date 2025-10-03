# ProGuard/R8 obfuscation rules for Weekly Stock Scanner
# Comprehensive configuration for security and functionality

# Basic Android rules
-dontusemixedcaseclassnames
-dontskipnonpubliclibraryclasses
-verbose

# Preserve stack traces for crash reporting
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep Android system classes
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Application  
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver

# Keep Jetpack Compose
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# Keep Hilt/Dagger generated classes
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.AndroidEntryPoint
-keep @dagger.hilt.android.AndroidEntryPoint class * { *; }
-keep class **_HiltModules { *; }
-keep class **.*_HiltModule { *; }

# Keep Room database classes
-keep class androidx.room.** { *; }
-keep class * extends androidx.room.RoomDatabase { *; }
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Dao class * { *; }

# Keep Retrofit and OkHttp classes
-keep class retrofit2.** { *; }
-keep class okhttp3.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.google.gson.** { *; }

# Keep API model classes (for JSON serialization)
-keep class com.stockscanner.data.remote.model.** { *; }
-keep class com.stockscanner.data.local.entities.** { *; }

# Keep WorkManager classes
-keep class androidx.work.** { *; }
-keep class * extends androidx.work.Worker { *; }
-keep class * extends androidx.work.CoroutineWorker { *; }

# Keep security and encryption classes
-keep class androidx.security.crypto.** { *; }
-keep class javax.crypto.** { *; }
-keep class android.security.keystore.** { *; }

# Financial calculations - CRITICAL for accuracy
-keep class com.stockscanner.domain.calculations.** { *; }
-keep class java.math.BigDecimal { *; }
-keep class java.math.MathContext { *; }
-keep class java.math.RoundingMode { *; }

# Keep ViewModels and LiveData
-keep class androidx.lifecycle.** { *; }
-keep class * extends androidx.lifecycle.ViewModel { *; }

# Keep SQLCipher
-keep class net.sqlcipher.** { *; }
-dontwarn net.sqlcipher.**

# Keep email functionality
-keep class javax.mail.** { *; }
-keep class com.sun.mail.** { *; }
-dontwarn javax.mail.**

# Keep biometric authentication
-keep class androidx.biometric.** { *; }

# Remove logging in release builds
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
    public static *** w(...);
    public static *** e(...);
}

# Keep Material Design 3
-keep class com.google.android.material.** { *; }

# Keep Kotlin coroutines
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**

# Never obfuscate critical calculation methods
-keep class com.stockscanner.domain.calculations.TechnicalIndicators {
    public java.math.BigDecimal calculateEMA(java.util.List, int);
    public * calculateMACD(java.util.List);
    public boolean evaluateBuySignal(java.math.BigDecimal, java.math.BigDecimal, java.math.BigDecimal);
}

# Optimization settings
-optimizations !code/simplification/arithmetic
-optimizationpasses 5
-allowaccessmodification