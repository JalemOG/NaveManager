package com.example.navemanagerapp.ui.screens // ¡Ojo! Cambia 'com.tupaquete.navemanagerapp' por tu paquete real

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaClientesScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bar La Nave - Comandas", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        },
        floatingActionButton = {
            // El botón gigante de "+" para agregar los productos rápidamente o nuevos clientes
            FloatingActionButton(
                onClick = { /* Pronto le daremos vida a este botón */ },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Nueva Comanda")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // El Botón de Venta Rápida: En la pantalla principal, junto al botón para agregar un cliente nuevo
            Button(
                onClick = { /* Acción para pago de contado al instante */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp), // Lo hacemos bien grande para no fallar el "dedazo"
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Icon(Icons.Filled.ShoppingCart, contentDescription = null, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("VENTA RÁPIDA (CONTADO)", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Título de la sección
            Text("Comandas Activas", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(16.dp))

            // Ejemplo visual de una tarjeta con el nombre del cliente o el número de mesa
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Mesa 1 - Juan", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("Cantina", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    // Muestra la cantidad de dinero que debe el cliente en colones
                    Text(
                        text = "₡ 15,000",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}