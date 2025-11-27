package com.example.mvi.counter

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CounterViewModel : ViewModel() {

    private val _state = MutableStateFlow(CounterState())
    val state: StateFlow<CounterState> = _state.asStateFlow()

    fun handleIntent(intent: CounterIntent) {
        when (intent) {
            CounterIntent.Increment -> {
                _state.value = _state.value.copy(count = _state.value.count + 1)
            }
            CounterIntent.Decrement -> {
                _state.value = _state.value.copy(count = _state.value.count - 1)
            }
            CounterIntent.Reset -> {
                _state.value = CounterState()
            }
        }
    }
}