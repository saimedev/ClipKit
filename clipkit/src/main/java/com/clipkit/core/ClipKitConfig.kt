package com.clipkit.core

object ClipKitConfig {
    private var parallelDownloadingAllowed = true


    fun enableParallelDownloading(check: Boolean = true) {
        parallelDownloadingAllowed = check
    }

    fun isParallelDownloadingAllowed(): Boolean {
        return parallelDownloadingAllowed
    }
}
