package com.example.campaingsandfriends.model

data class Objeto(
    val id: Long = 0,
    val nombre: String,
    val tipo: TipoObjeto,
    val descripcion: String,
    val requerimientos: String = "",
    val requiereSintonizacion: Boolean = false,
    val cargas: CargasObjeto? = null,
    val propiedadesArma: PropiedadesArma? = null,
    val rareza: RarezaObjeto = RarezaObjeto.COMUN,
    val peso: Double = 0.0,
    val valorOro: Double = 0.0,
    val cantidad: Int = 1,
    val equipado: Boolean = false,
    val personajeId: Long? = null
) {
    val esArma: Boolean
        get() = tipo == TipoObjeto.ARMA

    val tieneCargas: Boolean
        get() = cargas != null
}

data class CargasObjeto(
    val maximas: Int,
    val actuales: Int = maximas,
    val recuperacion: String = ""
) {
    val agotada: Boolean
        get() = actuales <= 0

    override fun toString(): String = "$actuales/$maximas"
}

data class PropiedadesArma(
    val dadoDanio: String,
    val tipoDanio: TipoDanio,
    val cualidades: List<CualidadArma> = emptyList(),
    val danioVersatil: String? = null,
    val bonificadorAtaque: Int = 0,
    val bonificadorDanio: Int = 0,
    val alcanceNormal: Int? = null,
    val alcanceLargo: Int? = null
)

enum class TipoObjeto(val nombreVisible: String) {
    ARMA("Arma"),
    ARMADURA("Armadura"),
    ESCUDO("Escudo"),
    POCION("Poción"),
    PERGAMINO("Pergamino"),
    VARITA("Varita"),
    ANILLO("Anillo"),
    AMULETO("Amuleto"),
    OBJETO_MARAVILLOSO("Objeto maravilloso"),
    HERRAMIENTA("Herramienta"),
    TESORO("Tesoro"),
    CONSUMIBLE("Consumible"),
    OTRO("Otro")
}

enum class TipoDanio(val nombreVisible: String) {
    CORTANTE("Cortante"),
    PERFORANTE("Perforante"),
    CONTUNDENTE("Contundente"),
    FUEGO("Fuego"),
    FRIO("Frío"),
    RELAMPAGO("Relámpago"),
    TRUENO("Trueno"),
    ACIDO("Ácido"),
    VENENO("Veneno"),
    NECROTICO("Necrótico"),
    RADIANTE("Radiante"),
    PSIQUICO("Psíquico"),
    FUERZA("Fuerza")
}

enum class CualidadArma(val nombreVisible: String) {
    SUTIL("Sutil"),
    LIGERA("Ligera"),
    PESADA("Pesada"),
    A_DOS_MANOS("A dos manos"),
    VERSATIL("Versátil"),
    ALCANCE("Alcance"),
    ARROJADIZA("Arrojadiza"),
    MUNICION("Munición"),
    RECARGA("Recarga"),
    ESPECIAL("Especial"),
    MAGICA("Mágica"),
    PLATEADA("Plateada")
}

enum class RarezaObjeto(val nombreVisible: String) {
    COMUN("Común"),
    POCO_COMUN("Poco común"),
    RARO("Raro"),
    MUY_RARO("Muy raro"),
    LEGENDARIO("Legendario"),
    ARTEFACTO("Artefacto")
}
