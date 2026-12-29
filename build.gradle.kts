// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

plugins {
    // AGP 9+: Kotlin support is built in; the kotlin-android plugin no longer exists here.
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.ksp) apply false
}
