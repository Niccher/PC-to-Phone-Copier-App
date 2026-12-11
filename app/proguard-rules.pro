# Preserve Retrofit interfaces & annotations
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}

# Preserve Gson / API model classes and fields
-keep class com.niccher.p2p_copier_app.model.** { *; }
-keep class com.niccher.p2p_copier_app.db.entity.** { *; }

# Keep OkHttp / Okio internal classes
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**

# Keep ML Kit OCR classes
-keep class com.google.mlkit.** { *; }
