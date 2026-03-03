package lab.phatdev.skibidi

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        var showWarning by remember { mutableStateOf(false) }
        var text by remember { mutableStateOf("") }
        var percent by remember { mutableStateOf("") }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TextField(
                value = text,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                onValueChange = { newText ->
                    val filteredValue = newText.filter { it.isDigit() || it == '.' }
                    text = filteredValue
                },
                label = { Text("Enter Money") }
            )

            TextField(
                value = percent,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                onValueChange = { newText ->
                    val filteredValue = newText.filter { it.isDigit() }
                    percent = "${filteredValue}${if(!filteredValue.isEmpty()) '%' else ""}"
                },
                label = { Text("Enter Percent For Tips") }
            )

            Button(
                onClick = {
                    if(text.isEmpty()) {
                        showWarning = true
                    } else {
                        showContent = true
                        showWarning = false
                    }
                }
            ) {
                Text("Get tips")
            }

            AnimatedVisibility(visible = showWarning) {
                Text("Warning! Please fill the text fields and try again")
            }

            AnimatedVisibility(visible = showContent && !text.isEmpty()) {
                val moneyValue = text.toDouble()
                var tips = 0.0
                if(!percent.isEmpty()) {
                    val percentValue = percent.slice(0..percent.length-2).toDouble()
                    tips = (moneyValue * percentValue) / 100
                }

                val rounded = (kotlin.math.round((moneyValue + tips) * 100) / 100).toString()
                val parts = rounded.split(".")

                Text(
                    "${parts.get(0)}.${parts.get(1)}$",
                    modifier = Modifier.padding(16.dp)
                )
            }


        }
    }
}
