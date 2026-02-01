package com.projectx.domain.model

data class Item(
    val id : Int,
    val title: String,
    val text: String,
    val price: Float,
    val rate: Float,
    val startDate: Long,
    val haslike: Boolean,
    val publishDate: Long


)
