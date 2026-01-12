package com.thebookofcode.www.medimartassessment.logic.viewmodel

import androidx.lifecycle.ViewModel
import com.thebookofcode.www.medimartassessment.logic.state.MainIntent
import com.thebookofcode.www.medimartassessment.logic.state.MainState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state.asStateFlow()

    fun process(intent: MainIntent) {
        when (intent) {
            is MainIntent.Navigate -> {
                _state.update {
                    it.copy(selectedRoute = intent.route)
                }
            }

            is MainIntent.AddToCart -> {
                _state.update { it.copy(currentCart = it.currentCart + intent.cartItem) }
            }
            is MainIntent.RemoveFromCart -> {
                _state.update { it.copy(currentCart = it.currentCart - intent.cartItem) }
            }

            is MainIntent.SelectDosage -> {
                _state.update { it.copy(currentDosage = intent.dosage) }
            }
            is MainIntent.SelectPurchaseOption -> {
                _state.update { it.copy(currentPurchaseOption = intent.purchaseOption) }
            }
        }
    }
}
