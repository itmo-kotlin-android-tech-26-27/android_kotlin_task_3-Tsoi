package com.example.task_3.ui

enum class ScreenStatus { LOADING, READY, ERROR, NOT_FOUND }

internal fun loadScreen(
    onError: (Exception) -> Unit,
    block: () -> Unit,
) {
    try {
        block()
    } catch (error: IllegalArgumentException) {
        onError(error)
    }
}
