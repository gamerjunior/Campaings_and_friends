package com.example.campaingsandfriends.model

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "objeto_guardable")
data class ObjetoGuardable(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    val tipoNombre: String,
    val descripcion: String,
    val requerimientos: String = "",
    val requiereSintonizacion: Boolean = false,
    @Embedded(prefix = "cargas_")
    val cargas: CargasObjeto? = null,
    val armaDadoDanio: String? = null,
    val armaTipoDanioNombre: String? = null,
    val armaCualidadesSerializadas: String = "",
    val armaDanioVersatil: String? = null,
    val armaBonificadorAtaque: Int = 0,
    val armaBonificadorDanio: Int = 0,
    val armaAlcanceNormal: Int? = null,
    val armaAlcanceLargo: Int? = null,
    val rarezaNombre: String = RarezaObjeto.COMUN.name,
    val peso: Double = 0.0,
    val valorOro: Double = 0.0,
    val cantidad: Int = 1,
    val equipado: Boolean = false,
    val personajeId: Long? = null
) {

    fun toObjeto(): Objeto {
        val tipo = TipoObjeto.entries.find { it.name == tipoNombre } ?: TipoObjeto.OTRO
        val rareza = RarezaObjeto.entries.find { it.name == rarezaNombre } ?: RarezaObjeto.COMUN
        val tipoDanio = armaTipoDanioNombre?.let { nombre ->
            TipoDanio.entries.find { it.name == nombre }
        }
        val propiedadesArma = if (armaDadoDanio != null && tipoDanio != null) {
            PropiedadesArma(
                dadoDanio = armaDadoDanio,
                tipoDanio = tipoDanio,
                cualidades = deserializarCualidades(armaCualidadesSerializadas),
                danioVersatil = armaDanioVersatil,
                bonificadorAtaque = armaBonificadorAtaque,
                bonificadorDanio = armaBonificadorDanio,
                alcanceNormal = armaAlcanceNormal,
                alcanceLargo = armaAlcanceLargo
            )
        } else {
            null
        }

        return Objeto(
            id = id,
            nombre = nombre,
            tipo = tipo,
            descripcion = descripcion,
            requerimientos = requerimientos,
            requiereSintonizacion = requiereSintonizacion,
            cargas = cargas,
            propiedadesArma = propiedadesArma,
            rareza = rareza,
            peso = peso,
            valorOro = valorOro,
            cantidad = cantidad,
            equipado = equipado,
            personajeId = personajeId
        )
    }

    companion object {

        fun fromObjeto(objeto: Objeto): ObjetoGuardable {
            val arma = objeto.propiedadesArma
            return ObjetoGuardable(
                id = objeto.id,
                nombre = objeto.nombre,
                tipoNombre = objeto.tipo.name,
                descripcion = objeto.descripcion,
                requerimientos = objeto.requerimientos,
                requiereSintonizacion = objeto.requiereSintonizacion,
                cargas = objeto.cargas,
                armaDadoDanio = arma?.dadoDanio,
                armaTipoDanioNombre = arma?.tipoDanio?.name,
                armaCualidadesSerializadas = arma?.cualidades
                    ?.joinToString(";") { it.name } ?: "",
                armaDanioVersatil = arma?.danioVersatil,
                armaBonificadorAtaque = arma?.bonificadorAtaque ?: 0,
                armaBonificadorDanio = arma?.bonificadorDanio ?: 0,
                armaAlcanceNormal = arma?.alcanceNormal,
                armaAlcanceLargo = arma?.alcanceLargo,
                rarezaNombre = objeto.rareza.name,
                peso = objeto.peso,
                valorOro = objeto.valorOro,
                cantidad = objeto.cantidad,
                equipado = objeto.equipado,
                personajeId = objeto.personajeId
            )
        }

        private fun deserializarCualidades(raw: String): List<CualidadArma> {
            if (raw.isBlank()) return emptyList()
            return raw.split(";").mapNotNull { nombre ->
                CualidadArma.entries.find { it.name == nombre }
            }
        }
    }
}
