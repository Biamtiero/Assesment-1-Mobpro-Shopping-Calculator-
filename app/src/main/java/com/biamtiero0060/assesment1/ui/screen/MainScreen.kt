package com.biamtiero0060.assesment1.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button

@Composable
fun MainScreen() {

    var harga by remember { mutableStateOf("") }
    var jumlah by remember { mutableStateOf("") }
    var total by remember { mutableStateOf(0.0) }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Shopping Calculator")
        Text("Masukkan data belanja")

        OutlinedTextField(
            value = harga,
            onValueChange = { harga = it },
            label = { Text("Harga Barang") }
        )

        OutlinedTextField(
            value = jumlah,
            onValueChange = { jumlah = it },
            label = { Text("Jumlah Barang") }
        )
        Button(onClick = {
            val h = harga.toDoubleOrNull() ?: 0.0
            val j = jumlah.toDoubleOrNull() ?: 0.0
            total = h * j
        }) {
            Text("Hitung")
        }
        Text("Total: Rp $total")
    }
}