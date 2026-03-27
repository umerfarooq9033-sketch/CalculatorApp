package com.example.calculatorapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var editText: EditText
    lateinit var resultText: TextView

    var firstValue = 0.0
    var currentOperation = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // EditText & Result
        editText = findViewById(R.id.editText2)
        resultText = findViewById(R.id.resultText)

        // Number buttons
        val numButtons = listOf(
            R.id.zero, R.id.num1, R.id.num2, R.id.num3,
            R.id.num4, R.id.num5, R.id.num6,
            R.id.num7, R.id.num8, R.id.num9
        )

        for (id in numButtons) {
            findViewById<Button>(id).setOnClickListener {
                val button = it as Button
                editText.setText(editText.text.toString() + button.text)
            }
        }

        // Dot button
        findViewById<Button>(R.id.dot).setOnClickListener {
            if (!editText.text.toString().contains(".")) {
                editText.setText(editText.text.toString() + ".")
            }
        }

        // Operations
        findViewById<Button>(R.id.add).setOnClickListener { setOperation("+") }
        findViewById<Button>(R.id.sub).setOnClickListener { setOperation("-") }
        findViewById<Button>(R.id.mul).setOnClickListener { setOperation("*") }
        findViewById<Button>(R.id.div).setOnClickListener { setOperation("/") }

        // Clear
        findViewById<Button>(R.id.clear_text).setOnClickListener {
            editText.setText("")
            resultText.text = "0"
            firstValue = 0.0
            currentOperation = ""
        }

        // Submit (=)
        findViewById<Button>(R.id.submit).setOnClickListener {
            calculateResult()
        }
    }

    private fun setOperation(op: String) {
        if (editText.text.isNotEmpty()) {
            firstValue = editText.text.toString().toDouble()
            currentOperation = op
            editText.setText("")
        }
    }

    private fun calculateResult() {
        if (editText.text.isEmpty()) return

        val secondValue = editText.text.toString().toDouble()
        val result = when (currentOperation) {
            "+" -> firstValue + secondValue
            "-" -> firstValue - secondValue
            "*" -> firstValue * secondValue
            "/" -> if (secondValue != 0.0) firstValue / secondValue else 0.0
            else -> 0.0
        }

        resultText.text = result.toString()
    }
}
