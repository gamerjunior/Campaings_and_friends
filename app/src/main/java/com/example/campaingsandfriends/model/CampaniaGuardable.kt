package com.example.campaingsandfriends.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.json.JSONArray

@Entity(tableName = "campania_guardable")
data class CampaniaGuardable(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    val master: String,
    val nJugadores: Int,
    val jugadoresSerializados: String = "[]",
    val anotacionesSerializadas: String = "[]",
    val tiradasSerializadas: String = "[]",
    val nSesiones: Int
) {

    fun toCampania(): Campania {
        return Campania(
            nombre = nombre,
            master = master,
            Njugadores = nJugadores,
            jugadores = deserializarLista(jugadoresSerializados),
            anotaciones = deserializarLista(anotacionesSerializadas),
            tiradas = deserializarLista(tiradasSerializadas),
            Nsesiones = nSesiones,
            id = id
        )
    }

    companion object {

        fun fromCampania(campania: Campania): CampaniaGuardable {
            return CampaniaGuardable(
                id = campania.id,
                nombre = campania.nombre,
                master = campania.master,
                nJugadores = campania.Njugadores,
                jugadoresSerializados = serializarLista(campania.jugadores),
                anotacionesSerializadas = serializarLista(campania.anotaciones),
                tiradasSerializadas = serializarLista(campania.tiradas),
                nSesiones = campania.Nsesiones
            )
        }

        private fun serializarLista(lista: List<String>): String {
            return JSONArray(lista).toString()
        }

        private fun deserializarLista(raw: String): ArrayList<String> {
            if (raw.isBlank()) return arrayListOf()
            return try {
                val jsonArray = JSONArray(raw)
                ArrayList<String>(jsonArray.length()).apply {
                    for (i in 0 until jsonArray.length()) {
                        add(jsonArray.getString(i))
                    }
                }
            } catch (_: Exception) {
                arrayListOf()
            }
        }
    }
}
