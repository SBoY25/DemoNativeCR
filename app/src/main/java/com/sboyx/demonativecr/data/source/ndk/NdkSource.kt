package com.sboyx.demonativecr.data.source.ndk

interface NdkSource {
    fun calculateResult(value1: Double,value2: Double,operator: Char) : String {
        return CalculatorJNI.calculateResult(value1,value2,operator)
    }

}