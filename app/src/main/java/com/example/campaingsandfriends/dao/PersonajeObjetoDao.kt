package com.example.campaingsandfriends.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.campaingsandfriends.model.PersonajeObjetoCrossRef
import kotlinx.coroutines.flow.Flow

// Objeto de acceso a datos (DAO) para gestionar la relación N:M entre Personajes e Inventario (Objetos).
@Dao
interface PersonajeObjetoDao {

    // Asocia un objeto a un personaje o actualiza su relación
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(crossRef: PersonajeObjetoCrossRef)

    // Elimina una relación específica
    @Delete
    suspend fun eliminar(crossRef: PersonajeObjetoCrossRef)

    // Elimina la asociación entre un personaje y un objeto específicos
    @Query("DELETE FROM personaje_objeto WHERE personajeId = :personajeId AND objetoId = :objetoId")
    suspend fun eliminarRelacion(personajeId: Long, objetoId: Long)

    // Elimina todas las relaciones asociadas a un objeto borrado
    @Query("DELETE FROM personaje_objeto WHERE objetoId = :objetoId")
    suspend fun eliminarPorObjeto(objetoId: Long)

    // Elimina todas las relaciones asociadas a un personaje borrado
    @Query("DELETE FROM personaje_objeto WHERE personajeId = :personajeId")
    suspend fun eliminarPorPersonaje(personajeId: Long)

    // Obtiene el flujo con los IDs de objetos pertenecientes a un personaje
    @Query("SELECT objetoId FROM personaje_objeto WHERE personajeId = :personajeId")
    fun obtenerObjetoIdsPorPersonaje(personajeId: Long): Flow<List<Long>>

    // Obtiene el flujo con los IDs de personajes que poseen un determinado objeto
    @Query("SELECT personajeId FROM personaje_objeto WHERE objetoId = :objetoId")
    fun obtenerPersonajeIdsPorObjeto(objetoId: Long): Flow<List<Long>>

    // Obtiene todas las relaciones N:M almacenadas en la base de datos de forma reactiva
    @Query("SELECT * FROM personaje_objeto ORDER BY personajeId, objetoId")
    fun obtenerTodasRelaciones(): Flow<List<PersonajeObjetoCrossRef>>

    // Cambia el estado equipado de un objeto para un personaje en particular
    @Query("UPDATE personaje_objeto SET equipado = :equipado WHERE personajeId = :personajeId AND objetoId = :objetoId")
    suspend fun actualizarEquipado(personajeId: Long, objetoId: Long, equipado: Boolean)
}
