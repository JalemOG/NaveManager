package com.example.navemanagerapp.data.local // (Asegúrate de que tenga tu paquete real)

import androidx.room.*
import com.example.navemanagerapp.model.Cliente
import kotlinx.coroutines.flow.Flow
import com.tupaquete.navemanagerapp.model.* // Esto importa los 4 archivos que acabas de crear


@Dao
interface NaveDao {

    // --- 1. GESTIÓN DE CLIENTES ---

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregarCliente(cliente: Cliente)

    @Update
    suspend fun modificarCliente(cliente: Cliente)

    @Delete
    suspend fun borrarCliente(cliente: Cliente)

    // Flow permite que la lista de clientes en pantalla se actualice en tiempo real
    @Query("SELECT * FROM clientes ORDER BY nombre ASC")
    fun obtenerTodosLosClientes(): Flow<List<Cliente>>


    // --- 2. GESTIÓN DE COMANDAS Y VENTAS RÁPIDAS ---

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun crearComanda(comanda: Comanda): Long

    @Update
    suspend fun actualizarComanda(comanda: Comanda)

    // Filtra para la pantalla principal (Cuentas activas)
    @Query("SELECT * FROM comandas WHERE estado = 'Abierta'")
    fun obtenerComandasAbiertas(): Flow<List<Comanda>>


    // --- 3. REPORTES ---

    // Filtra las cuentas pagadas para sumar los colones al final del día
    @Query("SELECT * FROM comandas WHERE estado = 'Cerrada'")
    fun obtenerComandasCerradas(): Flow<List<Comanda>>
}