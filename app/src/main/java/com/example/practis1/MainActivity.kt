package com.example.practis1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber = findViewById<EditText>(R.id.etNumber)
        val etPercent = findViewById<EditText>(R.id.etPercent)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val numberText = etNumber.text.toString().trim().replace(',', '.')
            val percentText = etPercent.text.toString().trim().replace(',', '.')

            val number = numberText.toDoubleOrNull()
            val percent = percentText.toDoubleOrNull()

            if (number == null || percent == null) {
                tvResult.text = "Введіть коректні число та відсоток"
                return@setOnClickListener
            }

            // Формула: результат = число * відсоток / 100
            val result = number * percent / 100.0
            val formattedResult = String.format(Locale.US, "%.4f", result)
                .trimEnd('0')
                .trimEnd('.')

            tvResult.text = "Результат: $formattedResult"
        }
    }
}