plugins {
    id("publishedLibrary")
}

kotlin {
    sourceSets {
        jsMain {
            dependencies {
                api(libs.compose.runtime)
                api(libs.compose.html.core)
                npm("bootstrap", "5.3.9")
                npm("@popperjs/core", "2.11.8")
            }
        }
        jsTest {
            dependencies {
                implementation(libs.compose.runtime)
                implementation(libs.compose.html.testUtils)
                implementation(libs.coroutines.test)
            }
        }
    }
}
