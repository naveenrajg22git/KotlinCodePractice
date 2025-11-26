package com.metered.kotlinpractice.ui.Bank.Repository

import android.util.Log
import com.metered.kotlinpractice.api.ApiServiceInterface
import com.metered.kotlinpractice.ui.Bank.model.BankDetails
import com.metered.kotlinpractice.ui.Bank.model.BankUiState


/*class BankRepository(private val api: ApiServiceInterface) {
    suspend fun getBankDetails(): BankDetails = api.getBankDetails()

}*/

class BankRepository(private val api: ApiServiceInterface) {

    suspend fun getBankDetails(): BankDetails? {
        val response = api.getBankDetails()
        return if (response.isSuccessful) {
            response.body()
        } else {
            Log.e("API", "Error: ${response.code()} ${response.message()}")
            null
        }
    }
}
