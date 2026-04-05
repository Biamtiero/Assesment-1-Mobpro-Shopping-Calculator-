package com.biamtiero0060.assesment1.ui.screen

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.biamtiero0060.assesment1.R
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {

    var harga by rememberSaveable { mutableStateOf("") }
    var jumlah by rememberSaveable { mutableStateOf("") }
    var total by rememberSaveable { mutableDoubleStateOf(0.0) }

    var hargaError by rememberSaveable { mutableStateOf(false) }
    var jumlahError by rememberSaveable { mutableStateOf(false) }

    var pakaiDiskon by rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current

    val formattedTotal = NumberFormat
        .getCurrencyInstance(Locale("id", "ID"))
        .format(total)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.title)) },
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
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )

            Text(stringResource(R.string.intro))

            OutlinedTextField(
                value = harga,
                onValueChange = {
                    harga = it
                    hargaError = false
                },
                label = { Text(stringResource(R.string.harga)) },
                isError = hargaError,
                supportingText = {
                    if (hargaError) Text(stringResource(R.string.error_input))
                },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = jumlah,
                onValueChange = {
                    jumlah = it
                    jumlahError = false
                },
                label = { Text(stringResource(R.string.jumlah)) },
                isError = jumlahError,
                supportingText = {
                    if (jumlahError) Text(stringResource(R.string.error_input))
                },
                modifier = Modifier.fillMaxWidth()
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = pakaiDiskon,
                    onCheckedChange = { pakaiDiskon = it }
                )
                Text(stringResource(R.string.diskon))
            }

            Button(
                onClick = {
                    hargaError = harga.isBlank() || harga.toDoubleOrNull() == null || harga.toDouble() <= 0
                    jumlahError = jumlah.isBlank() || jumlah.toDoubleOrNull() == null || jumlah.toDouble() <= 0

                    if (!hargaError && !jumlahError) {
                        val h = harga.toDouble()
                        val j = jumlah.toDouble()
                        total = h * j

                        if (pakaiDiskon) {
                            total *= 0.9
                        }
                    } else {
                        total = 0.0
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.hitung))
            }

            Text(
                text = "Total: $formattedTotal",
                style = MaterialTheme.typography.headlineSmall
            )

            Button(
                onClick = {
                    harga = ""
                    jumlah = ""
                    total = 0.0
                    hargaError = false
                    jumlahError = false
                    pakaiDiskon = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.reset))
            }

            Button(
                onClick = {
                    val hasilText = "Total belanja saya: $formattedTotal"

                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, hasilText)
                    }

                    context.startActivity(Intent.createChooser(intent, "Share via"))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.share))
            }
        }
    }
}