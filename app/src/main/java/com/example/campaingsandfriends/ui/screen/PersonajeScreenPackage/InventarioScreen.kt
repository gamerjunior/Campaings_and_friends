package com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campaingsandfriends.model.Objeto
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.ui.components.CardObjeto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventarioScreen(
    personaje: Personaje,
    modifier: Modifier = Modifier,
    objetosDisponibles: List<Objeto> = emptyList(),
    onNuevoObjetoClick: () -> Unit = {},
    onEditarObjetoClick: (Long) -> Unit = {},
    onQuitarObjetoClick: (Long) -> Unit = {},
    onAsignarObjetoExistente: (Long) -> Unit = {},
    onToggleEquipadoClick: (Objeto) -> Unit = {}
) {
    var expandedAsignar by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentPadding = PaddingValues(bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Objetos que lleva encima:",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onNuevoObjetoClick
                ) {
                    Text("Crear y añadir objeto")
                }

                if (objetosDisponibles.isNotEmpty()) {
                    ExposedDropdownMenuBox(
                        expanded = expandedAsignar,
                        onExpandedChange = { expandedAsignar = it }
                    ) {
                        OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                            value = "Añadir objeto existente...",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Desde la base de datos") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedAsignar) },
                            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                        )
                        ExposedDropdownMenu(
                            expanded = expandedAsignar,
                            onDismissRequest = { expandedAsignar = false }
                        ) {
                            objetosDisponibles.forEach { objeto ->
                                DropdownMenuItem(
                                    text = { Text("${objeto.nombre} (${objeto.tipo.nombreVisible})") },
                                    onClick = {
                                        expandedAsignar = false
                                        onAsignarObjetoExistente(objeto.id)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        if (personaje.objetos.isEmpty()) {
            item {
                Text(
                    text = "Este personaje no lleva ningún objeto.",
                    fontSize = 15.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        } else {
            items(personaje.objetos, key = { it.id }) { objeto ->
                CardObjeto(
                    objeto = objeto,
                    onClick = { onToggleEquipadoClick(objeto) },
                    onEditarClick = onEditarObjetoClick,
                    onBorrarClick = onQuitarObjetoClick,
                    textoBorrar = "Quitar"
                )
            }
        }
    }
}
