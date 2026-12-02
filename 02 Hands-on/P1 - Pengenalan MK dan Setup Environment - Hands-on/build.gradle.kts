plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
}

// Optional local output path keeps generated files outside cloud-synced folders.
val localBuildProperties = java.util.Properties()
val localBuildPropertiesFile = rootProject.file("local.properties")
if (localBuildPropertiesFile.isFile) {
    localBuildPropertiesFile.inputStream().use { localBuildProperties.load(it) }
}
localBuildProperties.getProperty("build.outputRoot")?.takeIf { it.isNotBlank() }?.let { outputRoot ->
    val outputDirectory = rootProject.file(outputRoot)
    allprojects {
        val projectDirectory = if (path == ":") "_root" else path.removePrefix(":").replace(':', '/')
        layout.buildDirectory.set(outputDirectory.resolve(projectDirectory))
    }
}
