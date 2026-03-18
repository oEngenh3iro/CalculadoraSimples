package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFDCDCDC)
                ) {
                    CalculatorScreen()
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen() {
    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf<Double?>(null) }
    var operator by remember { mutableStateOf<String?>(null) }
    var waitingNewNumber by remember { mutableStateOf(false) }

    fun formatResult(value: Double): String {
        return if (value % 1.0 == 0.0) value.toInt().toString() else value.toString()
    }

    fun onNumberClick(number: String) {
        display = if (display == "0" || waitingNewNumber) {
            waitingNewNumber = false
            number
        } else {
            display + number
        }
    }

    fun onOperatorClick(op: String) {
        firstNumber = display.toDoubleOrNull()
        operator = op
        waitingNewNumber = true
    }

    fun onClearClick() {
        display = "0"
        firstNumber = null
        operator = null
        waitingNewNumber = false
    }

    fun onEqualClick() {
        val secondNumber = display.toDoubleOrNull()
        val first = firstNumber
        val op = operator

        if (first != null && secondNumber != null && op != null) {
            val result = when (op) {
                "+" -> first + secondNumber
                "-" -> first - secondNumber
                "*" -> first * secondNumber
                "/" -> {
                    if (secondNumber == 0.0) {
                        display = "Erro"
                        firstNumber = null
                        operator = null
                        waitingNewNumber = true
                        return
                    }
                    first / secondNumber
                }
                else -> secondNumber
            }

            display = formatResult(result)
            firstNumber = null
            operator = null
            waitingNewNumber = true
        }
    }

    val buttonColor = Color(0xFF5E79B9)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDCDCDC))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {
        Spacer(modifier = Modifier.height(80.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .background(Color.Black, RoundedCornerShape(4.dp))
                .padding(10.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            Text(
                text = display,
                color = Color.White,
                fontSize = 30.sp,
                textAlign = TextAlign.End
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalcButton("7", buttonColor, Modifier.weight(1f)) { onNumberClick("7") }
                CalcButton("8", buttonColor, Modifier.weight(1f)) { onNumberClick("8") }
                CalcButton("9", buttonColor, Modifier.weight(1f)) { onNumberClick("9") }
                CalcButton("/", buttonColor, Modifier.weight(1f)) { onOperatorClick("/") }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalcButton("4", buttonColor, Modifier.weight(1f)) { onNumberClick("4") }
                CalcButton("5", buttonColor, Modifier.weight(1f)) { onNumberClick("5") }
                CalcButton("6", buttonColor, Modifier.weight(1f)) { onNumberClick("6") }
                CalcButton("*", buttonColor, Modifier.weight(1f)) { onOperatorClick("*") }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalcButton("1", buttonColor, Modifier.weight(1f)) { onNumberClick("1") }
                CalcButton("2", buttonColor, Modifier.weight(1f)) { onNumberClick("2") }
                CalcButton("3", buttonColor, Modifier.weight(1f)) { onNumberClick("3") }
                CalcButton("-", buttonColor, Modifier.weight(1f)) { onOperatorClick("-") }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalcButton("0", buttonColor, Modifier.weight(1f)) { onNumberClick("0") }
                CalcButton("C", buttonColor, Modifier.weight(1f)) { onClearClick() }
                CalcButton("=", buttonColor, Modifier.weight(1f)) { onEqualClick() }
                CalcButton("+", buttonColor, Modifier.weight(1f)) { onOperatorClick("+") }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun CalcButton(
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(66.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = Color.White
        )
    ) {
        Text(
            text = text,
            fontSize = 20.sp
        )
    }
}