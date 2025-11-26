package com.metered.kotlinpractice.ui.dialog

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue


object DialogManager {
    var showExitDialog by mutableStateOf(false)
    var onConfirm: (() -> Unit)? = null
    var onDismiss: (() -> Unit)? = null

    fun showExitDialog(
        onConfirm: () -> Unit,
        onDismiss: () -> Unit = {}
    ) {
        this.onConfirm = onConfirm
        this.onDismiss = onDismiss
        showExitDialog = true
    }

    fun hideDialog() {
        showExitDialog = false
    }
}