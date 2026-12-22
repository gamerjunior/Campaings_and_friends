package com.example.campaingsandfriends.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.campaingsandfriends.database.AppDatabase
import com.example.campaingsandfriends.model.Objeto
import com.example.campaingsandfriends.model.ObjetoGuardable
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ObjetoViewModel(application: Application) : AndroidViewModel(application) {
    private val objetoDao = AppDatabase.getDatabase(application).objetoDao()

    val listaObjetos: StateFlow<List<Objeto>> = objetoDao.obtenerTodos()
        .map { lista -> lista.map { it.toObjeto() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarObjeto(objeto: Objeto) {
        viewModelScope.launch {
            objetoDao.insertar(ObjetoGuardable.fromObjeto(objeto))
        }
    }

    fun actualizarObjeto(objetoActualizado: Objeto) {
        viewModelScope.launch {
            objetoDao.actualizar(ObjetoGuardable.fromObjeto(objetoActualizado))
        }
    }

    fun eliminarObjeto(objetoId: Long) {
        viewModelScope.launch {
            objetoDao.eliminarPorId(objetoId)
        }
    }

    fun asignarAPersonaje(objetoId: Long, personajeId: Long?) {
        viewModelScope.launch {
            objetoDao.asignarAPersonaje(objetoId, personajeId)
        }
    }

    fun toggleEquipado(objeto: Objeto) {
        actualizarObjeto(objeto.copy(equipado = !objeto.equipado))
    }
}
