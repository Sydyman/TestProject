package com.projectx.data.network

import com.projectx.data.dto.ItemDto
import com.projectx.data.dto.ProductResponseDto
import retrofit2.http.GET

interface ApiService {

    @GET("uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun getProducts(): ProductResponseDto
}

