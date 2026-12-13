# R8 shrinks and optimizes the distributed APK, but keeps real class and method names so a
# stack trace from logcat reads without a per-release mapping file.
-dontobfuscate
# Source file names and line numbers in those stack traces.
-keepattributes SourceFile,LineNumberTable
