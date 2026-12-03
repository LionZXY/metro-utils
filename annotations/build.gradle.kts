plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlinx.binaryCompatibility)
    id("conventions.publish")
}

publish {
    configurePom(
        pomName = "Metro Utils Annotations",
        pomDescription = "Utility annotations used to generate code using metro-utils",
    )
}

apiValidation {
    @OptIn(kotlinx.validation.ExperimentalBCVApi::class)
    klib {
        enabled = true
    }
}

kotlin {
    explicitApi()
    jvmToolchain(17)

    jvm()
    iosArm64()
    iosSimulatorArm64()
    iosX64()
    macosArm64()
    @Suppress("DEPRECATION")
    macosX64()
}
