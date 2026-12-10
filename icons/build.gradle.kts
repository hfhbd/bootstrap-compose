plugins {
    id("publishedLibrary")
}

val generateSVG = tasks.register("generateSVG", io.github.hfhbd.bootstrapcompose.icons.ConvertSvg::class) {
    dependsOn(rootProject.tasks.named("kotlinNpmInstall"))
    icons = rootProject.file("build/js/node_modules/bootstrap-icons/icons")
    outputDir = project.layout.buildDirectory.dir("generated/icons")
}

kotlin {
    sourceSets {
        jsMain {
            kotlin.srcDir(generateSVG)
            dependencies {
                api(libs.compose.runtime)
                api(libs.compose.html.core)
                api(libs.compose.html.svg)
                npmDev("bootstrap-icons", "1.13.1")
            }
        }
        jsTest {
            dependencies {
                implementation(libs.compose.runtime)
                implementation(libs.compose.html.testUtils)
            }
        }
    }
}
