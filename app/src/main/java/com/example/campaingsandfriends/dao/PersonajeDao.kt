package com.example.campaingsandfriends.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.campaingsandfriends.model.PersonajeGuardable
import kotlinx.coroutines.flow.Flow


@Dao
interface PersonajeDao {

    @Query("SELECT * FROM personaje_guardable ORDER BY id ASC")
    fun obtenerTodos(): Flow<List<PersonajeGuardable>>

    @Query("SELECT * FROM personaje_guardable WHERE id = :personajeId")
    suspend fun obtenerPorId(personajeId: Long): PersonajeGuardable?

    @Query("SELECT * FROM personaje_guardable WHERE id = :personajeId")
    fun obtenerPorIdFlow(personajeId: Long): Flow<PersonajeGuardable?>

    @Query("SELECT * FROM personaje_guardable WHERE campaniaId = :campaniaId ORDER BY id ASC")
    fun obtenerPorCampania(campaniaId: Long): Flow<List<PersonajeGuardable>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(personaje: PersonajeGuardable): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(personajes: List<PersonajeGuardable>)

    @Update
    suspend fun actualizar(personaje: PersonajeGuardable)

    @Delete
    suspend fun eliminar(personaje: PersonajeGuardable)

    @Query("DELETE FROM personaje_guardable WHERE id = :personajeId")
    suspend fun eliminarPorId(personajeId: Long)

    @Query("UPDATE personaje_guardable SET campaniaId = :campaniaId WHERE id = :personajeId")
    suspend fun asignarACampania(personajeId: Long, campaniaId: Long?)
}
