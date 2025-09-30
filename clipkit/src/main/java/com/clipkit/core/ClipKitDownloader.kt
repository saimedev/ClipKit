package com.clipkit.core

import com.clipkit.core.network.ApiResponse
import com.clipkit.data.datasource.remote.service.SocialMediaApiService
import com.clipkit.data.datasource.remote.service.SocialVideoApiService
import com.clipkit.data.repository.impl.SocialMediaRepositoryImpl
import com.clipkit.data.repository.impl.SocialVideoRepositoryImpl
import com.clipkit.domain.model.Video
import com.clipkit.domain.usecase.DownloadVideoUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ClipKitDownloader {

    private val socialMediaApiService by lazy { SocialMediaApiService() }
    private val socialVideoApiService by lazy { SocialVideoApiService() }
    
    private val socialMediaRepository by lazy { 
        SocialMediaRepositoryImpl(socialMediaApiService) 
    }
    private val socialVideoRepository by lazy { 
        SocialVideoRepositoryImpl(socialVideoApiService) 
    }
    
    private val primaryDownloadUseCase by lazy { 
        DownloadVideoUseCase(socialVideoRepository) 
    }
    private val fallbackDownloadUseCase by lazy { 
        DownloadVideoUseCase(socialMediaRepository) 
    }

    suspend fun downloadVideo(url: String): ApiResponse<Video> {
        return if (ClipKitConfig.isParallelDownloadingAllowed()) {
            downloadWithFallback(url)
        } else {
            primaryDownloadUseCase(url)
        }
    }
    
    private suspend fun downloadWithFallback(url: String): ApiResponse<Video> {
        return withContext(Dispatchers.IO) {
            // Try primary downloader
            val response1 = primaryDownloadUseCase(url)
            if (response1 is ApiResponse.Success && !response1.data?.quality.isNullOrEmpty()) {
                return@withContext response1
            }

            // Fallback to secondary downloader if primary fails or has no quality
            val response2 = fallbackDownloadUseCase(url)
            if (response2 is ApiResponse.Success && !response2.data?.quality.isNullOrEmpty()) {
                return@withContext response2
            }

            // Both failed
            ApiResponse.Failure("Failed to download video")
        }
    }
}