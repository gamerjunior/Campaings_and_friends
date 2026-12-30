package com.example.campaingsandfriends.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.campaingsandfriends.database.AppDatabase
import com.example.campaingsandfriends.model.Objeto
import com.example.campaingsandfriends.model.ObjetoGuardable
import com.example.campaingsandfriends.model.PersonajeObjetoCrossRef
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// ViewModel encargado de la gestión de inventario y objetos del sistema.
// Maneja la persistencia de los objetos y las relaciones N:M entre personajes y sus pertenencias.
class ObjetoViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val objetoDao = db.objetoDao()
    private val personajeObjetoDao = db.personajeObjetoDao()

    // Flujo reactivo con la lista completa de objetos registrados en la base de datos
    val listaObjetos: StateFlow<List<Objeto>> = objetoDao.obtenerTodos()
        .map { lista -> lista.map { it.toObjeto() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Flujo reactivo con las relaciones N:M entre personajes e inventario
    val todasRelaciones: StateFlow<List<PersonajeObjetoCrossRef>> = personajeObjetoDao.obtenerTodasRelaciones()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Obtiene el flujo reactivo de un objeto específico mediante su identificador único
    fun getObjetoById(objetoId: Long): Flow<Objeto?> {
        return objetoDao.obtenerPorIdFlow(objetoId)
            .map { it?.toObjeto() }
    }

    // Agrega un nuevo objeto a la base de datos y crea la asignación a un personaje si corresponde
    fun agregarObjeto(objeto: Objeto) {
        viewModelScope.launch {
            val idInsertado = objetoDao.insertar(ObjetoGuardable.fromObjeto(objeto))
            val pId = objeto.personajeId
            if (pId != null && pId > 0L) {
                personajeObjetoDao.insertar(
                    PersonajeObjetoCrossRef(
                        personajeId = pId,
                        objetoId = if (objeto.id > 0L) objeto.id else idInsertado,
                        equipado = objeto.equipado
                    )
                )
            }
        }
    }

    // Actualiza la información de un objeto existente
    fun actualizarObjeto(objetoActualizado: Objeto) {
        viewModelScope.launch {
            objetoDao.actualizar(ObjetoGuardable.fromObjeto(objetoActualizado))
        }
    }

    // Elimina un objeto y remueve todas sus relaciones N:M en la base de datos
    fun eliminarObjeto(objetoId: Long) {
        viewModelScope.launch {
            personajeObjetoDao.eliminarPorObjeto(objetoId)
            objetoDao.eliminarPorId(objetoId)
        }
    }

    // Asigna la posesión de un objeto a un personaje (relación N:M)
    fun asignarAPersonaje(objetoId: Long, personajeId: Long, equipado: Boolean = false) {
        viewModelScope.launch {
            personajeObjetoDao.insertar(
                PersonajeObjetoCrossRef(
                    personajeId = personajeId,
                    objetoId = objetoId,
                    equipado = equipado
                )
            )
        }
    }

    // Elimina la asignación de un objeto a un personaje específico sin borrar el objeto del catálogo
    fun desasignarDePersonaje(objetoId: Long, personajeId: Long) {
        viewModelScope.launch {
            personajeObjetoDao.eliminarRelacion(personajeId = personajeId, objetoId = objetoId)
        }
    }

    // Alterna el estado de equipado de un objeto para un personaje en particular
    fun toggleEquipadoRelacion(personajeId: Long, objetoId: Long, equipadoActual: Boolean) {
        viewModelScope.launch {
            personajeObjetoDao.actualizarEquipado(
                personajeId = personajeId,
                objetoId = objetoId,
                equipado = !equipadoActual
            )
        }
    }
}
