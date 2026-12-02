/*
 * SPDX-FileCopyrightText: 2024-2026 shining-cat
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package fr.shiningcat.simplehiit.extensions

import com.android.build.api.dsl.LibraryExtension
import fr.shiningcat.simplehiit.config.ConfigLibrary
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

internal fun Project.configureAndroidLibraryKotlin(commonExtension: LibraryExtension) {
    commonExtension.apply {
        // Auto-generate namespace from project path only if not already set
        // Example: :android:mobile:ui:home -> fr.shiningcat.simplehiit.android.mobile.ui.home
        if (namespace == null) {
            namespace = "fr.shiningcat.simplehiit${project.path.replace(":", ".").replace("-", "")}"
        }

        compileSdk = ConfigLibrary.config.compileSdkVersion
        compileSdkMinor = ConfigLibrary.config.compileSdkMinorVersion
        testCoverage.jacocoVersion = libs.findVersion("jacoco").get().requiredVersion
        defaultConfig.apply {
            minSdk = ConfigLibrary.config.minSdkVersion
            testInstrumentationRunner = "fr.shiningcat.simplehiit.testutils.KoinTestRunner"
            testOptions.animationsDisabled = true
            vectorDrawables.useSupportLibrary = true
        }
        compileOptions {
            sourceCompatibility = ConfigLibrary.jvm.javaVersion
            targetCompatibility = ConfigLibrary.jvm.javaVersion
        }
        packaging {
            resources {
                excludes.addAll(
                    listOf(
                        "META-INF/LICENSE.md",
                        "META-INF/LICENSE-notice.md",
                        "/META-INF/{AL2.0,LGPL2.1}",
                    ),
                )
            }
        }
    }
    configureKotlin<KotlinAndroidProjectExtension>()
}
