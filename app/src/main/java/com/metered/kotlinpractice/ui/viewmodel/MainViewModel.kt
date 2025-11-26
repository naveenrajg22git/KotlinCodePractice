package com.metered.kotlinpractice.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    var textFieldState = MutableLiveData("")
    fun onTextChanged(newValue : String){
        textFieldState.value = newValue
    }
}