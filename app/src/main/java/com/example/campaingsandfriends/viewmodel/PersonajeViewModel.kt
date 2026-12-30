package com.example.campaingsandfriends.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.campaingsandfriends.database.AppDatabase
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.model.PersonajeGuardable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// ViewModel que gestiona las operaciones de los personajes.
// Proporciona el flujo de datos de los personajes y métodos para inserción, actualización, eliminación y tiradas de dados.
class PersonajeViewModel(application: Application) : AndroidViewModel(application) {
    private val personajeDao = AppDatabase.getDatabase(application).personajeDao()

    // Flujo reactivo con la lista completa de personajes almacenados
    val listapersonajes: StateFlow<List<Personaje>> = personajeDao.obtenerTodos()
        .map { lista -> lista.map { it.toPersonaje() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Obtiene el flujo reactivo de un personaje por su identificador único
    fun getPersonajeById(personajeId: Long): Flow<Personaje?> {
        return personajeDao.obtenerPorIdFlow(personajeId)
            .map { it?.toPersonaje() }
    }

    // Inserta un nuevo personaje en la base de datos
    fun agregarPersonaje(personaje: Personaje) {
        viewModelScope.launch {
            personajeDao.insertar(PersonajeGuardable.fromPersonaje(personaje))
        }
    }

    // Actualiza la información de un personaje existente
    fun actualizarPersonaje(personajeActualizado: Personaje) {
        viewModelScope.launch {
            personajeDao.actualizar(PersonajeGuardable.fromPersonaje(personajeActualizado))
        }
    }

    // Elimina un personaje de la base de datos por su ID
    fun eliminarPersonaje(personajeId: Long) {
        viewModelScope.launch {
            personajeDao.eliminarPorId(personajeId)
        }
    }

    // Realiza la tirada de dado (1d20 + modificador) para una prueba de atributo
    fun registrarTiradaAtributo(personaje: Personaje, nombreAtributo: String, valorAtributo: Int): String {
        val dado = (1..20).random()
        val mod = personaje.atributosFinales.obtenerModificador(valorAtributo)
        val total = dado + mod
        val modSigno = if (mod >= 0) "+$mod" else "$mod"
        return "${personaje.nombre} realizó una tirada de $nombreAtributo: $total (Dado: $dado $modSigno)"
    }

    // Realiza una tirada de dado simple (1d$caras)
    fun registrarTiradaDado(personaje: Personaje, caras: Int): String {
        val resultado = (1..caras).random()
        return "${personaje.nombre} realizó una tirada de 1d$caras: $resultado"
    }
}
