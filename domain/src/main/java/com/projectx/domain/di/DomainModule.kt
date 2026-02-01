package com.projectx.domain.di

val domainModule = module {

    factory { GetProductsUseCase(get()) }

}