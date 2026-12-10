package com.example.campaingsandfriends.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campaingsandfriends.R
import com.example.campaingsandfriends.model.Campania
import com.example.campaingsandfriends.ui.theme.Primario

@Composable
fun CardCampania(
    modifier: Modifier = Modifier,
    campania: Campania,
    onClick: (Long) -> Unit,
    onBorrarClick: (Long) -> Unit = {}
){
    Card(
        modifier = modifier.size(370.dp),
        onClick = { onClick(campania.id) },
        colors = CardDefaults.cardColors(
            containerColor = Primario
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            IconButton(
                onClick = { onBorrarClick(campania.id) },
                modifier = Modifier.align(Alignment.TopEnd).padding(4.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_delete_24),
                    contentDescription = "Eliminar campaña"
                )
            }

            Column(
                Modifier
                    .fillMaxSize()
                    .padding(10.dp)
                    .align(Alignment.Center),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Image(
                    modifier = Modifier.align(Alignment.CenterHorizontally).size(64.dp),
                    painter = painterResource(R.drawable.image_mokup),
                    contentDescription = "Imagen campaña"
                )

                Text(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    text = campania.nombre,
                )

                Row(
                    Modifier.align(Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        modifier = Modifier.size(64.dp),
                        painter = painterResource(R.drawable.group),
                        contentDescription = "Imagen jugadores",
                    )
                    Text(
                        modifier = Modifier.align(Alignment.CenterVertically),
                        text = ": ${campania.Njugadores}"
                    )

                    Spacer(Modifier.width(50.dp))

                    Image(
                        modifier = Modifier.size(64.dp),
                        painter = painterResource(R.drawable.image_mokup),
                        contentDescription = "Imagen sesiones",
                    )
                    Text(
                        modifier = Modifier.align(Alignment.CenterVertically),
                        text = ": ${campania.Nsesiones}"
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CardCampaniaPreview(){
    CardCampania(modifier = Modifier,
        campania = Campania(
            nombre = "camapña de prueba",
            master = "saúl",
            Njugadores = 2,
            jugadores = arrayListOf("zaida","leo") ,
            anotaciones = arrayListOf("primera sesion:nada","segunda sesion:nada"),
            Nsesiones = 3,
            id = 1
        ),
        onClick = {})
}