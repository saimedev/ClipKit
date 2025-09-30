package com.clipkit.domain.model


data class Video(
    val title: String = "",
    val thumbnailUrl: String = "",
    val quality: List<MediaQuality>,
)
