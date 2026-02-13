package com.example.unitconverter

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.unitconverter.ui.theme.UnitConverterTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    UnitConverter(innerPadding)
                }
            }
        }
    }
}
@Composable
fun UnitConverter(innerPadding: PaddingValues){
    var inputValue by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("") }
    var inputUnit by remember { mutableStateOf("Select") }
    var outputUnit by remember { mutableStateOf("Select") }
    var iExpanded by remember { mutableStateOf(false) }
    var oExpanded by remember { mutableStateOf(false) }
    val conversionFactor = remember { mutableStateOf(1.00) }
    val oconversionFactor = remember { mutableStateOf(1.00) }

    fun convertUnits(){
        if(inputUnit != outputUnit && inputUnit != "Select" && outputUnit != "Select"){
            val inPutValueDouble = inputValue.toDoubleOrNull() ?: 0.0
            val result = (inPutValueDouble * conversionFactor.value * 100.0 / oconversionFactor.value).roundToInt() / 100.0
            outputValue = result.toString()
        } else {
            if(inputValue.isEmpty()){
                outputValue = outputUnit
            } else {
                outputValue = inputValue}
            }

    }
    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize(),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Unit converter", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))
        //Enter value
        OutlinedTextField(value = inputValue, onValueChange = {
            inputValue = it
            convertUnits()
            if(inputValue.isEmpty()){
                if(outputUnit != "Select"){
                    outputValue = outputUnit
                }
            }
        }, label = {Text("Enter Value")})
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            // First dropdown
            Box(){
                Button(onClick = {iExpanded = true}) {
                    Text(inputUnit)
                    Icon(Icons.Default.ArrowDropDown, "Arrow Down")
                }
                DropdownMenu(expanded = iExpanded, onDismissRequest = {iExpanded = false}) {
                    Spacer(modifier = Modifier.height(5.dp))
                    DropdownMenuItem(
                        text = { Text("Select")},
                        onClick = {
                            inputUnit = "Select"
                            iExpanded = false
                        })

                    DropdownMenuItem(
                        text = { Text("Centimeters")},
                        onClick = {
                            inputUnit = "Centimeters"
                            iExpanded = false
                            conversionFactor.value = 0.01
                            convertUnits()
                        })
                    DropdownMenuItem(
                        text = { Text("Meters")},
                        onClick = {
                            inputUnit = "Meters"
                            iExpanded = false
                            conversionFactor.value = 1.0
                            convertUnits()
                        })

                    DropdownMenuItem(
                        text = { Text("Feet")},
                        onClick = {
                            inputUnit = "Feets"
                            iExpanded = false
                            conversionFactor.value = 0.3048
                            convertUnits()
                        })

                    DropdownMenuItem(
                        text = { Text("Milimeters")},
                        onClick = {
                            inputUnit = "Milimeters"
                            iExpanded = false
                            conversionFactor.value = 0.001
                            convertUnits()
                        })
                    }
                }

            Spacer(modifier = Modifier.width(10.dp))
            //second dropdown
            Box(){
                Button(onClick = {oExpanded = true}) {
                    Text(outputUnit)
                    Icon(Icons.Default.ArrowDropDown, "Arrow Down")
                }
                DropdownMenu(expanded = oExpanded, onDismissRequest = {oExpanded = false}) {
                    Spacer(modifier = Modifier.height(5.dp))
                    DropdownMenuItem(
                        text = { Text("Select")},
                        onClick = {
                            outputUnit = "Select"
                            oExpanded = false
                        })

                    DropdownMenuItem(
                        text = { Text("Centimeters")},
                        onClick = {
                            outputUnit = "Centimeters"
                            oExpanded = false
                            oconversionFactor.value = 0.01
                            convertUnits()
                        })
                    DropdownMenuItem(
                        text = { Text("Meters")},
                        onClick = {
                            outputUnit = "Meters"
                            oExpanded = false
                            oconversionFactor.value = 1.00
                            convertUnits()
                        })

                    DropdownMenuItem(
                        text = { Text("Feet")},
                        onClick = {
                            outputUnit = "Feets"
                            oExpanded = false
                            oconversionFactor.value = 0.3048
                            convertUnits()
                        })

                    DropdownMenuItem(
                        text = { Text("Milimeters")},
                        onClick = {
                            outputUnit = "Milimeters"
                            oExpanded = false
                            oconversionFactor.value = 0.001
                            convertUnits()
                        })
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("$outputValue", style = MaterialTheme.typography.headlineMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun UnitConverterPreview(){
    UnitConverter(innerPadding = PaddingValues())
}
