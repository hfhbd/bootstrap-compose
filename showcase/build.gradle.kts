plugins {
    id("setup")
}

kotlin {
    js {
        browser {
            binaries.executable()
            useEsModules()
            commonWebpackConfig {
                scssSupport {
                    enabled = true
                }
            }
        }
    }

    sourceSets {
        jsMain {
            dependencies {
                implementation(libs.compose.runtime)
                implementation(libs.coroutines.core)
                implementation(project(":core"))
                implementation(project(":icons"))
            }
        }
    }
}
