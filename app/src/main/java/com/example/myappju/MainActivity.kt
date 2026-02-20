package com.example.myappju

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myappju.ui.theme.MyappJUTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun MiPresentacion(modifier: Modifier = Modifier) {
    card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        elevation =
            CardDefaults.cardElevation(defaultElevation = 8.dp)
    )
    Column(
        modifier = modifier.padding(130.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val imagen = painterResource(id = R.drawable.mambo)

        Image(
            painter = imagen,
            contentDescription = "4hoka",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text( text = "Jesús Urbiñez",  fontWeight = FontWeight.Bold,
            fontSize = 20.sp)

    }
}

fun card(
    modifier: Modifier,
    elevation: CardElevation
) {
}
