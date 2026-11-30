package com.example.campaingsandfriends.ui.screen.CampaniaScreenPackage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campaingsandfriends.model.Campania

@Composable
fun CampaniaScreen(
    campania: Campania
){
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Top
    ) {
        DatoCampania("Campaña: ${campania.nombre}")
        DatoCampania("Master: ${campania.master}")
        DatoCampania("Número de jugadores: ${campania.Njugadores}")
        DatoCampania("Número de sesiones: ${campania.Nsesiones}")

        Text(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .align(Alignment.CenterHorizontally),
            text = "Anotaciones"
        )

        anotacionesList(
            modifier = Modifier.weight(1f),
            anotaciones = campania.anotaciones
        )
    }
}
