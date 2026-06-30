package com.example.navemanagerapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "detalle_comanda")
data class DetalleComanda(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val comandaId: Int,
    val productoId: Int,
    val cantidad: Int
)