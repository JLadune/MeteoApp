package com.example.meteoapp

//Uniquement pour stocker des données d'où data
data class Weather(
    val city : String,
    val temperature: Int,
    val condition: String
)

fun getWeather(city:String): Weather{
    val condition = listOf("Sunny", "Rainy", "Cloudy", "Snowy").random()

    val temperature = when(condition){
        "Snowy" -> (-10..0).random()
        "Rainy" -> (1..35).random()
        else -> (-30..35).random()
    }
    return Weather(
        city = city,
        temperature = temperature,
        condition = condition
    )
}
