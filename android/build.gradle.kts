plugins {
    id("com.android.application") version "9.5.3" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
    // Screenshot tests of the Compose screens (JVM, no emulator).
    id("io.github.takahirom.roborazzi") version "1.82.0" apply false
}
