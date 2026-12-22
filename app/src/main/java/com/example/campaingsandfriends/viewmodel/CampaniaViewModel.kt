package com.example.campaingsandfriends.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.campaingsandfriends.database.AppDatabase
import com.example.campaingsandfriends.model.Campania
import com.example.campaingsandfriends.model.CampaniaGuardable
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CampaniaViewModel(application: Application) : AndroidViewModel(application) {
    private val campaniaDao = AppDatabase.getDatabase(application).campaniaDao()

    val listacampanias: StateFlow<List<Campania>> = campaniaDao.obtenerTodas()
        .map { lista -> lista.map { it.toCampania() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarCampania(campania: Campania) {
        viewModelScope.launch {
            campaniaDao.insertar(CampaniaGuardable.fromCampania(campania))
        }
    }

    fun actualizarCampania(campaniaActualizada: Campania) {
        viewModelScope.launch {
            campaniaDao.actualizar(CampaniaGuardable.fromCampania(campaniaActualizada))
        }
    }

    fun eliminarCampanias(campaniaId: Long) {
        viewModelScope.launch {
            campaniaDao.eliminarPorId(campaniaId)
        }
    }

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
