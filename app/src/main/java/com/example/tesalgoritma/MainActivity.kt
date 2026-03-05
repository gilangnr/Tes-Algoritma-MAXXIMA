package com.example.tesalgoritma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Algoritma App",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Soal1Section()
        HorizontalDivider()
        Soal3Section()
    }
}

@Composable
fun Soal1Section() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var error  by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Soal 1 – Pembalik String (Rekursif)", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)

        OutlinedTextField(
            value = input,
            onValueChange = { input = it; result = ""; error = "" },
            label = { Text("Masukkan string") },
            placeholder = { Text("Contoh: INDONESIA") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        )

        Button(
            onClick = {
                if (input.isBlank()) {
                    error = "Input tidak boleh kosong"
                    result = ""
                } else {
                    result = reverseStringRecursive(input.trim())
                    error = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Balik String")
        }

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        if (result.isNotEmpty()) {
            Text("Input  : ${input.trim()}")
            Text("Output : $result", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun Soal3Section() {
    var input   by remember { mutableStateOf("") }
    var pilihan by remember { mutableStateOf("A") }
    var result  by remember { mutableStateOf("") }
    var error   by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Soal 3 – Cari Angka Terbesar / Terkecil", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)

        OutlinedTextField(
            value = input,
            onValueChange = { input = it; result = ""; error = "" },
            label = { Text("Masukkan angka (pisah koma)") },
            placeholder = { Text("Contoh: 1, 3, 2, 9, 5") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("A" to "Terbesar", "B" to "Terkecil").forEach { (key, label) ->
                FilterChip(
                    selected = pilihan == key,
                    onClick = { pilihan = key; result = "" },
                    label = { Text("[$key] $label") }
                )
            }
        }

        Button(
            onClick = {
                error = ""
                result = ""
                try {
                    val nums = input.trim().split(",").map { it.trim().toInt() }
                    if (nums.isEmpty()) {
                        error = "Input tidak boleh kosong"
                    } else {
                        val nilai = if (pilihan == "A") findMaxManual(nums) else findMinManual(nums)
                        result = nilai.toString()
                    }
                } catch (e: NumberFormatException) {
                    error = "Format tidak valid. Gunakan angka dipisah koma.\nContoh: 1, 3, 2, 9, 5"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cari ${if (pilihan == "A") "Terbesar" else "Terkecil"}")
        }

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        if (result.isNotEmpty()) {
            Text("Input  : ${input.trim()}")
            Text("Pilihan: [${pilihan}] ${if (pilihan == "A") "Angka Terbesar" else "Angka Terkecil"}")
            Text("Output : $result", fontWeight = FontWeight.Bold)
        }
    }
}