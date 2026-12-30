package com.example.campaingsandfriends.model

import androidx.room.Entity
import androidx.room.Index


// Tabla intermedia de relación Muchos a Muchos (N:M) entre Personajes u Objetos en Room.
// Permite que un mismo objeto sea asignado a múltiples personajes y almacena
// el estado específico de si está equipado para un personaje concreto.

@Entity(
    tableName = "personaje_objeto",
    primaryKeys = ["personajeId", "objetoId"],
    indices = [
        Index(value = ["personajeId"]),
        Index(value = ["objetoId"])
    ]
)
data class PersonajeObjetoCrossRef(
    val personajeId: Long,
    val objetoId: Long,
    val equipado: Boolean = false
)
