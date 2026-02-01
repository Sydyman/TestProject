package com.projectx.domain.repository

import java.util.concurrent.Flow
import com.projectx.domain.model.Item

interface ProductRepository {
    fun getProducts(): Flow<List<Item>>
}