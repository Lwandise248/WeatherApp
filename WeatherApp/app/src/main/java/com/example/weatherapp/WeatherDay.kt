package com.example.weatherapp

data class WeatherDay(
    //Store the name of the day (e.g Monday,Tuesday,-sunday)
    val dayName: String
)
//Store minimum temperature
val minTemperature : Int = 0,

//Store our maximum temp
var maxTemperature : Int = 0,

//Store our weather Condition (e.g sunny, rainy)
var weatherCondition: String = ""

//Tracks whether the user has entered data for this day
var dataCaptured: Boolean =  false