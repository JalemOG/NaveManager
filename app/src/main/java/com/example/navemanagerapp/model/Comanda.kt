package com.tupaquete.navemanagerapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "comandas")
data class Comanda(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val clienteId: Int,
    val sector: String, // Usaremos "Cantina" o "Restaurante"
    val estado: String, // Usaremos "Abierta" o "Cerrada"
    val fechaCreacion: Long,
    val fechaCierre: Long? = null
)