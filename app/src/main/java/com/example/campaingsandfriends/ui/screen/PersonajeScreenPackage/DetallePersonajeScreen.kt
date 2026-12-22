package com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campaingsandfriends.R
import com.example.campaingsandfriends.model.Objeto
import com.example.campaingsandfriends.model.Personaje

@Composable
fun DetallePersonajeScreen(
    modifier: Modifier = Modifier,
    personaje: Personaje,
    objetosDisponibles: List<Objeto> = emptyList(),
    onPersonajeCargado: (String) -> Unit = {},
    onAtributoClick: (nombreAtributo: String, valor: Int) -> Unit = { _, _ -> },
    onDadoClick: (caras: Int) -> Unit = {},
    onNuevoObjetoClick: () -> Unit = {},
    onEditarObjetoClick: (Long) -> Unit = {},
    onQuitarObjetoClick: (Long) -> Unit = {},
    onAsignarObjetoExistente: (Long) -> Unit = {},
    onToggleEquipadoClick: (Objeto) -> Unit = {}
) {
    LaunchedEffect(personaje.nombre) {
        onPersonajeCargado(personaje.nombre)
    }

    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Atributos", "Habilidades", "Rasgos", "Conjuros", "Objetos")

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
            ) {
                Box(
                    modifier = Modifier.size(128.dp),
                ) {
                    Text(
                        text = "Iniciativa",
                        fontSize = 25.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                    Text(
                        text = "\n\n\n${personaje.atributosFinales.obtenerModificador(personaje.atributosFinales.destreza)}",
                        fontSize = 25.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                Image(
                    modifier = Modifier.size(128.dp),
                    painter = painterResource(R.drawable.image_mokup),
                    contentDescription = "Imagen personaje"
                )
                Box(
                    modifier = Modifier.size(128.dp),
                ) {
                    Text(
                        text = "Velocidad",
                        fontSize = 25.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                    Text(
                        text = "\n\n\n${personaje.velocidad}",
                        fontSize = 25.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Vida: ${personaje.vida.actuales}/${personaje.vida.maximos}",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )

                Text(
                    text = "Armadura: ",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            PrimaryScrollableTabRow(
                selectedTabIndex = selectedTabIndex,
                edgePadding = 0.dp
            ) {
                tabs.forEachIndexed { index, titulo ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = {
                            Text(
                                text = titulo,
                                fontSize = 15.sp,
                                color = Color.Black
                            )
                        }
                    )
                }
            }

            when (selectedTabIndex) {
                0 -> AtributosScreen(
                    personaje = personaje,
                    modifier = Modifier.weight(1f),
                    onAtributoClick = onAtributoClick
                )
                1 -> HabilidadesScreen(personaje = personaje, modifier = Modifier.weight(1f))
                2 -> RasgosScreen(personaje = personaje, modifier = Modifier.weight(1f))
                3 -> HechizosScreen(personaje = personaje, modifier = Modifier.weight(1f))
                4 -> InventarioScreen(
                    personaje = personaje,
                    modifier = Modifier.weight(1f),
                    objetosDisponibles = objetosDisponibles,
                    onNuevoObjetoClick = onNuevoObjetoClick,
                    onEditarObjetoClick = onEditarObjetoClick,
                    onQuitarObjetoClick = onQuitarObjetoClick,
                    onAsignarObjetoExistente = onAsignarObjetoExistente,
                    onToggleEquipadoClick = onToggleEquipadoClick
                )
            }
        }

        DesplegableFAB(
            onDadoSelected = onDadoClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)

        )
    }
}

@Composable
fun DesplegableFAB(
    onDadoSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val dados = listOf(4, 6, 8, 10, 12, 20, 100)

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (expanded) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                dados.forEach { caras ->
                    SmallFloatingActionButton(
                        onClick = {
                            expanded = false
                            onDadoSelected(caras)
                        },
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "d$caras",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { expanded = !expanded }
        ) {
            Icon(
                painter = painterResource(R.drawable.dado_20),
                contentDescription = "Desplegar dados"
            )
        }
    }
}

