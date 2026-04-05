package com.biamtiero0060.assesment1.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.content.Intent
import androidx.compose.ui.platform.LocalContext

@Composable
fun MainScreen() {
    val context = LocalContext.current

    var harga by remember { mutableStateOf("") }
    var jumlah by remember { mutableStateOf("") }
    var total by remember { mutableDoubleStateOf(0.0) }

    var hargaError by remember { mutableStateOf(false) }
    var jumlahError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Shopping Calculator")
        Text("Masukkan data belanja")

        OutlinedTextField(
            value = harga,
            onValueChange = {
                harga = it
                hargaError = false
            },
            label = { Text("Harga Barang") },
            isError = hargaError,
            supportingText = {
                if (hargaError) Text("Input tidak valid")
            }
        )

        OutlinedTextField(
            value = jumlah,
            onValueChange = {
                jumlah = it
                jumlahError = false
            },
            label = { Text("Jumlah Barang") },
            isError = jumlahError,
            supportingText = {
                if (jumlahError) Text("Input tidak valid")
            }
        )

        Button(onClick = {

            hargaError = harga.isBlank() || harga.toDoubleOrNull() == null || harga.toDouble() <= 0
            jumlahError = jumlah.isBlank() || jumlah.toDoubleOrNull() == null || jumlah.toDouble() <= 0

            if (!hargaError && !jumlahError) {
                val h = harga.toDouble()
                val j = jumlah.toDouble()
                total = h * j
            } else {
                total = 0.0
            }

        }) {
            Text("Hitung")
        }

        Button(onClick = {
            val hasilText = "Total belanja saya: Rp $total"

            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, hasilText)
            }

            context.startActivity(Intent.createChooser(intent, "Share via"))
        }) {
            Text("Share")
        }

        Button(onClick = {
            harga = ""
            jumlah = ""
            total = 0.0
            hargaError = false
            jumlahError = false
        }) {
            Text("Reset")
        }

        Text("Total: Rp $total")
    }
}