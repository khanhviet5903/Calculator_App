package com.example.calculator_app

import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import android.os.Bundle
import androidx.compose.runtime.*
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorAppScreen()
            }
        }
    }

@Composable
fun CalculatorAppScreen(){
    val context = LocalContext.current
    var input by remember { mutableStateOf("") }
    var options = listOf(
        "Flächen in Fußballfelder",
        "Alter in Minuten",
        "Geld in Zeit zur Veranschaulichung von großen Beträgen"
    ) // Liste der Auswahlmöglichkeiten
    var selectedOption by remember { mutableStateOf(options[0]) } // Ausgewählte Option, Startwert ist 1st.Option (index 0)
    var expanded by remember { mutableStateOf(false) } // Dropdown-Menu öffnen/schließen
    var result by remember { mutableStateOf("") } // Ergebnis speichern
    Column(modifier = Modifier.padding(25.dp)){ //Vertikale Anordnung mit Abstand zum Rand
        OutlinedTextField(
            value = input,
            onValueChange = {
                input = it
            },
            label = { Text("Eingabe") },
            modifier = Modifier.fillMaxWidth() 
        // Textbox anzeigen und Eingabe einnehmen
        )
        Spacer(modifier = Modifier.height(25.dp)) // Abstand nach unten
        Row{
            Button(onClick = {
                val value = input.toDoubleOrNull() // Eingabe in Zahl wandeln
                result = if(value==null){
                    if(input.isBlank()) ""
                    else "Bitte eine valide Zahl eingeben"
                } else {
                    when(selectedOption){
                       "Flächen in Fußballfelder" -> {
                           val fields = value /7140 // Ein Fußballfeld ist 7140 m^2 groß
                           "%.2f Fußballfelder".format(fields)
                       }
                        "Alter in Minuten" -> {
                            val minutes = value * 525600 // Ein Jahr ist 525600 Minuten
                            "%.0f Minuten".format(minutes)
                        }
                        "Geld in Zeit zur Veranschaulichung von großen Beträgen" -> {
                            val hourlyRate = 12.0 // Ein Stundensatz von 12 Euro pro Stunde
                            val hours = value / hourlyRate // Anzahl der Arbeitsstunden
                            "%.2f Stunden(at %.2f $/h)".format(hours, hourlyRate)
                        }
                        else -> ""
                    }
                }
                Toast.makeText(context,"Danke für die Eingabe.",
                    Toast.LENGTH_SHORT).show()
            }) {
                Text("Berechnen")
            }
            Spacer(modifier = Modifier.width(10.dp)) // Abstand nach rechts
            Box { // Hält Drop down Menu
                Button(onClick= { expanded = true}) {
                    Text(selectedOption) // Zeigt die aktuell gewählte Option
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {expanded = false}
                ) {
                    options.forEach { option ->
                        DropdownMenuItem(
                            text={Text(option)},
                            onClick = {
                                selectedOption = option // setz die Auswahl
                                expanded = false // schließt das Menu
                            }
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(27.dp)) // Abstand nach unten
        Text("Result: $result", style = MaterialTheme.typography.bodyLarge) // Zeigt das Ergebnis an
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewCalculationsAppScreen() {
    MaterialTheme {
        CalculatorAppScreen()
    }
}