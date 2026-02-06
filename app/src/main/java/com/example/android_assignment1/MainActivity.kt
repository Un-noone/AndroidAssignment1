package com.example.android_assignment1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var calculator: Calculator
    private lateinit var tvResult: TextView
    private lateinit var tvHistory: TextView
    private lateinit var btnMode: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        calculator = Calculator()
        initViews()
        setupListeners()
    }

    private fun initViews() {
        tvResult = findViewById(R.id.tvResult)
        tvHistory = findViewById(R.id.tvHistory)
        btnMode = findViewById(R.id.btnMode)
    }

    private fun setupListeners() {
        // Digit buttons
        findViewById<Button>(R.id.btn0).setOnClickListener { onDigitClick("0") }
        findViewById<Button>(R.id.btn1).setOnClickListener { onDigitClick("1") }
        findViewById<Button>(R.id.btn2).setOnClickListener { onDigitClick("2") }
        findViewById<Button>(R.id.btn3).setOnClickListener { onDigitClick("3") }
        findViewById<Button>(R.id.btn4).setOnClickListener { onDigitClick("4") }
        findViewById<Button>(R.id.btn5).setOnClickListener { onDigitClick("5") }
        findViewById<Button>(R.id.btn6).setOnClickListener { onDigitClick("6") }
        findViewById<Button>(R.id.btn7).setOnClickListener { onDigitClick("7") }
        findViewById<Button>(R.id.btn8).setOnClickListener { onDigitClick("8") }
        findViewById<Button>(R.id.btn9).setOnClickListener { onDigitClick("9") }

        // Operator buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("*") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("/") }

        // Equals button
        findViewById<Button>(R.id.btnEquals).setOnClickListener { onEqualsClick() }

        // Clear button
        findViewById<Button>(R.id.btnClear).setOnClickListener { onClearClick() }

        // Mode toggle button
        btnMode.setOnClickListener { onModeClick() }
    }

    private fun onDigitClick(digit: String) {
        calculator.push(digit)
        updateDisplay()
    }

    private fun onOperatorClick(operator: String) {
        calculator.push(operator)
        updateDisplay()
    }

    private fun onEqualsClick() {
        if (calculator.hasElements()) {
            val expression = calculator.getExpression()
            val result = calculator.calculate()

            if (calculator.isAdvanceMode()) {
                calculator.addToHistory(expression, result)
                tvHistory.text = calculator.getHistory()
            }

            tvResult.text = "$expression = $result"
            calculator.clear()
        }
    }

    private fun onClearClick() {
        calculator.clear()
        tvResult.text = ""
    }

    private fun onModeClick() {
        if (calculator.isAdvanceMode()) {
            calculator.setAdvanceMode(false)
            btnMode.text = "ADVANCE - WITH HISTORY"
            tvHistory.visibility = View.GONE
            calculator.clearHistory()
        } else {
            calculator.setAdvanceMode(true)
            btnMode.text = "STANDARD - NO HISTORY"
            tvHistory.visibility = View.VISIBLE
        }
    }

    private fun updateDisplay() {
        tvResult.text = calculator.getExpression()
    }
}
