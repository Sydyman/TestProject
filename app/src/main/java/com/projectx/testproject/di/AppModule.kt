package com.projectx.testproject.di



import com.projectx.testproject.viewmodel.ProductViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    viewModel { ProductViewModel(get()) }

}
