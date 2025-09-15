package com.sboyx.demonativecr.domain.repository

import com.sboyx.demonativecr.domain.model.CalculationResult


interface CalculatorRepository {
    fun calculateResult(
        value1: Double,
        value2: Double,
        operator : Char
    ) : CalculationResult
}