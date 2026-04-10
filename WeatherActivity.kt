package com.example.cse225

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

class WeatherActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WeatherApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherApp() {

    var weatherList by remember { mutableStateOf(listOf<String>()) }

    // SIDE EFFECT (data loading)
    LaunchedEffect(Unit) {
        delay(1000)
        weatherList = listOf(
            "Delhi - 35°C",
            "Mumbai - 32°C",
            "Kolkata - 33°C",
            "Chennai - 36°C",
            "Bangalore - 28°C",
            "Hyderabad - 31°C",
            "Pune - 30°C",
            "Jaipur - 34°C",
            "Lucknow - 33°C",
            "Patna - 34°C"
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weather App") }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(weatherList) { city ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Text(
                        text = city,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}