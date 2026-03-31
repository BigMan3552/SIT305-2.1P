package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                ConverterApp()
            }
        }
    }
}

@Composable
fun ConverterApp() {

    var conversionType by remember { mutableStateOf("Currency") }
    var fromUnit by remember { mutableStateOf("USD") }
    var toUnit by remember { mutableStateOf("AUD") }
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    val conversionTypes = listOf("Currency", "Fuel & Distance", "Temperature")

    val units = when (conversionType) {
        "Currency" -> listOf("USD", "AUD", "EUR", "JPY", "GBP")
        "Fuel & Distance" -> listOf(
            "MPG", "KM per Liter",
            "Gallons", "Liters",
            "Nautical Miles", "Kilometers"
        )
        else -> listOf("Celsius", "Fahrenheit", "Kelvin")
    }

    Column(modifier = Modifier.padding(16.dp)) {

        // Conversion Type Dropdown
        DropdownMenuBox("Type", conversionTypes, conversionType) {
            conversionType = it
            fromUnit = units.first()
            toUnit = units.last()
        }

        Spacer(modifier = Modifier.height(8.dp))

        // From Unit
        DropdownMenuBox("From", units, fromUnit) {
            fromUnit = it
        }

        Spacer(modifier = Modifier.height(8.dp))

        // To Unit
        DropdownMenuBox("To", units, toUnit) {
            toUnit = it
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Input
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter value") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Button
        Button(onClick = {
            val value = input.toDoubleOrNull()
            if (value == null) {
                result = "Invalid input!"
            } else {
                val converted = convert(conversionType, fromUnit, toUnit, value)
                result = "Result: ${"%.2f".format(converted)} $toUnit"
            }
        }) {
            Text("Convert")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = result)
    }
}

@Composable
fun DropdownMenuBox(
    label: String,
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(text = label)
        Box {
            Button(onClick = { expanded = true }) {
                Text(selected)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            onSelected(it)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

fun convert(
    conversionType: String,
    fromUnit: String,
    toUnit: String,
    inputValue: Double
): Double {

    if (fromUnit == toUnit) return inputValue

    when (conversionType) {

        "Currency" -> {
            var valueInUSD = 0.0

            when (fromUnit) {
                "USD" -> valueInUSD = inputValue
                "AUD" -> valueInUSD = inputValue / 1.55
                "EUR" -> valueInUSD = inputValue / 0.92
                "JPY" -> valueInUSD = inputValue / 148.50
                "GBP" -> valueInUSD = inputValue / 0.78
            }

            return when (toUnit) {
                "USD" -> valueInUSD
                "AUD" -> valueInUSD * 1.55
                "EUR" -> valueInUSD * 0.92
                "JPY" -> valueInUSD * 148.50
                "GBP" -> valueInUSD * 0.78
                else -> inputValue
            }
        }

        "Fuel & Distance" -> {

            if (fromUnit == "MPG" && toUnit == "KM per Liter")
                return inputValue * 0.425
            if (fromUnit == "KM per Liter" && toUnit == "MPG")
                return inputValue / 0.425

            if (fromUnit == "Gallons" && toUnit == "Liters")
                return inputValue * 3.785
            if (fromUnit == "Liters" && toUnit == "Gallons")
                return inputValue / 3.785

            if (fromUnit == "Nautical Miles" && toUnit == "Kilometers")
                return inputValue * 1.852
            if (fromUnit == "Kilometers" && toUnit == "Nautical Miles")
                return inputValue / 1.852
        }

        "Temperature" -> {
            when (fromUnit) {
                "Celsius" -> {
                    if (toUnit == "Fahrenheit") return (inputValue * 9 / 5) + 32
                    if (toUnit == "Kelvin") return inputValue + 273.15
                }
                "Fahrenheit" -> {
                    if (toUnit == "Celsius") return (inputValue - 32) * 5 / 9
                    if (toUnit == "Kelvin") return (inputValue - 32) * 5 / 9 + 273.15
                }
                "Kelvin" -> {
                    if (toUnit == "Celsius") return inputValue - 273.15
                    if (toUnit == "Fahrenheit")
                        return (inputValue - 273.15) * 9 / 5 + 32
                }
            }
        }
    }

    return inputValue
}