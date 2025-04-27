package com.example.showcaseapplication

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

// TODO: usuń @Inject constructor
class CounterRepository @Inject constructor() {
    private var counter: MutableStateFlow<Int> = MutableStateFlow(0)
    fun getCounterValue(): Flow<Int> = counter

    fun increaseCounter() {
        counter.update { it+1 }
    }
}