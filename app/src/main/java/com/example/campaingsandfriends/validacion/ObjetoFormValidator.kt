package com.example.campaingsandfriends.validacion

object ObjetoFormValidator {
    fun validarNombre(nombre: String): String? {
        return if (nombre.isBlank()) "El nombre es obligatorio" else null
    }

    fun validarDescripcion(descripcion: String): String? {
        return if (descripcion.isBlank()) "La descripción es obligatoria" else null
    }

    fun validarCantidad(cantidad: String): String? {
        val numero = cantidad.toIntOrNull()
        return when {
            numero == null -> "Introduce un número válido"
            numero <= 0 -> "La cantidad debe ser al menos 1"
            else -> null
        }
    }

    fun validarCargasMaximas(maximas: String): String? {
        val numero = maximas.toIntOrNull()
        return when {
            numero == null -> "Introduce un número válido"
            numero <= 0 -> "Las cargas máximas deben ser mayores que 0"
            else -> null
        }
    }

    fun validarCargasActuales(actuales: String, maximas: String): String? {
        val act = actuales.toIntOrNull()
        val max = maximas.toIntOrNull()
        return when {
            act == null -> "Introduce un número válido"
            act < 0 -> "Las cargas actuales no pueden ser negativas"
            max != null && act > max -> "No puede superar las cargas máximas ($max)"
            else -> null
        }
    }

    fun validarDadoDanio(dadoDanio: String): String? {
        val regex = Regex("""^\d+d\d+$""", RegexOption.IGNORE_CASE)
        return when {
            dadoDanio.isBlank() -> "El dado de daño es obligatorio"
            !regex.matches(dadoDanio.trim()) -> "Usa el formato NdM (ej. 1d8, 2d6)"
            else -> null
        }
    }

    fun validarDadoOpcional(dado: String): String? {
        if (dado.isBlank()) return null
        val regex = Regex("""^\d+d\d+$""", RegexOption.IGNORE_CASE)
        return if (!regex.matches(dado.trim())) "Usa el formato NdM (ej. 1d10)" else null
    }

    fun validarDecimalOpcional(valor: String): String? {
        if (valor.isBlank()) return null
        val numero = valor.replace(",", ".").toDoubleOrNull()
        return when {
            numero == null -> "Introduce un número válido"
            numero < 0.0 -> "No puede ser negativo"
            else -> null
        }
    }

    fun validarEnteroOpcional(valor: String, permitirNegativos: Boolean = false): String? {
        if (valor.isBlank()) return null
        val numero = valor.toIntOrNull()
        return when {
            numero == null -> "Introduce un número entero"
            !permitirNegativos && numero < 0 -> "No puede ser negativo"
            else -> null
        }
    }
}
