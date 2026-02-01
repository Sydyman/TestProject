package com.projectx.domain.usecase

import com.projectx.domain.model.Item
import com.projectx.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<List<Item>> {
        return repository.getProducts()
    }
}
