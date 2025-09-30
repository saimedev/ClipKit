package com.clipkit.data.mapper

import com.clipkit.data.remote.dto.SocialMediaDto
import com.clipkit.domain.model.MediaQuality
import com.clipkit.domain.model.Video

object SocialMediaMapper {
    
    fun SocialMediaDto.toVideoEntity(): Video {
        val videoTitle = title.ifEmpty { "Video_${System.currentTimeMillis()}" }

        val qualities = mediaList
            .filterNot { media ->
                media.quality.contains("audio", ignoreCase = true) ||
                        media.url.contains("audio", ignoreCase = true)
            }
            .map { media ->
                MediaQuality(
                    videoTitle = videoTitle,
                    qualityName = media.quality,
                    qualityUrl = media.url,
                    qualitySize = "" // you can calculate size if available
                )
            }

        return Video(
            title = videoTitle,
            thumbnailUrl = thumbnail,
            quality = qualities
        )
    }
}
