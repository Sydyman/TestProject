package com.projectx.data.dto

data class ItemDto(
    val id : Int,
    val title: String,
    val text: String,
    val price: Float,
    val rate: Float,
    val startDate: Long,
    val haslike: Boolean,
    val publishDate: Long

)
