package com.projectx.data.di

import com.projectx.domain.repository.ProductRepository
import com.projectx.data.network.ApiService
import com.projectx.data.network.RetrofitProvider
import com.projectx.data.repository.ProductRepositoryImpl
import org.koin.dsl.module

val dataModule = module {

    single {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    single<ApiService> { get<Retrofit>().create(ApiService::class.java) }



    single<ProductRepository> { ProductRepositoryImpl(get()) }

}