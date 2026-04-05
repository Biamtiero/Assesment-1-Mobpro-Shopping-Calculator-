package com.biamtiero0060.assesment1.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen() {

    var harga by remember { mutableStateOf("") }
    var jumlah by remember { mutableStateOf("") }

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
    }
}