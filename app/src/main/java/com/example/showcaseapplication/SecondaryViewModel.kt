package com.example.showcaseapplication

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SecondaryViewModel @Inject constructor(
    private val repository: CounterRepository
) : ViewModel() {

    fun getCounterValue() = repository.getCounterValue()
    fun increaseCounter() = repository.increaseCounter()
}