package com.example.campaingsandfriends.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.campaingsandfriends.model.CampaniaGuardable
import kotlinx.coroutines.flow.Flow

@Dao
interface CampaniaDao {

    @Query("SELECT * FROM campania_guardable ORDER BY id ASC")
    fun obtenerTodas(): Flow<List<CampaniaGuardable>>

    @Query("SELECT * FROM campania_guardable WHERE id = :campaniaId")
    suspend fun obtenerPorId(campaniaId: Long): CampaniaGuardable?

    @Query("SELECT * FROM campania_guardable WHERE id = :campaniaId")
    fun obtenerPorIdFlow(campaniaId: Long): Flow<CampaniaGuardable?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(campania: CampaniaGuardable): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodas(campanias: List<CampaniaGuardable>)

    @Update
    suspend fun actualizar(campania: CampaniaGuardable)

    @Delete
    suspend fun eliminar(campania: CampaniaGuardable)

    @Query("DELETE FROM campania_guardable WHERE id = :campaniaId")
    suspend fun eliminarPorId(campaniaId: Long)
}
