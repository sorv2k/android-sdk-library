# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the Android SDK tools proguard/proguard-android.txt

# Keep ViewBinding classes
-keep class com.sorv2k.utilsdk.sample.databinding.** { *; }

# Keep the sample app's data classes (used in RecyclerView adapter)
-keep class com.sorv2k.utilsdk.sample.DemoItem { *; }
-keep class com.sorv2k.utilsdk.sample.DemoItem$* { *; }
