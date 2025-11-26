package com.metered.kotlinpractice.ui.Bank.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.metered.kotlinpractice.ui.Bank.model.BankUiState
import com.metered.kotlinpractice.ui.Bank.Repository.BankRepository
import com.metered.kotlinpractice.ui.Bank.model.BankDetails
import com.metered.kotlinpractice.ui.Bank.model.Stations
import com.metered.kotlinpractice.utils.callback.CallbackClass
import com.metered.kotlinpractice.utils.callback.RxBus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


/*class BankViewModel(private val repo: BankRepository) : ViewModel() {
    private val _state = MutableStateFlow(BankUiState(loading = true))
    val state = _state.asStateFlow()

    init { load() }

    private fun load() {
        viewModelScope.launch {
            try {
                _state.value = BankUiState(loading = true)
                val res = repo.getBankDetails()
                _state.value = BankUiState(data = res)
            } catch (e: Exception) {
                _state.value = BankUiState(error = e.message)
            }

            try {
                val response = repo.getBankDetails()
                *//*if (response.isSuccessful) {
                    val details = response.body()
                    _state.value = state.copy(bankDetails = details)
                } else {
                    Log.e("API", "Error: ${response.code()}")
                }*//*
            } catch (e: Exception) {
                Log.e("API", "Exception: ${e.message}")
            }
        }
    }
}*/

class BankViewModel(private val repo: BankRepository) : ViewModel() {

    private val _state = MutableStateFlow(BankUiState(loading = true))
    val state = _state.asStateFlow()

    init { load() }

/*
    private fun load() {
        viewModelScope.launch {
            try {
                _state.value = BankUiState(loading = true)
                val res = repo.getBankDetails()

                if (res != null) {
                    _state.value = BankUiState(data = res)
//                    RxBus.publish(CallbackClass(res))
                } else {
                    _state.value = BankUiState(error = "Failed to load data")
                }
            } catch (e: Exception) {
                Log.e("API", "Exception: ${e.message}", e)
                _state.value = BankUiState(error = e.message)
            }
        }
    }
*/

    private fun load() {
        viewModelScope.launch {
            _state.value = BankUiState(loading = true)

            try {
                val response = repo.getBankDetails()

                // ✅ Limit data to 10 items
                val limitedStations = response!!.data?.stations?.take(10) ?: emptyList()

                // ✅ Create updated data model with trimmed list
                val updatedResponse = response.copy(
                    data = response.data?.copy(
                        stations = limitedStations as ArrayList<Stations>
                    )
                )

                _state.value = BankUiState(data = updatedResponse)

            } catch (e: Exception) {
                _state.value = BankUiState(error = e.localizedMessage ?: "Unknown error")
                e.printStackTrace()
            }
        }
    }

}
//java.lang.NumberFormatException: For input string: "5303.06_"