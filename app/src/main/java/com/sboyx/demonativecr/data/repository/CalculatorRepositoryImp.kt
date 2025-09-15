package com.sboyx.demonativecr.data.repository

import com.sboyx.demonativecr.data.source.ndk.NdkSource
import com.sboyx.demonativecr.domain.model.CalculationResult
import com.sboyx.demonativecr.domain.repository.CalculatorRepository

class CalculatorRepositoryImp(
    private val ndkSource: NdkSource
) : CalculatorRepository {
    override fun calculateResult(
        value1: Double,
        value2: Double,
        operator: Char
    ): CalculationResult {
        val result = ndkSource.calculateResult(value1,value2,operator)
        val resultNumber = result.toDoubleOrNull()
        return if (resultNumber != null) {
            CalculationResult(resultNumber.toString())
        } else {
            CalculationResult(result)
        }
    }
}