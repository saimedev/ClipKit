package com.clipkit.data.datasource.remote.service

import com.clipkit.core.network.ApiResponse
import com.clipkit.core.network.HttpClient
import com.clipkit.core.network.HttpRequestType
import com.clipkit.data.remote.dto.SocialMediaDto
import com.clipkit.data.remote.dto.SocialMediaRequestDto

class SocialMediaApiService {
    
    suspend fun downloadVideo(request: SocialMediaRequestDto): ApiResponse<SocialMediaDto> {
        val baseUrl = "https://fsmvid.com/api/proxy"
        val headers = mapOf(
            "Content-Type" to "application/json",
            "Accept" to "*/*",
            "Origin" to "https://fsmvid.com",
            "User-Agent" to "Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0.0.0 Mobile Safari/537.36",
            "Referer" to "https://fsmvid.com"
        )

        return HttpClient.makeNetworkRequest<SocialMediaDto>(
            url = baseUrl, 
            headers = headers, 
            requestType = HttpRequestType.Post(body = request)
        )
    }
}
