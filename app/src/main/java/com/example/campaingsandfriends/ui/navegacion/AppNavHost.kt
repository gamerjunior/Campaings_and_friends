package com.example.campaingsandfriends.ui.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.campaingsandfriends.ui.screen.CampaniaScreenPackage.CampaniaFormScreen
import com.example.campaingsandfriends.ui.screen.DadoScreen
import com.example.campaingsandfriends.ui.screen.CampaniaScreenPackage.DetalleCampaniaScreen
import com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage.DetallePersonajeScreen
import com.example.campaingsandfriends.ui.screen.HomeScreen
import com.example.campaingsandfriends.ui.screen.PerfilScreen
import com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage.PersonajeFormScreen
import com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage.PersonajesScreen
import com.example.campaingsandfriends.viewmodel.CCViewModel

object Rutas {

    const val HOME = "home"
    const val DETALLEPERSONAJE = "detallePersonaje/{personajeId}"
    const val PERFIL = "perfil"
    const val DETALLECAMPANIA = "detalleCampania/{campaniaId}"
    const val DADOS = "dados"
    const val PERSONAJES = "personajes"

    const val NUEVA_CAMPANIA = "nueva-campania"
    const val EDITAR_CAMPANIA = "editar-campania/{campaniaId}"

    const val NUEVO_PERSONAJE = "nuevo-personaje"
    const val EDITAR_PERSONAJE = "editar-personaje/{personajeId}"

    fun detalleCampaniaConId(campaniaId: Long) = "detalleCampania/$campaniaId"

    fun detallePersonajeConId(personajeId: Long) = "detallePersonaje/$personajeId"

    fun formularioCampaniaConId(campaniaId: Long) = "editar-campania/$campaniaId"

    fun formularioPersonajeConId(personajeId: Long) = "editar-personaje/$personajeId"
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier,
    onPersonajeCargado: (String) -> Unit,
    viewModel: CCViewModel = viewModel()
) {
    val listacampanias by viewModel.listacampanias.collectAsStateWithLifecycle()
    val listapersonajes by viewModel.listapersonajes.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.HOME,
        modifier = modifier
    ) {
        composable(Rutas.HOME) {
            HomeScreen(
                modifier = Modifier,
                campanias = listacampanias,
                onCampaniaListClick = {
                    navController.navigate(Rutas.detalleCampaniaConId(it))
                },
                onNuevaCampaniaClick = { navController.navigate(Rutas.NUEVA_CAMPANIA) },
                onBorrarCampaniaClick = { id ->
                    viewModel.eliminarCampanias(id)
                }
            )
        }
        composable(
            Rutas.DETALLECAMPANIA,
            arguments = listOf(navArgument("campaniaId") { type = NavType.LongType })
        ) { arg ->
            val campaniaId = arg.arguments?.getLong("campaniaId")
            DetalleCampaniaScreen(
                modifier = Modifier,
                campania = listacampanias.find { it.id == campaniaId }!!,
                personajes = listapersonajes.filter { it.campaniaId == campaniaId },
                onPersonajeClick = { personajeId ->
                    navController.navigate(Rutas.detallePersonajeConId(personajeId))
                }
            )
        }

        composable(Rutas.PERSONAJES) {
            PersonajesScreen(
                modifier = Modifier,
                personajes = listapersonajes,
                onPersonajeClick = { navController.navigate(Rutas.detallePersonajeConId(it)) },
                onNuevoPersonajeClick = { navController.navigate(Rutas.NUEVO_PERSONAJE) },
                onEditarPersonajeClick = {
                    navController.navigate(Rutas.formularioPersonajeConId(it))
                },
                onBorrarPersonajeClick = { id ->
                    viewModel.eliminarPersonaje(id)
                },
            )
        }

        composable(Rutas.DADOS) {
            DadoScreen(
                modifier = Modifier
            )
        }
        composable(
            route = Rutas.DETALLEPERSONAJE,
            arguments = listOf(navArgument("personajeId") { type = NavType.LongType })
        ) { arg ->
            val personajeId = arg.arguments?.getLong("personajeId")
            val personaje = listapersonajes.find { it.id == personajeId }
            if (personaje != null) {
                DetallePersonajeScreen(
                    modifier = Modifier,
                    personaje = personaje,
                    onPersonajeCargado = onPersonajeCargado,
                    onAtributoClick = { nombreAtributo, valor ->
                        viewModel.registrarTiradaAtributo(personaje, nombreAtributo, valor)
                    },
                    onDadoClick = { caras ->
                        viewModel.registrarTiradaDado(personaje, caras)
                    }
                )
            }
        }
        composable(Rutas.PERFIL) {
            PerfilScreen(
                modifier = Modifier
            )
        }

        composable(Rutas.NUEVA_CAMPANIA) {
            CampaniaFormScreen(
                modifier = Modifier,
                campaniaInicial = null,
                onSaveClick = { nuevaCampania ->
                    viewModel.agregarCampania(nuevaCampania)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }

        composable(
            Rutas.EDITAR_CAMPANIA,
            arguments = listOf(navArgument("campaniaId") { type = NavType.LongType })
        ) { arg ->
            CampaniaFormScreen(
                modifier = Modifier,
                onSaveClick = { campaniaActualizada ->
                    viewModel.actualizarCampania(campaniaActualizada)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() },
                campaniaInicial = listacampanias.find { it.id == arg.arguments?.getLong("campaniaId") }!!
            )
        }

        composable(Rutas.NUEVO_PERSONAJE) {
            PersonajeFormScreen(
                modifier = Modifier,
                personajeInicial = null,
                campanias = listacampanias,
                onSaveClick = { nuevoPersonaje ->
                    viewModel.agregarPersonaje(nuevoPersonaje)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }

        composable(
            Rutas.EDITAR_PERSONAJE,
            arguments = listOf(navArgument("personajeId") { type = NavType.LongType })
        ) { arg ->
            PersonajeFormScreen(
                modifier = Modifier,
                personajeInicial = listapersonajes.find { it.id == arg.arguments?.getLong("personajeId") },
                campanias = listacampanias,
                onSaveClick = { personajeActualizado ->
                    viewModel.actualizarPersonaje(personajeActualizado)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }
    }
}
