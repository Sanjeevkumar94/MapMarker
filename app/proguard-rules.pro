# ✅ Keep Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keepclasseswithmembernames class * {
    @dagger.hilt.* <methods>;
}

# ✅ Keep Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keep @androidx.room.Dao class *

# ✅ Keep your data models
-keep class com.mapmarker.data.model.** { *; }

# ✅ Keep Compose
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# ✅ Keep Google Maps
-keep class com.google.android.gms.maps.** { *; }
-keep class com.google.maps.android.** { *; }
-dontwarn com.google.android.gms.**

# ✅ Keep ViewModels
-keep class * extends androidx.lifecycle.ViewModel { *; }

# ✅ Coroutines
-keepclassmembernames class kotlinx.** {
    volatile <fields>;
}

# ✅ Keep Kotlin metadata
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**