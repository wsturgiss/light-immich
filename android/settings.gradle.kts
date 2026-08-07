import java.util.Properties

pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }

val localProperties = Properties().apply {
    val file = file("local.properties")
    if (file.isFile) file.inputStream().use(::load)
}
val githubPackagesUser = localProperties.getProperty("gpr.user") ?: System.getenv("GH_PACKAGES_USER")
val githubPackagesToken = localProperties.getProperty("gpr.key") ?: System.getenv("GH_PACKAGES_TOKEN")

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            name = "GitHubPackagesKeyboard"
            url = uri("https://maven.pkg.github.com/lightphone/light-keyboard")
            credentials {
                username = githubPackagesUser
                password = githubPackagesToken
            }
        }
    }
}
rootProject.name = "PhotoBackup"
include(":app")
