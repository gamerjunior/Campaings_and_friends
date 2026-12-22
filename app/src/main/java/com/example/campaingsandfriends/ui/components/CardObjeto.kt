package com.example.campaingsandfriends.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campaingsandfriends.R
import com.example.campaingsandfriends.model.CargasObjeto
import com.example.campaingsandfriends.model.CualidadArma
import com.example.campaingsandfriends.model.Objeto
import com.example.campaingsandfriends.model.PropiedadesArma
import com.example.campaingsandfriends.model.RarezaObjeto
import com.example.campaingsandfriends.model.TipoDanio
import com.example.campaingsandfriends.model.TipoObjeto
import com.example.campaingsandfriends.ui.theme.Primario

@Composable
fun CardObjeto(
    modifier: Modifier = Modifier,
    objeto: Objeto,
    nombrePersonaje: String? = null,
    onClick: (Long) -> Unit = {},
    onEditarClick: (Long) -> Unit = {},
    onBorrarClick: (Long) -> Unit = {},
    textoBorrar: String = "Borrar"
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Primario),
        onClick = { onClick(objeto.id) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = if (objeto.cantidad > 1) "${objeto.nombre} (x${objeto.cantidad})" else objeto.nombre,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "${objeto.tipo.nombreVisible} · ${objeto.rareza.nombreVisible}" +
                        if (objeto.equipado) " · Equipado" else "",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                objeto.propiedadesArma?.let { arma ->
                    val cualidadesTexto = if (arma.cualidades.isNotEmpty()) {
                        " · ${arma.cualidades.joinToString(", ") { it.nombreVisible }}"
                    } else {
                        ""
                    }
                    Text(
                        text = "Daño: ${arma.dadoDanio} (${arma.tipoDanio.nombreVisible})$cualidadesTexto",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                objeto.cargas?.let { cargas ->
                    val rec = if (cargas.recuperacion.isNotBlank()) " (${cargas.recuperacion})" else ""
                    Text(
                        text = "Cargas: $cargas$rec",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                if (objeto.requerimientos.isNotBlank() || objeto.requiereSintonizacion) {
                    val partes = buildList {
                        if (objeto.requiereSintonizacion) add("Sintonización")
                        if (objeto.requerimientos.isNotBlank()) add(objeto.requerimientos)
                    }
                    Text(
                        text = "Req.: ${partes.joinToString(" · ")}",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (nombrePersonaje != null) {
                    Text(
                        text = "Portador: $nombrePersonaje",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = objeto.descripcion,
                    fontSize = 13.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            var expanded by remember { mutableStateOf(false) }
            Box {
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_menu_open_24),
                        contentDescription = "Opciones"
                    )
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Editar") },
                        leadingIcon = {
                            Icon(
                                modifier = Modifier.size(20.dp),
                                painter = painterResource(id = R.drawable.edit),
                                contentDescription = "Editar"
                            )
                        },
                        onClick = {
                            expanded = false
                            onEditarClick(objeto.id)
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(textoBorrar) },
                        leadingIcon = {
                            Icon(
                                modifier = Modifier.size(20.dp),
                                painter = painterResource(id = R.drawable.baseline_delete_24),
                                contentDescription = textoBorrar
                            )
                        },
                        onClick = {
                            expanded = false
                            onBorrarClick(objeto.id)
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CardObjetoPreview() {
    CardObjeto(
        objeto = Objeto(
            id = 1,
            nombre = "Espada Flamígera",
            tipo = TipoObjeto.ARMA,
            descripcion = "Una hoja envuelta en llamas al pronunciar su palabra de mando.",
            requerimientos = "Competencia con espadas largas",
            requiereSintonizacion = true,
            cargas = CargasObjeto(maximas = 3, actuales = 2, recuperacion = "al amanecer"),
            propiedadesArma = PropiedadesArma(
                dadoDanio = "1d8",
                tipoDanio = TipoDanio.CORTANTE,
                cualidades = listOf(CualidadArma.VERSATIL, CualidadArma.MAGICA),
                danioVersatil = "1d10"
            ),
            rareza = RarezaObjeto.RARO,
            equipado = true
        ),
        nombrePersonaje = "Saúl"
    )
}
