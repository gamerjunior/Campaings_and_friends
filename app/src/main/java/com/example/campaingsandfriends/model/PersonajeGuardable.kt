package com.example.campaingsandfriends.model

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad de Room que representa un [Personaje] listo para persistirse en la base de datos.
 */
@Entity(tableName = "personaje_guardable")
data class PersonajeGuardable(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    val razaId: String,
    val subrazaId: String? = null,
    val claseNombre: String,
    val subclaseId: String? = null,
    val nivel: Int = 1,
    @Embedded(prefix = "attr_")
    val atributosBase: Atributos = Atributos(),
    @Embedded(prefix = "vida_")
    val vida: PuntosDeVida,
    val competenciasHabilidadesSerializadas: String = "",
    val slotsActualesSerializados: String = "",
    val iniciativa: Int = 0,
    val campaniaId: Long? = null
) {
    /**
     * Convierte esta entidad de Room de vuelta al modelo de dominio [Personaje].
     */
    fun toPersonaje(): Personaje {
        val raza = (CatalogoRazas.todasRazas + CatalogoRazas.VACIO)
            .find { it.nombreId == razaId } ?: CatalogoRazas.VACIO
        val subraza = subrazaId?.let { idSubraza ->
            CatalogoSubrazas.obtenerSubrazasPara(raza.nombreId)
                .find { it.nombreId == idSubraza }
        }
        val clase = ClaseDnd.entries
            .find { it.name == claseNombre } ?: ClaseDnd.VACIO
        val subclase = subclaseId?.let { idSubclase ->
            CatalogoSubclases.obtenerSubclasesPara(clase)
                .find { it.nombreId == idSubclase }
        }

        return Personaje(
            id = id,
            nombre = nombre,
            raza = raza,
            subraza = subraza,
            clase = clase,
            subclase = subclase,
            nivel = nivel,
            atributosBase = atributosBase,
            vida = vida,
            competenciasHabilidades = deserializarCompetencias(competenciasHabilidadesSerializadas),
            slotsActuales = deserializarSlots(slotsActualesSerializados),
            iniciativa = iniciativa,
            campaniaId = campaniaId
        )
    }

    companion object {
        /**
         * Crea una entidad [PersonajeGuardable] a partir de un [Personaje].
         */
        fun fromPersonaje(personaje: Personaje): PersonajeGuardable {
            return PersonajeGuardable(
                id = personaje.id,
                nombre = personaje.nombre,
                razaId = personaje.raza.nombreId,
                subrazaId = personaje.subraza?.nombreId,
                claseNombre = personaje.clase.name,
                subclaseId = personaje.subclase?.nombreId,
                nivel = personaje.nivel,
                atributosBase = personaje.atributosBase,
                vida = personaje.vida,
                competenciasHabilidadesSerializadas = personaje.competenciasHabilidades.entries
                    .joinToString(";") { "${it.key.name}=${it.value.name}" },
                slotsActualesSerializados = personaje.slotsActuales.entries
                    .joinToString(";") { "${it.key}=${it.value}" },
                iniciativa = personaje.iniciativa,
                campaniaId = personaje.campaniaId
            )
        }

        private fun deserializarCompetencias(raw: String): Map<HabilidadDnd, TipoCompetencia> {
            if (raw.isBlank()) return emptyMap()
            return raw.split(";").mapNotNull { entry ->
                val parts = entry.split("=")
                if (parts.size != 2) return@mapNotNull null
                val habilidad = HabilidadDnd.entries.find { it.name == parts[0] } ?: return@mapNotNull null
                val tipo = TipoCompetencia.entries.find { it.name == parts[1] } ?: return@mapNotNull null
                habilidad to tipo
            }.toMap()
        }

        private fun deserializarSlots(raw: String): Map<Int, Int> {
            if (raw.isBlank()) return emptyMap()
            return raw.split(";").mapNotNull { entry ->
                val partes = entry.split("=")
                if (partes.size != 2) return@mapNotNull null
                val nivelConjuro = partes[0].toIntOrNull() ?: return@mapNotNull null
                val cantidad = partes[1].toIntOrNull() ?: return@mapNotNull null
                nivelConjuro to cantidad
            }.toMap()
        }
    }
}
