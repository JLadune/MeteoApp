package com.example.meteoapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

//pour faire fonctionner le by sur un mutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background

@OptIn(ExperimentalMaterial3Api::class) //pour menuAnchor(), c'est une API expérimentale et j'accepte de l'utiliser
@Composable
fun WeatherScreen() {

    var selectedCity by remember { mutableStateOf("Paris") } //Si selectedCity change, l'écran change
    var expanded by remember { mutableStateOf(false) } //état de la liste déroulante (ouverte ou fermée )
    val cities = listOf("Paris", "Londres", "New York", "Tokyo")
    val weatherCache = remember { mutableMapOf<String, Weather>() }
    var weather by remember { mutableStateOf(
        weatherCache.getOrPut(selectedCity) {
            getWeather(selectedCity)
        }
    ) }
    val backgroundImage = when (selectedCity) {
        "Paris" -> R.drawable.paris
        "Londres" -> R.drawable.londres
        "New York" -> R.drawable.newyork
        "Tokyo" -> R.drawable.tokyo
        else -> R.drawable.paris
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = backgroundImage),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(50.dp))

            ExposedDropdownMenuBox(
                expanded = expanded, //notre booleen qui gère la fermeture/ouverture
                onExpandedChange = { expanded = !expanded} //inverse l'état lore d'un clique
            ){
                //Prend un TextField
                OutlinedTextField(
                    value = selectedCity,
                    onValueChange = {}, //
                    readOnly = true, //pour juste cliquer la ville
                    label = {"Choisir un ville"},
                    modifier = Modifier.menuAnchor(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ){
                    cities.forEach { city ->
                        DropdownMenuItem(
                            text = { Text(city) },
                            onClick = {
                                selectedCity = city
                                weather = weatherCache.getOrPut(city) {
                                    getWeather(city)
                                } //Si la ville existe déjà, reprends les infos sinon les crée
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(150.dp))

            val emoji = when (weather.condition){
                "Sunny" -> "☀️"
                "Rainy" -> "🌧️"
                "Snowy" -> "❄️"
                else -> "🌤️"
            }

            Text(
                text = emoji,
                fontSize = 64.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = selectedCity,
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${weather.temperature}°C",
                color = Color.White,
                style = MaterialTheme.typography.displayMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${weather.condition}°C",
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}