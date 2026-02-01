package com.projectx.data.mapper


import com.projectx.data.dto.ItemDto
import com.projectx.domain.model.Item

fun ItemDto.toDomain(): Item {
    return Item(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        haslike = haslike,
        publishDate = publishDate
    )
}

