package com.example.tugas2_pamterapan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
//import androidx.privacysandbox.tools.core.generator.build
import com.example.tugas2_pamterapan.ui.theme.Tugas2_PAMTerapanTheme
import net.objecthunter.exp4j.ExpressionBuilder


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tugas2_PAMTerapanTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Calculator()
                }
            }
        }
    }
}

@Composable
fun Calculator() {
    // Variabel state untuk menyimpan kondisi kalkulator
    var expression by remember { mutableStateOf("") } // Untuk menyimpan ekspresi yang diketik
    var result by remember { mutableStateOf("0") } // Untuk menyimpan hasil
    var isResultDisplayed by remember { mutableStateOf(false) } // Untuk menandai apakah hasil sudah ditampilkan

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        // Teks untuk ekspresi sebelumnya (lebih kecil)
        if (isResultDisplayed) {
            Text(
                text = expression,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                softWrap = false,
                textAlign = androidx.compose.ui.text.style.TextAlign.End
            )
        }

        // Layar utama kalkulator untuk hasil atau ekspresi saat ini
        Text(
            text = if (isResultDisplayed) formatResult(result.toDoubleOrNull()) else expression.ifEmpty { "0" },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            fontSize = if (isResultDisplayed) 48.sp else 60.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            softWrap = false,
            style = MaterialTheme.typography.displayMedium,
            textAlign = androidx.compose.ui.text.style.TextAlign.End
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Tombol-tombol kalkulator
        Column {
            // Baris 1: C, /, *, -
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                CalculatorButton("=") {
                    val finalResult = evaluateExpression(expression) // Ini yang menyebabkan error
                    if (finalResult != null) {
                        result = finalResult.toString()
                        isResultDisplayed = true
                        // Pertimbangkan: apakah `expression` harus tetap menunjukkan ekspresi lama,
                        // atau haruskah di-clear atau di-set ke hasil untuk operasi berikutnya?
                        // Jika Anda ingin melanjutkan perhitungan dari hasil,
                        // expression = result // Ini bisa jadi opsi
                    } else {
                        result = "Error"
                        isResultDisplayed = true
                    }
                }
                CalculatorButton("C") {
                    expression = ""
                    result = "0"
                    isResultDisplayed = false
                }
                CalculatorButton("/") {
                    expression += it
                    isResultDisplayed = false
                }
                CalculatorButton("*") {
                    expression += it
                    isResultDisplayed = false
                }
                CalculatorButton("-") {
                    expression += it
                    isResultDisplayed = false
                }
            }
            // Baris 2: 7, 8, 9
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                CalculatorButton("7") { expression += it; isResultDisplayed = false }
                CalculatorButton("8") { expression += it; isResultDisplayed = false }
                CalculatorButton("9") { expression += it; isResultDisplayed = false }
                CalculatorButton("+") {
                    expression += it
                    isResultDisplayed = false
                }
            }

            // Baris 3: 4, 5, 6
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                CalculatorButton("4") { expression += it; isResultDisplayed = false }
                CalculatorButton("5") { expression += it; isResultDisplayed = false }
                CalculatorButton("6") { expression += it; isResultDisplayed = false }
                CalculatorButton("=") {
                    val finalResult = evaluateExpression(expression)
                    if (finalResult != null) {
                        result = finalResult.toString()
                        isResultDisplayed = true
                    } else {
                        // Handle error case (e.g., invalid expression)
                        result = "Error"
                        isResultDisplayed = true
                    }
                }
            }

            // Baris 4: 1, 2, 3, 0
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                CalculatorButton("1") { expression += it; isResultDisplayed = false }
                CalculatorButton("2") { expression += it; isResultDisplayed = false }
                CalculatorButton("3") { expression += it; isResultDisplayed = false }
                CalculatorButton("0") { expression += it; isResultDisplayed = false }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    onClick: (String) -> Unit
) {
    OutlinedButton(
        onClick = { onClick(text) },
        modifier = Modifier
            .size(80.dp)
            .padding(4.dp)
    ) {
        Text(text = text, fontSize = 24.sp)
    }
}

// Fungsi untuk mengevaluasi ekspresi matematika (misal: "5+10")
private fun evaluateExpression(expression: String): Double? {
    return try {
        // Pastikan ekspresi aman untuk dievaluasi
        // Anda mungkin perlu validasi atau sanitasi input di sini
        if (expression.isBlank()) return null // Atau 0.0 tergantung kebutuhan

        val expr = ExpressionBuilder(expression).build()
        expr.evaluate()
    } catch (e: Exception) {
        // Log error untuk debugging                android.util.Log.e("Calculator", "Error evaluating expression: $expression", e)
        null // Kembalikan null jika ada error
    }
}

        private fun formatResult(result: Double?): String {
    if (result == null) return "Error"
    return if (result % 1 == 0.0) {
        result.toInt().toString()
    } else {
        result.toString()
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    Tugas2_PAMTerapanTheme {
        Calculator()
    }
}