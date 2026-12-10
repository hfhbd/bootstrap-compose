plugins {
    id("setup")
}

kotlin {
    js {
        browser {
            binaries.executable()
            useEsModules()
            compilerOptions {
                target = "es2015"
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
