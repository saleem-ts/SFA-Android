# General settings
-ignorewarnings
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes Exceptions
-keepattributes SourceFile,LineNumberTable

# Keep usage of R class to ensure resources are found
-keepclassmembers class **.R$* {
    public static <fields>;
}

# App Code - Keep all for now to avoid breaking reflection/models
# App Code - Commented out to allow shrinking. 
# WARNING: If you use Gson/Reflection on models, you must @Keep them or add specific rules.
# -keep class com.product.sfa.** { *; }

# Keep data models if they are used in serialization (adjust package name as needed)
# -keep class com.product.sfa.Models.** { *; }
# -keep class com.product.sfa.**Model** { *; }

# Firebase
-keep class com.google.firebase.** { *; }
-dontwarn com.google.firebase.**

# Retrofit & OkHttp
-keep class retrofit2.** { *; }
-dontwarn retrofit2.**
-keep class okhttp3.** { *; }
-dontwarn okhttp3.**
-dontwarn okio.**

# Gson
-keep class sun.misc.Unsafe { *; }
-keep class com.google.gson.** { *; }

# Glide
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep public class * extends com.bumptech.glide.module.AppGlideModule
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
  **[] $VALUES;
  public *;
}
-dontwarn com.bumptech.glide.**

# MPAndroidChart
-keep class com.github.mikephil.charting.** { *; }
-dontwarn com.github.mikephil.charting.**

# ZXing
-keep class com.google.zxing.** { *; }
-dontwarn com.google.zxing.**
-dontwarn com.journeyapps.barcodescanner.**

# PDF Creator
-keep class com.tejpratap.pdfcreator.** { *; }
-dontwarn com.tejpratap.pdfcreator.**

# Other libs
-keep class com.karumi.dexter.** { *; }
-keep class com.android.volley.** { *; }
-keep class com.github.gcacace.signaturepad.** { *; }
-keep class com.kyanogen.signatureview.** { *; }

# External AARs (like DO_AndroidSDK) - Try to let R8 shrink them, but keep public interfaces if needed
# If the SDK uses complex reflection, we might need to keep it. 
# For now, let's NOT keep ** for DO otherwise `minifyEnabled` won't shrink 13MB much.
# But we might need to suppress warnings.
# Assuming the package is com.do or something. Let's find out the package of DO_AndroidSDK.