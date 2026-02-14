package com.polet.calculadorapolet


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    // Variables para la lógica
    var display by remember { mutableStateOf("0") }
    var primerNumero by remember { mutableDoubleStateOf(0.0) }
    var operacion by remember { mutableStateOf("") }
    var nuevaOperacion by remember { mutableStateOf(true) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Pantalla de resultados (Texto Morado)
        Text(
            text = display,
            fontSize = 56.sp,
            color = Color(0xFF6200EE), // Morado
            modifier = Modifier.fillMaxWidth().weight(1f).padding(vertical = 32.dp),
            textAlign = TextAlign.End
        )

        // Botones organizados en filas
        val rows = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("C", "0", "=", "+")
        )

        rows.forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { symbol ->
                    CalculatorButton(symbol) {
                        when {
                            // Lógica para números
                            symbol.all { it.isDigit() } -> {
                                if (nuevaOperacion) {
                                    display = symbol
                                    nuevaOperacion = false
                                } else {
                                    display = if (display == "0") symbol else display + symbol
                                }
                            }
                            // Limpiar pantalla
                            symbol == "C" -> {
                                display = "0"
                                primerNumero = 0.0
                                operacion = ""
                                nuevaOperacion = true
                            }
                            // Operaciones
                            symbol in listOf("+", "-", "*", "/") -> {
                                primerNumero = display.toDoubleOrNull() ?: 0.0
                                operacion = symbol
                                nuevaOperacion = true
                            }
                            // Resultado
                            symbol == "=" -> {
                                val segundoNumero = display.toDoubleOrNull() ?: 0.0
                                val resultado = when (operacion) {
                                    "+" -> primerNumero + segundoNumero
                                    "-" -> primerNumero - segundoNumero
                                    "*" -> primerNumero * segundoNumero
                                    "/" -> if (segundoNumero != 0.0) primerNumero / segundoNumero else "Error"
                                    else -> segundoNumero
                                }
                                display = resultado.toString().removeSuffix(".0")
                                nuevaOperacion = true // El resultado puede ser inicio de otra operación
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.CalculatorButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.weight(1f).aspectRatio(1f),
        // Colores: Fondo Morado, Texto Blanco
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF6200EE),
            contentColor = Color.White
        )
    ) {
        Text(text, fontSize = 24.sp)
    }
}