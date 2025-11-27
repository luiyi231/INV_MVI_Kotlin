package com.example.mvi.counter

sealed interface CounterIntent {
    object Increment : CounterIntent
    object Decrement : CounterIntent
    object Reset : CounterIntent
}