package com.clipkit.data.remote.dto

import kotlinx.serialization.Serializable


@Serializable
data class SocialVideoDto(
    val duration: String?=null,
    val medias: List<MediaDto>?=null,
    val sid: String?=null,
    val source: String?=null,
    val thumbnail: String?=null,
    val title: String?=null,
    val url: String?=null
)
