package com.example.personalfinancemanager

class FinanceManager {
    fun calculateRemaining(model: FinanceModel): Int {
        return model.salary - (model.rent + model.food)
    }

    fun calculateSavings(model: FinanceModel, percent: Int): Double {
        return model.salary * percent / 100.0
    }
}