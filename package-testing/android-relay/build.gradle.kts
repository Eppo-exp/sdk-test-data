// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    dependencies {
        constraints {
            // Android Gradle plugin 9.5.3 still asks for versions with known vulnerabilities.
            // Remove a line when the plugin asks for the fixed version or later by itself.
            classpath(libs.guava) {
                because("GHSA-xxph-c9ww-hj94 and GHSA-v5x9-67m3-7m56, fixed in 33.8.0")
            }
            classpath(libs.commons.lang3) { because("GHSA-j288-q9x7-2f5v, fixed in 3.18.0") }
            classpath(libs.jose4j) { because("GHSA-3677-xxcr-wjqv, fixed in 0.9.6") }
            classpath(libs.jdom2) { because("GHSA-2363-cqg2-863c, fixed in 2.0.6.1") }
            classpath(libs.bouncycastle.bcpkix) { because("GHSA-wg6q-6289-32hp, fixed in 1.84") }
            classpath(libs.bouncycastle.bcprov) {
                because("GHSA-9pwp-9qqc-pr26, GHSA-cggx-vw4r-j93f and GHSA-qp49-qgx5-5m26, fixed in 1.85")
            }
        }
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ktfmt) apply false
}
