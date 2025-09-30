package com.clipkit.data.repository.impl

import android.util.Log
import com.clipkit.core.network.ApiResponse
import com.clipkit.data.datasource.remote.service.SocialVideoApiService
import com.clipkit.data.mapper.SocialVideoMapper.toVideoEntity
import com.clipkit.domain.model.Video
import com.clipkit.domain.repository.VideoDownloadRepository

class SocialVideoRepositoryImpl(
    private val apiService: SocialVideoApiService
) : VideoDownloadRepository {
    
    override suspend fun downloadVideo(url: String): ApiResponse<Video> {
        val response = apiService.downloadVideo(url)
        Log.d("SocialVideoRepository", "downloadVideo: ${response.data}")
        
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
}
