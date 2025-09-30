package com.clipkit.data.mapper

import com.clipkit.data.remote.dto.SocialVideoDto
import com.clipkit.domain.model.MediaQuality
import com.clipkit.domain.model.Video

object SocialVideoMapper {

    private fun generateRandomTitle(): String =
        "Video_${(10000..99999).random()}.mp4"

    private fun makeQuality(
        title: String,
        name: String?,
        url: String?,
        size: String?
    ) = MediaQuality(
        videoTitle = title,
        qualityName = name ?: "Unknown",
        qualityUrl = url ?: "",
        qualitySize = size ?: "Unknown"
    )

    fun SocialVideoDto.toVideoEntity(): Video {
        val videoTitle = generateRandomTitle()
        val qualities = medias
            ?.filterNot { media ->
                media.quality?.contains("audio", true) == true ||
                        media.url?.contains("audio", true) == true
            }
            ?.map { media ->
                makeQuality(
                    videoTitle,
                    media.quality,
                    media.url,
                    media.formattedSize
                )
            } ?: emptyList()

        return Video(
            title = videoTitle,
            quality = qualities,
            thumbnailUrl = thumbnail.orEmpty()
        )
    }
}
