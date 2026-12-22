package com.example.campaingsandfriends.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.campaingsandfriends.database.AppDatabase
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.model.PersonajeGuardable
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PersonajeViewModel(application: Application) : AndroidViewModel(application) {
    private val personajeDao = AppDatabase.getDatabase(application).personajeDao()

    val listapersonajes: StateFlow<List<Personaje>> = personajeDao.obtenerTodos()
        .map { lista -> lista.map { it.toPersonaje() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarPersonaje(personaje: Personaje) {
        viewModelScope.launch {
            personajeDao.insertar(PersonajeGuardable.fromPersonaje(personaje))
        }
    }

    fun actualizarPersonaje(personajeActualizado: Personaje) {
        viewModelScope.launch {
            personajeDao.actualizar(PersonajeGuardable.fromPersonaje(personajeActualizado))
        }
    }

    fun eliminarPersonaje(personajeId: Long) {
        viewModelScope.launch {
            personajeDao.eliminarPorId(personajeId)
        }
    }

    fun registrarTiradaAtributo(personaje: Personaje, nombreAtributo: String, valorAtributo: Int): String {
        val dado = (1..20).random()
        val mod = personaje.atributosFinales.obtenerModificador(valorAtributo)
        val total = dado + mod
        val modSigno = if (mod >= 0) "+$mod" else "$mod"
        return "${personaje.nombre} realizó una tirada de $nombreAtributo: $total (Dado: $dado $modSigno)"
    }

    fun registrarTiradaDado(personaje: Personaje, caras: Int): String {
        val resultado = (1..caras).random()
        return "${personaje.nombre} realizó una tirada de 1d$caras: $resultado"
    }
}
