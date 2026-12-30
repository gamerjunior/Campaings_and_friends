package com.example.campaingsandfriends.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.campaingsandfriends.model.ObjetoGuardable
import kotlinx.coroutines.flow.Flow

@Dao
interface ObjetoDao {

    @Query("SELECT * FROM objeto_guardable ORDER BY id ASC")
    fun obtenerTodos(): Flow<List<ObjetoGuardable>>

    @Query("SELECT * FROM objeto_guardable WHERE id = :objetoId")
    suspend fun obtenerPorId(objetoId: Long): ObjetoGuardable?

    @Query("SELECT * FROM objeto_guardable WHERE id = :objetoId")
    fun obtenerPorIdFlow(objetoId: Long): Flow<ObjetoGuardable?>

    @Query("SELECT * FROM objeto_guardable WHERE personajeId = :personajeId ORDER BY id ASC")
    fun obtenerPorPersonaje(personajeId: Long): Flow<List<ObjetoGuardable>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(objeto: ObjetoGuardable): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(objetos: List<ObjetoGuardable>)

    @Update
    suspend fun actualizar(objeto: ObjetoGuardable)

    @Delete
    suspend fun eliminar(objeto: ObjetoGuardable)

    @Query("DELETE FROM objeto_guardable WHERE id = :objetoId")
    suspend fun eliminarPorId(objetoId: Long)

    @Query("UPDATE objeto_guardable SET personajeId = :personajeId WHERE id = :objetoId")
    suspend fun asignarAPersonaje(objetoId: Long, personajeId: Long?)
}
