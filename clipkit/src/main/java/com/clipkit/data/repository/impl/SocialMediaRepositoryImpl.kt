package com.clipkit.data.repository.impl

import android.util.Log
import com.clipkit.core.network.ApiResponse
import com.clipkit.data.remote.dto.SocialMediaRequestDto
import com.clipkit.data.datasource.remote.service.SocialMediaApiService
import com.clipkit.data.mapper.SocialMediaMapper.toVideoEntity
import com.clipkit.domain.model.Video
import com.clipkit.domain.repository.VideoDownloadRepository

class SocialMediaRepositoryImpl(
    private val apiService: SocialMediaApiService
) : VideoDownloadRepository {
    
    override suspend fun downloadVideo(url: String): ApiResponse<Video> {
        val platform = getPlatformFromUrl(url)
        val request = SocialMediaRequestDto(platform = platform, url = url)
        
        val response = apiService.downloadVideo(request)
        Log.d("SocialMediaRepository", "downloadVideo: ${response.data}")
        
        return when (response) {
            is ApiResponse.Failure -> ApiResponse.Failure(response.error)
            is ApiResponse.Idle -> ApiResponse.Idle()
            is ApiResponse.Loading -> ApiResponse.Loading()
            is ApiResponse.Success -> {
                val videoEntity = response.data!!.toVideoEntity()
                ApiResponse.Success(videoEntity)
            }
        }
    }
    
    private fun getPlatformFromUrl(url: String): String {
        return when {
            "instagram.com" in url -> "instagram"
            "facebook.com" in url -> "facebook"
            "linkedin.com" in url -> "linkedin"
            "twitter.com" in url -> "twitter"
            "pinterest.com" in url -> "pinterest"
            "tiktok.com" in url -> "tiktok"
            "snapchat.com" in url -> "snapchat"
            "threads.net" in url -> "threads"
            else -> "unknown"
        }
    }
}
