package com.metered.kotlinpractice.ui.Bank.model

data class BankUiState(
    val loading: Boolean = false,
    val data: BankDetails? = null,
    val error: String? = null
)