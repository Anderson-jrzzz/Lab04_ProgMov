package com.example.actividad01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                RegistroRapidoScreen()
            }
        }
    }
}

@Composable
fun RegistroRapidoScreen() {
    // Estados
    var nombre by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var suscrito by rememberSaveable { mutableStateOf(false) }
    var resultado by remember { mutableStateOf("-") }

    var contadorRemember by remember { mutableStateOf(0) }
    var contadorSaveable by rememberSaveable { mutableStateOf(0) }
    var bloqueado by rememberSaveable { mutableStateOf(false) }

    var mensajeBloqueo by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(modifier = Modifier.height(25.dp))
        // Título
        Text(
            text = "📋 Registro rápido",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF673AB7)
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Campo Nombre
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("NOMBRE") },
            placeholder = { Text("Ingresa tu nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Campo Correo
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("CORREO") },
            placeholder = { Text("ejemplo@correo.com") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        //Checkbox Suscripción
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("📬 Suscribirme al boletín")
            Spacer(modifier = Modifier.width(8.dp))
            Switch(checked = suscrito, onCheckedChange = { suscrito = it })
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Botón Registrar
        Button(
            onClick = {
                resultado = if (nombre.isNotBlank() && correo.contains("@")) {
                    "Registrado: $nombre (${if (suscrito) "Suscrito" else "No suscrito"})"
                } else {
                    "Error: revisa los campos"
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7))
        ) {
            Text("Registrar", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Panel Resultado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEDE7F6), shape = RoundedCornerShape(8.dp))
                .border(1.dp, Color(0xFF673AB7), shape = RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Text("RESULTADO", fontWeight = FontWeight.Bold, color = Color(0xFF673AB7))
            Text(resultado)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Comparación de contadores
        Text("🔢 Comparando estados", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ephemeral (remember): $contadorRemember")
            Button(onClick = {
                if (!bloqueado) contadorRemember++
                else mensajeBloqueo = "⛔ Contador bloqueado"
            }) { Text("+1") }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Persistente (rememberSaveable): $contadorSaveable")
            Button(onClick = {
                if (!bloqueado) contadorSaveable++
                else mensajeBloqueo = "⛔ Contador bloqueado"
            }) { Text("+1") }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("🔁 Rota la pantalla y observa qué contador se reinicia.", fontSize = 12.sp)

        Spacer(modifier = Modifier.height(16.dp))

        // Botón Bloquear / Desbloquear
        Button(
            onClick = { bloqueado = !bloqueado; mensajeBloqueo = "" },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7))
        ) {
            Text(if (bloqueado) "Desbloquear" else "Bloquear", color = Color.White)
        }

        // Mensaje de bloqueo en rojo
        if (mensajeBloqueo.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(mensajeBloqueo, color = Color.Red)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRegistroRapido() {
    RegistroRapidoScreen()
}
