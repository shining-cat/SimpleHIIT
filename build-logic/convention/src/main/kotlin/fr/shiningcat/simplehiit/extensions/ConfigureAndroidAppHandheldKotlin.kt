/*
 * SPDX-FileCopyrightText: 2024-2026 shining-cat
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package fr.shiningcat.simplehiit.extensions

import com.android.build.api.dsl.ApplicationExtension
import fr.shiningcat.simplehiit.config.ConfigHandheld
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

internal fun Project.configureAndroidAppHandheldKotlin(commonExtension: ApplicationExtension) {
    commonExtension.apply {
        namespace = ConfigHandheld.config.nameSpace
        compileSdk = ConfigHandheld.config.compileSdkVersion
        compileSdkMinor = ConfigHandheld.config.compileSdkMinorVersion
        testCoverage.jacocoVersion = libs.findVersion("jacoco").get().requiredVersion
        defaultConfig.apply {
            minSdk = ConfigHandheld.config.minSdkVersion
            testInstrumentationRunner = "fr.shiningcat.simplehiit.testutils.KoinTestRunner"
            vectorDrawables.useSupportLibrary = true
        }
        compileOptions {
            sourceCompatibility = ConfigHandheld.jvm.javaVersion
            targetCompatibility = ConfigHandheld.jvm.javaVersion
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

        dependencies {
            add("implementation", libs.findLibrary("androidx.appcompat").get())
        }
    }
    configureKotlin<KotlinAndroidProjectExtension>()
}
