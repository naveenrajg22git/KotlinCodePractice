package com.metered.kotlinpractice.ui.Bank.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.metered.kotlinpractice.api.ApiServiceInterface
import com.metered.kotlinpractice.ui.Bank.Repository.BankRepository
import com.metered.kotlinpractice.ui.Bank.viewmodel.BankViewModel

@Suppress("UNCHECKED_CAST")
class BankViewModelFactory(private val token: String) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val api = ApiServiceInterface.getRetrofitDriver(token)
        return BankViewModel(BankRepository(api)) as T
    }
}
