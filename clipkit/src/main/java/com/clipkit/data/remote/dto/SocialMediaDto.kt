package com.clipkit.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SocialMediaDto(
    val url: String,
    val source: String,
    val author: String,
    val title: String,
    val thumbnail: String,
    val duration: Int,
    @SerialName("medias") val mediaList: List<MediaItemDto>,
    val type: String,
    val error: Boolean,
)

@Serializable
data class MediaItemDto(
    val url: String,
    val quality: String,
    val bitrate: Int,
    val extension: String,
    val type: String
)

@Serializable
data class SocialMediaRequestDto(
    val platform: String,
    val url: String
)
