package com.droid.dolphy

/**
 * No-root build: root access is permanently disabled.
 * No `su` process is ever started. Signatures are kept so callers still compile.
 */
object RootUtils {
    fun isRooted(): Boolean = false

    fun executeRootCommand(command: String): Pair<Int, String> =
        Pair(-1, "Root support is removed in this build")
}
