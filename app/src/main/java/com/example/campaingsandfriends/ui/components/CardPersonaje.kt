package com.example.campaingsandfriends.ui.components

import androidx.compose.foundation.Image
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
import com.example.campaingsandfriends.model.CatalogoRazas
import com.example.campaingsandfriends.model.ClaseDnd
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.model.PuntosDeVida
import com.example.campaingsandfriends.ui.theme.Primario

@Composable
fun CardPersonaje(
    modifier: Modifier = Modifier,
    personaje: Personaje,
    onClick: (Long) -> Unit,
    onEditarClick: (Long) -> Unit = {},
    onBorrarClick: (Long) -> Unit = {}
){
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Primario),
        onClick = { onClick(personaje.id) }
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                modifier = Modifier.size(60.dp),
                painter = painterResource(R.drawable.image_mokup),
                contentDescription = "Imagen personaje",
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = personaje.nombre,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Nivel: ${personaje.nivel}  |  Raza: ${personaje.raza.nombreVisible}",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Clase: ${personaje.clase.nombreVisible}" +
                            if (personaje.subclase != null) " (${personaje.subclase.nombreVisible})" else "",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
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
                            onEditarClick(personaje.id)
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Borrar") },
                        leadingIcon = {
                            Icon(
                                modifier = Modifier.size(20.dp),
                                painter = painterResource(id = R.drawable.baseline_delete_24),
                                contentDescription = "Borrar"
                            )
                        },
                        onClick = {
                            expanded = false
                            onBorrarClick(personaje.id)
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CardPersonajePreview(){
    CardPersonaje(
        modifier = Modifier,
        Personaje(
            nombre = "saúl",
            raza = CatalogoRazas.HUMANO,
            clase = ClaseDnd.GUERRERO,
            nivel = 10,
            vida = PuntosDeVida(
                maximos = 10,
                actuales = 10,
                temporales = 0
            ),
            id = 1
        ),
        onClick = {},
        onEditarClick = {},
        onBorrarClick = {}
    )
}