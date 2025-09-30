package com.clipkit.domain.repository

import com.clipkit.domain.model.Video
import com.clipkit.core.network.ApiResponse

interface VideoDownloadRepository {
    suspend fun downloadVideo(url: String): ApiResponse<Video>
}