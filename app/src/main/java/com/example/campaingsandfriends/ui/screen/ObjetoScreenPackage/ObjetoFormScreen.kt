package com.example.campaingsandfriends.ui.screen.ObjetoScreenPackage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.campaingsandfriends.model.CargasObjeto
import com.example.campaingsandfriends.model.CualidadArma
import com.example.campaingsandfriends.model.Objeto
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.model.PropiedadesArma
import com.example.campaingsandfriends.model.RarezaObjeto
import com.example.campaingsandfriends.model.TipoDanio
import com.example.campaingsandfriends.model.TipoObjeto
import com.example.campaingsandfriends.validacion.ObjetoFormValidator

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ObjetoFormScreen(
    modifier: Modifier = Modifier,
    objetoInicial: Objeto? = null,
    personajes: List<Personaje> = emptyList(),
    personajePreseleccionadoId: Long? = null,
    onSaveClick: (Objeto) -> Unit,
    onCancelarClick: () -> Unit
) {
    var nombre by remember { mutableStateOf(objetoInicial?.nombre ?: "") }
    var descripcion by remember { mutableStateOf(objetoInicial?.descripcion ?: "") }
    var requerimientos by remember { mutableStateOf(objetoInicial?.requerimientos ?: "") }
    var requiereSintonizacion by remember { mutableStateOf(objetoInicial?.requiereSintonizacion ?: false) }
    var tipoSeleccionado by remember { mutableStateOf(objetoInicial?.tipo ?: TipoObjeto.OTRO) }
    var rarezaSeleccionada by remember { mutableStateOf(objetoInicial?.rareza ?: RarezaObjeto.COMUN) }
    var cantidad by remember { mutableStateOf((objetoInicial?.cantidad ?: 1).toString()) }
    var peso by remember { mutableStateOf(if ((objetoInicial?.peso ?: 0.0) > 0.0) objetoInicial?.peso.toString() else "") }
    var valorOro by remember { mutableStateOf(if ((objetoInicial?.valorOro ?: 0.0) > 0.0) objetoInicial?.valorOro.toString() else "") }
    var equipado by remember { mutableStateOf(objetoInicial?.equipado ?: false) }
    var personajeSeleccionadoId by remember { mutableStateOf(objetoInicial?.personajeId ?: personajePreseleccionadoId) }

    var tieneCargas by remember { mutableStateOf(objetoInicial?.cargas != null) }
    var cargasMaximas by remember { mutableStateOf(objetoInicial?.cargas?.maximas?.toString() ?: "") }
    var cargasActuales by remember { mutableStateOf(objetoInicial?.cargas?.actuales?.toString() ?: "") }
    var recuperacionCargas by remember { mutableStateOf(objetoInicial?.cargas?.recuperacion ?: "") }

    val armaInicial = objetoInicial?.propiedadesArma
    var dadoDanio by remember { mutableStateOf(armaInicial?.dadoDanio ?: "") }
    var tipoDanioSeleccionado by remember { mutableStateOf(armaInicial?.tipoDanio ?: TipoDanio.CORTANTE) }
    var cualidadesSeleccionadas by remember { mutableStateOf(armaInicial?.cualidades?.toSet() ?: emptySet()) }
    var danioVersatil by remember { mutableStateOf(armaInicial?.danioVersatil ?: "") }
    var bonificadorAtaque by remember { mutableStateOf(if ((armaInicial?.bonificadorAtaque ?: 0) != 0) armaInicial?.bonificadorAtaque.toString() else "") }
    var bonificadorDanio by remember { mutableStateOf(if ((armaInicial?.bonificadorDanio ?: 0) != 0) armaInicial?.bonificadorDanio.toString() else "") }
    var alcanceNormal by remember { mutableStateOf(armaInicial?.alcanceNormal?.toString() ?: "") }
    var alcanceLargo by remember { mutableStateOf(armaInicial?.alcanceLargo?.toString() ?: "") }

    var expandedTipo by remember { mutableStateOf(false) }
    var expandedRareza by remember { mutableStateOf(false) }
    var expandedPersonaje by remember { mutableStateOf(false) }
    var expandedTipoDanio by remember { mutableStateOf(false) }

    var errorNombre by remember { mutableStateOf<String?>(null) }
    var errorDescripcion by remember { mutableStateOf<String?>(null) }
    var errorCantidad by remember { mutableStateOf<String?>(null) }
    var errorPeso by remember { mutableStateOf<String?>(null) }
    var errorValorOro by remember { mutableStateOf<String?>(null) }
    var errorCargasMaximas by remember { mutableStateOf<String?>(null) }
    var errorCargasActuales by remember { mutableStateOf<String?>(null) }
    var errorDadoDanio by remember { mutableStateOf<String?>(null) }
    var errorDanioVersatil by remember { mutableStateOf<String?>(null) }
    var errorBonificadorAtaque by remember { mutableStateOf<String?>(null) }
    var errorBonificadorDanio by remember { mutableStateOf<String?>(null) }
    var errorAlcanceNormal by remember { mutableStateOf<String?>(null) }
    var errorAlcanceLargo by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = nombre,
            onValueChange = {
                nombre = it
                errorNombre = null
            },
            label = { Text("Nombre") },
            singleLine = true,
            isError = errorNombre != null,
            supportingText = { errorNombre?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
        )

        ExposedDropdownMenuBox(
            expanded = expandedTipo,
            onExpandedChange = { expandedTipo = it }
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                value = tipoSeleccionado.nombreVisible,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tipo de objeto") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTipo) },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = expandedTipo,
                onDismissRequest = { expandedTipo = false }
            ) {
                TipoObjeto.entries.forEach { tipo ->
                    DropdownMenuItem(
                        text = { Text(tipo.nombreVisible) },
                        onClick = {
                            tipoSeleccionado = tipo
                            expandedTipo = false
                        }
                    )
                }
            }
        }

        ExposedDropdownMenuBox(
            expanded = expandedRareza,
            onExpandedChange = { expandedRareza = it }
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                value = rarezaSeleccionada.nombreVisible,
                onValueChange = {},
                readOnly = true,
                label = { Text("Rareza") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedRareza) },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = expandedRareza,
                onDismissRequest = { expandedRareza = false }
            ) {
                RarezaObjeto.entries.forEach { rareza ->
                    DropdownMenuItem(
                        text = { Text(rareza.nombreVisible) },
                        onClick = {
                            rarezaSeleccionada = rareza
                            expandedRareza = false
                        }
                    )
                }
            }
        }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = descripcion,
            onValueChange = {
                descripcion = it
                errorDescripcion = null
            },
            label = { Text("Descripción") },
            minLines = 3,
            isError = errorDescripcion != null,
            supportingText = { errorDescripcion?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = requerimientos,
            onValueChange = { requerimientos = it },
            label = { Text("Requerimientos (opcional)") },
            placeholder = { Text("Ej. Fuerza 13, ser mago...") }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Requiere sintonización")
            Switch(
                checked = requiereSintonizacion,
                onCheckedChange = { requiereSintonizacion = it }
            )
        }

        val personajeActual = personajes.find { it.id == personajeSeleccionadoId }
        ExposedDropdownMenuBox(
            expanded = expandedPersonaje,
            onExpandedChange = { expandedPersonaje = it }
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                value = personajeActual?.nombre ?: "Sin asignar",
                onValueChange = {},
                readOnly = true,
                label = { Text("Personaje que lo lleva") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPersonaje) },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = expandedPersonaje,
                onDismissRequest = { expandedPersonaje = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Sin asignar") },
                    onClick = {
                        personajeSeleccionadoId = null
                        equipado = false
                        expandedPersonaje = false
                    }
                )
                personajes.forEach { personaje ->
                    DropdownMenuItem(
                        text = { Text(personaje.nombre) },
                        onClick = {
                            personajeSeleccionadoId = personaje.id
                            expandedPersonaje = false
                        }
                    )
                }
            }
        }

        if (personajeSeleccionadoId != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Equipado actualmente")
                Switch(
                    checked = equipado,
                    onCheckedChange = { equipado = it }
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                modifier = Modifier.weight(1f),
                value = cantidad,
                onValueChange = {
                    cantidad = it
                    errorCantidad = null
                },
                label = { Text("Cantidad") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                isError = errorCantidad != null,
                supportingText = { errorCantidad?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
            )
            OutlinedTextField(
                modifier = Modifier.weight(1f),
                value = peso,
                onValueChange = {
                    peso = it
                    errorPeso = null
                },
                label = { Text("Peso (lb)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                isError = errorPeso != null,
                supportingText = { errorPeso?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
            )
            OutlinedTextField(
                modifier = Modifier.weight(1f),
                value = valorOro,
                onValueChange = {
                    valorOro = it
                    errorValorOro = null
                },
                label = { Text("Valor (po)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                isError = errorValorOro != null,
                supportingText = { errorValorOro?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
            )
        }

        HorizontalDivider()

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tiene cargas",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Switch(
                checked = tieneCargas,
                onCheckedChange = { tieneCargas = it }
            )
        }

        if (tieneCargas) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = cargasMaximas,
                    onValueChange = {
                        cargasMaximas = it
                        errorCargasMaximas = null
                    },
                    label = { Text("Cargas máx.") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    isError = errorCargasMaximas != null,
                    supportingText = { errorCargasMaximas?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = cargasActuales,
                    onValueChange = {
                        cargasActuales = it
                        errorCargasActuales = null
                    },
                    label = { Text("Cargas act.") },
                    placeholder = { Text(cargasMaximas) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    isError = errorCargasActuales != null,
                    supportingText = { errorCargasActuales?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
            }
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = recuperacionCargas,
                onValueChange = { recuperacionCargas = it },
                label = { Text("Recuperación (opcional)") },
                placeholder = { Text("Ej. 1d6+1 al amanecer") },
                singleLine = true
            )
        }

        if (tipoSeleccionado == TipoObjeto.ARMA) {
            HorizontalDivider()

            Text(
                text = "Propiedades de arma",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = dadoDanio,
                    onValueChange = {
                        dadoDanio = it
                        errorDadoDanio = null
                    },
                    label = { Text("Dado de daño") },
                    placeholder = { Text("Ej. 1d8") },
                    singleLine = true,
                    isError = errorDadoDanio != null,
                    supportingText = { errorDadoDanio?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = danioVersatil,
                    onValueChange = {
                        danioVersatil = it
                        errorDanioVersatil = null
                    },
                    label = { Text("Versátil (opc.)") },
                    placeholder = { Text("Ej. 1d10") },
                    singleLine = true,
                    isError = errorDanioVersatil != null,
                    supportingText = { errorDanioVersatil?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
            }

            ExposedDropdownMenuBox(
                expanded = expandedTipoDanio,
                onExpandedChange = { expandedTipoDanio = it }
            ) {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                    value = tipoDanioSeleccionado.nombreVisible,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de daño") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTipoDanio) },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )
                ExposedDropdownMenu(
                    expanded = expandedTipoDanio,
                    onDismissRequest = { expandedTipoDanio = false }
                ) {
                    TipoDanio.entries.forEach { tipoDanio ->
                        DropdownMenuItem(
                            text = { Text(tipoDanio.nombreVisible) },
                            onClick = {
                                tipoDanioSeleccionado = tipoDanio
                                expandedTipoDanio = false
                            }
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = bonificadorAtaque,
                    onValueChange = {
                        bonificadorAtaque = it
                        errorBonificadorAtaque = null
                    },
                    label = { Text("Bon. ataque") },
                    placeholder = { Text("0") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    isError = errorBonificadorAtaque != null,
                    supportingText = { errorBonificadorAtaque?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = bonificadorDanio,
                    onValueChange = {
                        bonificadorDanio = it
                        errorBonificadorDanio = null
                    },
                    label = { Text("Bon. daño") },
                    placeholder = { Text("0") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    isError = errorBonificadorDanio != null,
                    supportingText = { errorBonificadorDanio?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = alcanceNormal,
                    onValueChange = {
                        alcanceNormal = it
                        errorAlcanceNormal = null
                    },
                    label = { Text("Alcance (pies)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    isError = errorAlcanceNormal != null,
                    supportingText = { errorAlcanceNormal?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = alcanceLargo,
                    onValueChange = {
                        alcanceLargo = it
                        errorAlcanceLargo = null
                    },
                    label = { Text("Alcance largo") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    isError = errorAlcanceLargo != null,
                    supportingText = { errorAlcanceLargo?.let { Text(text = it, color = MaterialTheme.colorScheme.error) } }
                )
            }

            Text(
                text = "Cualidades",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                CualidadArma.entries.forEach { cualidad ->
                    val seleccionada = cualidad in cualidadesSeleccionadas
                    FilterChip(
                        selected = seleccionada,
                        onClick = {
                            cualidadesSeleccionadas = if (seleccionada) {
                                cualidadesSeleccionadas - cualidad
                            } else {
                                cualidadesSeleccionadas + cualidad
                            }
                        },
                        label = { Text(cualidad.nombreVisible) }
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
        ) {
            TextButton(onClick = onCancelarClick) {
                Text("Cancelar")
            }

            Button(
                onClick = {
                    errorNombre = ObjetoFormValidator.validarNombre(nombre)
                    errorDescripcion = ObjetoFormValidator.validarDescripcion(descripcion)
                    errorCantidad = ObjetoFormValidator.validarCantidad(cantidad)
                    errorPeso = ObjetoFormValidator.validarDecimalOpcional(peso)
                    errorValorOro = ObjetoFormValidator.validarDecimalOpcional(valorOro)

                    if (tieneCargas) {
                        errorCargasMaximas = ObjetoFormValidator.validarCargasMaximas(cargasMaximas)
                        val cargasActTexto = cargasActuales.ifBlank { cargasMaximas }
                        errorCargasActuales = ObjetoFormValidator.validarCargasActuales(cargasActTexto, cargasMaximas)
                    } else {
                        errorCargasMaximas = null
                        errorCargasActuales = null
                    }

                    if (tipoSeleccionado == TipoObjeto.ARMA) {
                        errorDadoDanio = ObjetoFormValidator.validarDadoDanio(dadoDanio)
                        errorDanioVersatil = ObjetoFormValidator.validarDadoOpcional(danioVersatil)
                        errorBonificadorAtaque = ObjetoFormValidator.validarEnteroOpcional(bonificadorAtaque, permitirNegativos = true)
                        errorBonificadorDanio = ObjetoFormValidator.validarEnteroOpcional(bonificadorDanio, permitirNegativos = true)
                        errorAlcanceNormal = ObjetoFormValidator.validarEnteroOpcional(alcanceNormal)
                        errorAlcanceLargo = ObjetoFormValidator.validarEnteroOpcional(alcanceLargo)
                    } else {
                        errorDadoDanio = null
                        errorDanioVersatil = null
                        errorBonificadorAtaque = null
                        errorBonificadorDanio = null
                        errorAlcanceNormal = null
                        errorAlcanceLargo = null
                    }

                    val sinErrores = listOf(
                        errorNombre,
                        errorDescripcion,
                        errorCantidad,
                        errorPeso,
                        errorValorOro,
                        errorCargasMaximas,
                        errorCargasActuales,
                        errorDadoDanio,
                        errorDanioVersatil,
                        errorBonificadorAtaque,
                        errorBonificadorDanio,
                        errorAlcanceNormal,
                        errorAlcanceLargo
                    ).all { it == null }

                    if (sinErrores) {
                        val cargasFinal = if (tieneCargas) {
                            val max = cargasMaximas.toInt()
                            val act = cargasActuales.ifBlank { cargasMaximas }.toInt()
                            CargasObjeto(
                                maximas = max,
                                actuales = act,
                                recuperacion = recuperacionCargas.trim()
                            )
                        } else {
                            null
                        }

                        val armaFinal = if (tipoSeleccionado == TipoObjeto.ARMA) {
                            PropiedadesArma(
                                dadoDanio = dadoDanio.trim(),
                                tipoDanio = tipoDanioSeleccionado,
                                cualidades = cualidadesSeleccionadas.toList(),
                                danioVersatil = danioVersatil.trim().ifBlank { null },
                                bonificadorAtaque = bonificadorAtaque.toIntOrNull() ?: 0,
                                bonificadorDanio = bonificadorDanio.toIntOrNull() ?: 0,
                                alcanceNormal = alcanceNormal.toIntOrNull(),
                                alcanceLargo = alcanceLargo.toIntOrNull()
                            )
                        } else {
                            null
                        }

                        onSaveClick(
                            Objeto(
                                id = objetoInicial?.id ?: 0,
                                nombre = nombre.trim(),
                                tipo = tipoSeleccionado,
                                descripcion = descripcion.trim(),
                                requerimientos = requerimientos.trim(),
                                requiereSintonizacion = requiereSintonizacion,
                                cargas = cargasFinal,
                                propiedadesArma = armaFinal,
                                rareza = rarezaSeleccionada,
                                peso = peso.replace(",", ".").toDoubleOrNull() ?: 0.0,
                                valorOro = valorOro.replace(",", ".").toDoubleOrNull() ?: 0.0,
                                cantidad = cantidad.toInt(),
                                equipado = if (personajeSeleccionadoId != null) equipado else false,
                                personajeId = personajeSeleccionadoId
                            )
                        )
                    }
                }
            ) {
                Text("Guardar")
            }
        }
    }
}
