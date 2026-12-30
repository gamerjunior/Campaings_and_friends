package com.example.campaingsandfriends.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.campaingsandfriends.database.AppDatabase
import com.example.campaingsandfriends.model.Campania
import com.example.campaingsandfriends.model.CampaniaGuardable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// ViewModel que gestiona el estado y las operaciones de las campañas.
// Maneja la creación, edición, eliminación y el registro de tiradas dentro de cada campaña.
class CampaniaViewModel(application: Application) : AndroidViewModel(application) {
    private val campaniaDao = AppDatabase.getDatabase(application).campaniaDao()

    // Flujo reactivo con la lista completa de campañas
    val listacampanias: StateFlow<List<Campania>> = campaniaDao.obtenerTodas()
        .map { lista -> lista.map { it.toCampania() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Obtiene el flujo reactivo de una campaña específica por su ID
    fun getCampaniaById(campaniaId: Long): Flow<Campania?> {
        return campaniaDao.obtenerPorIdFlow(campaniaId)
            .map { it?.toCampania() }
    }

    // Agrega una nueva campaña a la base de datos
    fun agregarCampania(campania: Campania) {
        viewModelScope.launch {
            campaniaDao.insertar(CampaniaGuardable.fromCampania(campania))
        }
    }

    // Actualiza una campaña existente
    fun actualizarCampania(campaniaActualizada: Campania) {
        viewModelScope.launch {
            campaniaDao.actualizar(CampaniaGuardable.fromCampania(campaniaActualizada))
        }
    }

    // Elimina una campaña por su identificador
    fun eliminarCampanias(campaniaId: Long) {
        viewModelScope.launch {
            campaniaDao.eliminarPorId(campaniaId)
        }
    }

    // Almacena el resultado de una tirada en la pestaña de tiradas de la campaña correspondiente
    fun registrarTirada(campaniaId: Long, registro: String) {
        viewModelScope.launch {
            val campaniaGuardada = campaniaDao.obtenerPorId(campaniaId) ?: return@launch
            val campania = campaniaGuardada.toCampania()
            val nuevasTiradas = ArrayList(campania.tiradas).apply { add(registro) }
            campaniaDao.actualizar(
                CampaniaGuardable.fromCampania(campania.copy(tiradas = nuevasTiradas))
            )
        }
    }
}
