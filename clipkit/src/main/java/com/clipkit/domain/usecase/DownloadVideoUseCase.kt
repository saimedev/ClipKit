package com.clipkit.domain.usecase

import com.clipkit.core.network.ApiResponse
import com.clipkit.domain.model.Video
import com.clipkit.domain.repository.VideoDownloadRepository

class DownloadVideoUseCase(
    private val repository: VideoDownloadRepository
) {
    suspend operator fun invoke(url: String): ApiResponse<Video> {
        return repository.downloadVideo(url)
    }
}
