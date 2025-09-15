package com.sboyx.demonativecr.data.source.ndk

object CalculatorJNI {
    init {
        System.loadLibrary("demonativecr")
    }

    external fun calculateResult(value1: Double,value2: Double,operator: Char) : String
}