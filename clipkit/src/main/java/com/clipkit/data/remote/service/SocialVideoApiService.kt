package com.clipkit.data.datasource.remote.service

import com.clipkit.core.network.ApiResponse
import com.clipkit.core.network.HttpClient
import com.clipkit.data.remote.dto.SocialVideoDto

class SocialVideoApiService {
    
    suspend fun downloadVideo(url: String): ApiResponse<SocialVideoDto> {
        val baseUrl = "https://getindevice.com/wp-json/aio-dl/video-data/"
        val headers = mapOf(
            "content-type" to " application/json",
            "Referer" to " https://getindevice.com/",
            "User-Agent" to "Mozilla/5.0"
        )
        val formData = mapOf(
            "url" to url
        )
        
        return HttpClient.makeNetworkRequestXXForm<SocialVideoDto>(
            url = baseUrl, 
            headers = headers, 
            formData = formData
        )
    }
}
