allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

val newBuildDir: Directory =
    rootProject.layout.buildDirectory
        .dir("../../build")
        .get()
rootProject.layout.buildDirectory.value(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
}
subprojects {
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}

subprojects {
    project.plugins.withId("com.android.library") {
        val android = project.extensions.getByName("android")
        try {
            val setNamespace = android.javaClass.getMethod("setNamespace", String::class.java)
            val getNamespace = android.javaClass.getMethod("getNamespace")
            if (getNamespace.invoke(android) == null) {
                setNamespace.invoke(android, "com.lucasjosino.on_audio_query")
            }
        } catch (e: Exception) {
        }
    }
    project.plugins.withId("com.android.application") {
        val android = project.extensions.getByName("android")
        try {
            val setNamespace = android.javaClass.getMethod("setNamespace", String::class.java)
            val getNamespace = android.javaClass.getMethod("getNamespace")
            if (getNamespace.invoke(android) == null) {
                setNamespace.invoke(android, project.group.toString())
            }
        } catch (e: Exception) {
        }
    }
}
