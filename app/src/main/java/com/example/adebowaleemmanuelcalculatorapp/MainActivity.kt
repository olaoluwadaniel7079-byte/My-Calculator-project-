package com.example.adebowaleemmanuelcalculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import net.objecthunter.exp4j.ExpressionBuilder
import java.lang.Exception

class MainActivity : AppCompatActivity() {

    private lateinit var tvFormula: TextView
    private lateinit var tvDisplay: TextView
    private var isNewOp = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvFormula = findViewById(R.id.tvFormula)
        tvDisplay = findViewById(R.id.tvDisplay)

        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDot, R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
            R.id.btnMod, R.id.btnPower, R.id.btnSin, R.id.btnCos, R.id.btnTan,
            R.id.btnLog, R.id.btnSqrt, R.id.btnOpenBrack, R.id.btnCloseBrack, R.id.btnPi
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener { onButtonClick(it as Button) }
        }

        findViewById<Button>(R.id.btnAC).setOnClickListener {
            tvDisplay.text = "0"
            tvFormula.text = ""
            isNewOp = true
        }

        findViewById<Button>(R.id.btnC).setOnClickListener {
            val text = tvDisplay.text.toString()
            if (text.isNotEmpty() && text != "0") {
                tvDisplay.text = if (text.length == 1) "0" else text.substring(0, text.length - 1)
            }
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            onEqual()
        }
    }

    private fun onButtonClick(button: Button) {
        val btnText = button.text.toString()
        var currentText = tvDisplay.text.toString()

        if (isNewOp) {
            if (btnText in listOf("+", "×", "÷", "−", "%", "^")) {
                isNewOp = false
            } else {
                currentText = ""
                isNewOp = false
            }
        }

        if (currentText == "0" && btnText !in listOf(".", "+", "×", "÷", "−", "%", "^")) {
            currentText = ""
        }

        val textToAppend = when (btnText) {
            "sin" -> "sin("
            "cos" -> "cos("
            "tan" -> "tan("
            "log" -> "log10("
            "√" -> "sqrt("
            else -> btnText
        }

        tvDisplay.text = currentText + textToAppend
    }

    private fun onEqual() {
        val displayStr = tvDisplay.text.toString()
        val expressionStr = displayStr
            .replace("×", "*")
            .replace("÷", "/")
            .replace("−", "-")
            .replace("π", "pi")
        
        if (expressionStr.isEmpty() || expressionStr == "Error") return

        try {
            val expression = ExpressionBuilder(expressionStr).build()
            val result = expression.evaluate()
            tvFormula.text = displayStr
            tvDisplay.text = if (result % 1 == 0.0) result.toLong().toString() else result.toString()
            isNewOp = true
        } catch (e: Exception) {
            tvDisplay.text = "Error"
            isNewOp = true
        }
    }
}
