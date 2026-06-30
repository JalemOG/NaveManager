package com.example.navemanagerapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.navemanagerapp.model.*
import com.tupaquete.navemanagerapp.model.Comanda

@Database(
    entities = [Producto::class, Cliente::class, Comanda::class, DetalleComanda::class],
    version = 1,
    exportSchema = false
)
abstract class NaveDatabase : RoomDatabase() {

    abstract fun naveDao(): NaveDao

}