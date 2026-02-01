package com.projectx.data.repository


import com.projectx.data.mapper.toDomain
import com.projectx.data.network.ApiService
import com.projectx.domain.model.Item
import com.projectx.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ProductRepositoryImpl(
    private val api: ApiService
) : ProductRepository {

    override fun getProducts(): Flow<List<Item>> = flow {
        try {
            val response = api.getProducts()
            emit(response.courses.map { it.toDomain() })
        } catch (e: Exception) {
            throw e
        }
    }


}


