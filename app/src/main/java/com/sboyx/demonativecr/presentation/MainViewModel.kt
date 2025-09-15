package com.sboyx.demonativecr.presentation

import androidx.lifecycle.ViewModel
import com.sboyx.demonativecr.data.repository.CalculatorRepositoryImp
import com.sboyx.demonativecr.data.source.ndk.NdkSourceImpl
import com.sboyx.demonativecr.domain.repository.CalculatorRepository
import com.sboyx.demonativecr.domain.use_cases.CalculateResultUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


data class MainState(
    val result : String = ""
)

sealed class MainEvent {
    data class OnNumClicked(val number : String) : MainEvent()
    data class OnOperatorClicked(val operator : String) : MainEvent()
    data object OnBackClicked : MainEvent()
    data object OnClearClicked : MainEvent()
    data object OnEqualsClicked : MainEvent()
}

class MainViewModel : ViewModel() {

    val calculateResultUseCase = CalculateResultUseCase(
        CalculatorRepositoryImp(
            NdkSourceImpl()
        )
    )
    private val _mainState = MutableStateFlow(MainState())
    val mainState : StateFlow<MainState> = _mainState

    fun onEvent(mainEvent: MainEvent) {
        when(mainEvent) {
            MainEvent.OnBackClicked -> _mainState.update {
                it.copy(
                    result = it.result.dropLast(1)
                )
            }
            MainEvent.OnClearClicked -> _mainState.update {
                it.copy(
                    result = ""
                )
            }
            MainEvent.OnEqualsClicked -> {
                val existingValue = mainState.value.result

                val result = existingValue.split("+","-","*","/").map { it.toDouble() }
                val operator = existingValue.filter { it == '+' || it == '-' || it == '*' || it == '/' }

                if (result.size < 2) return

                val calculationResult = calculateResultUseCase(
                    result[0],
                    result[1],
                    operator[0]
                )

                _mainState.update {
                    it.copy(
                        result = calculationResult.result
                    )
                }
            }
            is MainEvent.OnNumClicked -> {
                val existingValue = mainState.value.result

                _mainState.update {
                    it.copy(
                        result = existingValue + mainEvent.number
                    )
                }
            }
            is MainEvent.OnOperatorClicked -> {
                val existingValue = mainState.value.result

                _mainState.update {
                    it.copy(
                        result = existingValue + mainEvent.operator
                    )
                }
            }
        }
    }
}