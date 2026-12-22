package com.example.campaingsandfriends

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.campaingsandfriends.ui.navegacion.BottomBar
import com.example.campaingsandfriends.ui.navegacion.TopBar
import com.example.campaingsandfriends.ui.theme.CampaingsAndFriendsTheme
import androidx.navigation.compose.rememberNavController
import com.example.campaingsandfriends.ui.navegacion.AppNavHost
import com.example.campaingsandfriends.viewmodel.CampaniaViewModel
import com.example.campaingsandfriends.viewmodel.ObjetoViewModel
import com.example.campaingsandfriends.viewmodel.PersonajeViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val personajeViewModel: PersonajeViewModel = viewModel()
            val campaniaViewModel: CampaniaViewModel = viewModel()
            val objetoViewModel: ObjetoViewModel = viewModel()

            var nombrePersonajeSeleccionado by remember { mutableStateOf("") }
            var nombreCampaniaSeleccionado by remember { mutableStateOf("") }
            CampaingsAndFriendsTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                        topBar = {
                            TopBar(
                                navController = navController,
                                nombrePersonaje = nombrePersonajeSeleccionado,
                                nombreCamapania = nombreCampaniaSeleccionado
                            )
                        },
                        bottomBar = {BottomBar(navController = navController)}
                ) { innerPadding ->
                    AppNavHost(
                        navController = navController,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        personajeViewModel = personajeViewModel,
                        campaniaViewModel = campaniaViewModel,
                        objetoViewModel = objetoViewModel,
                        onPersonajeCargado = {nombre ->
                            nombrePersonajeSeleccionado = nombre
                        }
                    )

                }
            }
        }
    }
}

