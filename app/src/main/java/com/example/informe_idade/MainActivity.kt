package com.example.informe_idade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val IDADE_MIN = 0
private const val IDADE_MAX = 180

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(), // <-- ADICIONE ESTA LINHA
                    color = Color(0xFFF4F3FB)
                ) {
                    TelaVerificadorIdade()
                }
            }
        }
    }
}

@Composable
fun TelaVerificadorIdade() {
    var idade by remember { mutableStateOf(0) }

    val resultado = if (idade >= 18) "Você é MAIOR de idade" else "Você é MENOR de idade"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Qual é a sua idade?",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4F5BD5)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Aperte os botões para informar a sua idade",
            fontSize = 15.sp,
            color = Color(0xFF333333)
        )

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = idade.toString(),
            fontSize = 52.sp,
            color = Color(0xFF1A1A1A)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { if (idade > IDADE_MIN) idade-- },
                enabled = idade > IDADE_MIN,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5865C9)),
                modifier = Modifier.size(80.dp)
            ) {
                Text(text = "-", fontSize = 28.sp, color = Color.White)
            }

            Button(
                onClick = { if (idade < IDADE_MAX) idade++ },
                enabled = idade < IDADE_MAX,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5865C9)),
                modifier = Modifier.size(80.dp)
            ) {
                Text(text = "+", fontSize = 28.sp, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = resultado,
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF4F5BD5)
        )
    }
}