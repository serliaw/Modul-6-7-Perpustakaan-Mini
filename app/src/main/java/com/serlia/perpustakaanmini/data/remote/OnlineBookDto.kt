package com.serlia.perpustakaanmini.data.remote

import com.google.gson.annotations.SerializedName

data class OnlineSearchResponse(
    val docs: List<OnlineBookDto>? = null
)

data class OnlineBookDto(
    val key: String? = null,
    val title: String? = null,
    @SerializedName("author_name")
    val authorNames: List<String>? = null,
    @SerializedName("first_publish_year")
    val firstPublishYear: Int? = null,
    @SerializedName("cover_i")
    val coverId: Long? = null
)
