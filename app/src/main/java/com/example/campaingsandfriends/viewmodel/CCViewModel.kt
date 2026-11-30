package com.example.campaingsandfriends.viewmodel

import androidx.lifecycle.ViewModel
import com.example.campaingsandfriends.model.Campania
import com.example.campaingsandfriends.model.CatalogoRazas
import com.example.campaingsandfriends.model.ClaseDnd
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.model.PuntosDeVida
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CCViewModel : ViewModel() {
    private val _listacampanias = MutableStateFlow(
        value = listOf(
            Campania(
                nombre = "Golpe de los dragones de oro",
                master = "pablo",
                Njugadores = 3,
                jugadores = arrayListOf("saul", "carlos", "josevi"),
                anotaciones = arrayListOf("nada", "nada dos"),
                Nsesiones = 3,
                id = 1
            ),
            Campania(
                nombre = "Nunca brilla el sol",
                master = "saul",
                Njugadores = 5,
                jugadores = arrayListOf("jose", "marcos", "edu", "mi padre", "lola lolita"),
                anotaciones = arrayListOf("nada", "nada dos"),
                Nsesiones = 8,
                id = 2
            ),
            Campania(
                nombre = "buscarle novia al carlos",
                master = "jose",
                Njugadores = 4,
                jugadores = arrayListOf("josevi", "adrian", "paco", "abuelo carlos"),
                anotaciones = arrayListOf("nada", "nada dos"),
                Nsesiones = 5,
                id = 3
            ),
            Campania(
                nombre = "la herencia de lord sebastian",
                master = "saul",
                Njugadores = 1,
                jugadores = arrayListOf("zaida"),
                anotaciones = arrayListOf("nada", "nada dos"),
                Nsesiones = 3,
                id = 4
            )
        )
    )
    val listacampanias: StateFlow<List<Campania>> = _listacampanias.asStateFlow()

    private val _listapersonajes = MutableStateFlow(
        value = listOf(
            Personaje(
                nombre = "saúl guerrero",
                raza = CatalogoRazas.HUMANO,
                clase = ClaseDnd.GUERRERO,
                nivel = 10,
                vida = PuntosDeVida(
                    maximos = 10,
                    actuales = 10,
                    temporales = 0
                ),
                id = 1,
                campaniaId = 1L
            ),
            Personaje(
                nombre = "saúl mago",
                raza = CatalogoRazas.HUMANO,
                clase = ClaseDnd.MAGO,
                nivel = 10,
                vida = PuntosDeVida(
                    maximos = 10,
                    actuales = 10,
                    temporales = 0
                ),
                id = 2,
                slotsActuales = mapOf(1 to 4, 2 to 3, 3 to 3, 4 to 3, 5 to 2),
                campaniaId = 1L
            ),
            Personaje(
                nombre = "saúl enano",
                raza = CatalogoRazas.ENANO,
                clase = ClaseDnd.GUERRERO,
                nivel = 10,
                vida = PuntosDeVida(
                    maximos = 10,
                    actuales = 10,
                    temporales = 0
                ),
                id = 3,
                campaniaId = 2L
            )
        )
    )
    val listapersonajes: StateFlow<List<Personaje>> = _listapersonajes.asStateFlow()

    fun agregarCampania(campania: Campania) {
        _listacampanias.value = _listacampanias.value + campania
    }

    fun actualizarCampania(campaniaActualizada: Campania) {
        _listacampanias.value = _listacampanias.value.map {
            if (it.id == campaniaActualizada.id) campaniaActualizada else it
        }
    }

    fun agregarPersonaje(personaje: Personaje) {
        _listapersonajes.value = _listapersonajes.value + personaje
    }

    fun actualizarPersonaje(personajeActualizado: Personaje) {
        _listapersonajes.value = _listapersonajes.value.map {
            if (it.id == personajeActualizado.id) personajeActualizado else it
        }
    }


    fun eliminarPersonaje(personajeId: Long) {
        _listapersonajes.value = _listapersonajes.value.filter { it.id != personajeId }
    }

    fun eliminarCampanias(campaniaId: Long) {
        _listacampanias.value = _listacampanias.value.filter { it.id != campaniaId }
    }

// funciones para usar en con el room(cuando hagamos las consultas,
// de momento es solo una orientacion para no perderme)
//    fun obtenerPersonajesDeCampania(campaniaId: Long): List<Personaje> {
//        return _listapersonajes.value.filter { it.campaniaId == campaniaId }
//    }
//
//    fun asignarPersonajeACampania(personajeId: Long, campaniaId: Long?) {
//        _listapersonajes.value = _listapersonajes.value.map {
//            if (it.id == personajeId) it.copy(campaniaId = campaniaId) else it
//        }
//    }
}
