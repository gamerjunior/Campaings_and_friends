package com.example.campaingsandfriends.ui.screen.ObjetoScreenPackage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campaingsandfriends.model.Objeto
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.model.RarezaObjeto
import com.example.campaingsandfriends.model.TipoObjeto
import com.example.campaingsandfriends.ui.components.CardObjeto

@Composable
fun ObjetosScreen(
    modifier: Modifier = Modifier,
    objetos: List<Objeto>,
    personajes: List<Personaje> = emptyList(),
    onObjetoClick: (Long) -> Unit = {},
    onEditarObjetoClick: (Long) -> Unit = {},
    onBorrarObjetoClick: (Long) -> Unit = {},
    onNuevoObjetoClick: () -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        if (objetos.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay objetos guardados todavía.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(objetos, key = { it.id }) { objeto ->
                    val nombrePortador = objeto.personajeId?.let { id ->
                        personajes.find { it.id == id }?.nombre
                    }
                    CardObjeto(
                        objeto = objeto,
                        nombrePersonaje = nombrePortador,
                        onClick = onObjetoClick,
                        onEditarClick = onEditarObjetoClick,
                        onBorrarClick = onBorrarObjetoClick
                    )
                }
            }
        }

        NuevoObjetoCard(
            modifier = Modifier.padding(8.dp),
            onNuevoObjetoClick = onNuevoObjetoClick
        )
    }
}

@Composable
private fun NuevoObjetoCard(
    modifier: Modifier = Modifier,
    onNuevoObjetoClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        onClick = onNuevoObjetoClick
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Añadir nuevo objeto")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ObjetosScreenPreview() {
    ObjetosScreen(
        objetos = listOf(
            Objeto(
                id = 1,
                nombre = "Poción de curación",
                tipo = TipoObjeto.POCION,
                descripcion = "Recupera 2d4 + 2 puntos de golpe.",
                rareza = RarezaObjeto.COMUN,
                cantidad = 3
            )
        )
    )
}
