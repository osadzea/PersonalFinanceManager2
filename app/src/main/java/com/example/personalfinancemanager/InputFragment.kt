package com.example.personalfinancemanager

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
class InputFragment : Fragment (R.layout.ao_fragment_input) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val salary = view.findViewById<EditText>(R.id.ao_edit_salary)
        val rent = view.findViewById<EditText>(R.id.ao_edit_rent)
        val food = view.findViewById<EditText>(R.id.ao_edit_food)
        val button = view.findViewById<Button>(R.id.ao_btn_calculate)

        button.setOnClickListener {

            val bundle = Bundle()
            bundle.putInt("salary", salary.text.toString().toInt())
            bundle.putInt("rent", rent.text.toString().toInt())
            bundle.putInt("food", food.text.toString().toInt())

            parentFragmentManager.setFragmentResult("financeKey", bundle)

            parentFragmentManager.beginTransaction()
                .replace(R.id.ao_fragment_container, ResultFragment())
                .addToBackStack(null)
                .commit()
        }


    }

}