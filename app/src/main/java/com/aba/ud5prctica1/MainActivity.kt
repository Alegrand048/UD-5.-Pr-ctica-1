package com.aba.ud5prctica1

import android.os.Bundle
import androidx.compose.animation.animateColorAsState
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aba.ud5prctica1.ui.theme.UD5Práctica1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UD5Práctica1Theme {
                SensorsHomeScreen()
            }
        }
    }
}

@Composable
fun SensorsHomeScreen() {
    var lux by remember { mutableStateOf(0f) }
    val backgroundColor by animateColorAsState(
        targetValue = backgroundColorForLux(lux),
        label = "luxBackground"
    )
    val contentColor = if (backgroundColor.isLight()) Color.Black else Color.White

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor,
        contentColor = contentColor
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            contentColor = contentColor
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Pantalla de sensores",
                    style = MaterialTheme.typography.headlineMedium
                )

                LightSensorCard(
                    modifier = Modifier.fillMaxWidth(),
                    onLuxChanged = { lux = it }
                )

                AccelerometerCard(
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SensorsHomePreview() {
    UD5Práctica1Theme {
        SensorsHomeScreen()
    }
}

private fun backgroundColorForLux(lux: Float): Color = when {
    lux < 10f -> Color(0xFF0E1A2C)
    lux < 100f -> Color(0xFF26415F)
    lux < 500f -> Color(0xFF3F6B8A)
    else -> Color(0xFFF2F6FF)
}

private fun Color.isLight(): Boolean = this.luminance() > 0.4f