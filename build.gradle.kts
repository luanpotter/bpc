plugins {
    kotlin("multiplatform") version "2.3.10"
    id("io.gitlab.arturbosch.detekt") version "1.23.7"
}

group = "com.example"
version = "1.0.0"

repositories {
    mavenCentral()
}

detekt {
    buildUponDefaultConfig = true
    allRules = false
    source.setFrom("src/jsMain/kotlin", "src/jsTest/kotlin")
    config.setFrom("detekt.yml")
    autoCorrect = System.getProperty("detekt.auto-correct")?.toBoolean() ?: false
}

dependencies {
    detektPlugins("io.gitlab.arturbosch.detekt:detekt-formatting:1.23.7")
}

kotlin {
    js(IR) {
        browser {
            webpackTask {
                mainOutputFileName.set("app.js")
            }
        }
        nodejs()
        binaries.executable()
    }

    sourceSets {
        val jsMain by getting {
            dependencies {
                // Add any JS-specific dependencies here
            }
        }
        val jsTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}
