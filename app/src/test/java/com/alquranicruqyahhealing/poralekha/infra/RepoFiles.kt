package com.alquranicruqyahhealing.poralekha.infra

import java.io.File

/** Finds files of the repository from a unit test, whatever directory Gradle runs the test in. */
internal object RepoFiles {
    val root: File by lazy {
        generateSequence(File("").absoluteFile) { it.parentFile }
            .firstOrNull { File(it, "settings.gradle.kts").isFile }
            ?: error("settings.gradle.kts not found above ${File("").absolutePath}")
    }

    fun file(path: String): File = File(root, path).also { check(it.isFile) { "missing file: $path" } }

    fun text(path: String): String = file(path).readText(Charsets.UTF_8)

    fun res(path: String): File = file("app/src/main/res/$path")
}
