package com.example.campaingsandfriends.ui.screen.CampaniaScreenPackage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.ui.components.CardPersonaje

@Composable
fun ListaPersonajesCampania(
    personajes: List<Personaje>,
    onPersonajeClick: (Long) -> Unit = {},
    onEditarClick: (Long) -> Unit = {},
    onBorrarClick: (Long) -> Unit = {}
){
    if (personajes.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("No hay personajes asignados a esta campaña.")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(personajes.size) { index ->
                CardPersonaje(
                    modifier = Modifier,
                    personaje = personajes[index],
                    onClick = onPersonajeClick,
                    onEditarClick = onEditarClick,
                    onBorrarClick = onBorrarClick
                )
            }
        }
    }
}