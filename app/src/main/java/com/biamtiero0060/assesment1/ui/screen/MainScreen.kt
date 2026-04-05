package com.biamtiero0060.assesment1.ui.screen

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.biamtiero0060.assesment1.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {

    var harga by rememberSaveable() { mutableStateOf("") }
    var jumlah by rememberSaveable { mutableStateOf("") }
    var total by rememberSaveable { mutableStateOf(0.0) }

    var hargaError by rememberSaveable { mutableStateOf(false) }
    var jumlahError by rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shopping Calculator") },
                actions = {
                    IconButton(onClick = {
                        navController.navigate("about")
                    }) {
                        Icon(Icons.Default.Info, contentDescription = "About")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.shopping),
                contentDescription = "Shopping Image",
                modifier = Modifier.fillMaxWidth()
            )
            Text(stringResource(R.string.intro))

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
                },
                modifier = Modifier.fillMaxWidth()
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
                },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    hargaError = harga.isBlank() || harga.toDoubleOrNull() == null || harga.toDouble() <= 0
                    jumlahError = jumlah.isBlank() || jumlah.toDoubleOrNull() == null || jumlah.toDouble() <= 0

                    if (!hargaError && !jumlahError) {
                        val h = harga.toDouble()
                        val j = jumlah.toDouble()
                        total = h * j
                    } else {
                        total = 0.0
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Hitung")
            }

            Text(
                text = "Total: Rp $total",
                style = MaterialTheme.typography.headlineSmall
            )

            Button(
                onClick = {
                    harga = ""
                    jumlah = ""
                    total = 0.0
                    hargaError = false
                    jumlahError = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reset")
            }

            Button(
                onClick = {
                    val hasilText = "Total belanja saya: Rp $total"

                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, hasilText)
                    }

                    context.startActivity(Intent.createChooser(intent, "Share via"))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Share")
            }

        }
    }
}