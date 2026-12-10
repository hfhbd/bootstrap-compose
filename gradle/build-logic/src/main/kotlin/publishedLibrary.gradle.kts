import org.gradle.api.publish.maven.*

plugins {
    id("setup")
    id("maven-publish")
    id("signing")
    id("io.github.hfhbd.mavencentral")
    id("dev.sigstore.sign")
}

kotlin {
    js {
        browser {
            binaries.library()
        }
    }

    explicitApi()
}

val emptyJar = tasks.register("emptyJar", Jar::class)

publishing {
    publications {
        withType<MavenPublication>().configureEach {
            artifact(emptyJar) {
                classifier = "javadoc"
            }
            pom {
                name = "app.softwork Bootstrap Library for JetBrains Compose Web"
                description = "A wrapper for Bootstrap to use with JetBrains Compose Web"
                url = "https://github.com/hfhbd/bootstrap-compose"
                licenses {
                    license {
                        name = "Apache-2.0"
                        url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                    }
                }
                developers {
                    developer {
                        id = "hfhbd"
                        name = "Philip Wedemann"
                        email = "mybztg+mavencentral@icloud.com"
                    }
                }
                scm {
                    connection = "scm:git://github.com/hfhbd/bootstrap-compose.git"
                    developerConnection = "scm:git://github.com/hfhbd/bootstrap-compose.git"
                    url = "https://github.com/hfhbd/bootstrap-compose"
                }
            }
        }
    }
}

signing {
    useInMemoryPgpKeys(
        providers.gradleProperty("signingKey").orNull,
        providers.gradleProperty("signingPassword").orNull,
    )
    isRequired = providers.gradleProperty("signingKey").isPresent
    sign(publishing.publications)
}

// https://youtrack.jetbrains.com/issue/KT-46466
val signingTasks = tasks.withType<Sign>()
tasks.withType<AbstractPublishToMaven>().configureEach {
    dependsOn(signingTasks)
}
