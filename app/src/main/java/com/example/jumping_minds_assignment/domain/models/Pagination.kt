package com.example.jumping_minds_assignment.domain.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Pagination(
    val current_page: Int?,
    val has_next_page: Boolean?,
    val last_visible_page: Int?
)