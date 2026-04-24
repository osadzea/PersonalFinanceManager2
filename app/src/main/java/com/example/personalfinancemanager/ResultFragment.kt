package com.example.personalfinancemanager
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
class ResultFragment :Fragment(R.layout.ao_fragment_result) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val resultText = view.findViewById<TextView>(R.id.ao_txt_result)
        val identityText = view.findViewById<TextView>(R.id.ao_txt_identity)

        parentFragmentManager.setFragmentResultListener("financeKey", this) { _, bundle ->

            val salary = bundle.getInt("salary")
            val rent = bundle.getInt("rent")
            val food = bundle.getInt("food")

            val model = FinanceModel(salary, rent, food)
            val manager = FinanceManager()

            val remaining = manager.calculateRemaining(model)

            //ოსაძე 08/08/05
            val savingsPercent = 13

            val savings = manager.calculateSavings(model, savingsPercent)
            resultText.text = "Remaining: $remaining \nSavings: $savings"

            if (salary < rent + food) {
                resultText.setTextColor(Color.RED)
            } else {
                resultText.setTextColor(Color.GREEN)
            }

            identityText.text = "Ana Osadze 2005"

        }
    }
}