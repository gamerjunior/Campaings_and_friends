package com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campaingsandfriends.model.Personaje
import com.example.campaingsandfriends.ui.theme.Primario

@Composable
fun HechizosScreen(
    personaje: Personaje,
    modifier: Modifier = Modifier
) {
    val slots = personaje.slotsMaximos
    val slotsValidos = slots.mapIndexedNotNull { nivelConjuro, maxSlots ->
        if (nivelConjuro > 0 && maxSlots > 0) nivelConjuro to maxSlots else null
    }

    if (!personaje.esLanzadorDeConjuros || slotsValidos.isEmpty()) {
        Text(
            text = "Este personaje no es un lanzador de conjuros.",
            fontSize = 16.sp,
            modifier = modifier.padding(16.dp)
        )
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentPadding = PaddingValues(bottom = 80.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Text(
                    text = "Espacios de Conjuro (Slots):",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }
            items(slotsValidos.size) { index ->
                val (nivelConjuro, maxSlots) = slotsValidos[index]
                val actuales = personaje.obtenerSlotsActualesPorNivel(nivelConjuro)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Primario)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Nivel $nivelConjuro",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$actuales / $maxSlots disponibles",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}
