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
import com.example.campaingsandfriends.ui.screen.CampaniaScreenPackage.DetalleCampaniaScreen
import com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage.DetallePersonajeScreen
import com.example.campaingsandfriends.ui.screen.HomeScreen
import com.example.campaingsandfriends.ui.screen.PerfilScreen
import com.example.campaingsandfriends.ui.screen.ObjetoScreenPackage.ObjetoFormScreen
import com.example.campaingsandfriends.ui.screen.ObjetoScreenPackage.ObjetosScreen
import com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage.PersonajeFormScreen
import com.example.campaingsandfriends.ui.screen.PersonajeScreenPackage.PersonajesScreen
import com.example.campaingsandfriends.viewmodel.CampaniaViewModel
import com.example.campaingsandfriends.viewmodel.ObjetoViewModel
import com.example.campaingsandfriends.viewmodel.PersonajeViewModel

object Rutas {

    const val HOME = "home"
    const val DETALLEPERSONAJE = "detallePersonaje/{personajeId}"
    const val PERFIL = "perfil"
    const val DETALLECAMPANIA = "detalleCampania/{campaniaId}"
    const val PERSONAJES = "personajes"

    const val NUEVA_CAMPANIA = "nueva-campania"
    const val EDITAR_CAMPANIA = "editar-campania/{campaniaId}"

    const val NUEVO_PERSONAJE = "nuevo-personaje"
    const val EDITAR_PERSONAJE = "editar-personaje/{personajeId}"

    const val OBJETOS = "objetos"
    const val NUEVO_OBJETO = "nuevo-objeto?personajeId={personajeId}"
    const val EDITAR_OBJETO = "editar-objeto/{objetoId}"

    fun detalleCampaniaConId(campaniaId: Long) = "detalleCampania/$campaniaId"

    fun detallePersonajeConId(personajeId: Long) = "detallePersonaje/$personajeId"

    fun formularioCampaniaConId(campaniaId: Long) = "editar-campania/$campaniaId"

    fun formularioPersonajeConId(personajeId: Long) = "editar-personaje/$personajeId"

    fun nuevoObjeto(personajeId: Long? = null) =
        if (personajeId != null) "nuevo-objeto?personajeId=$personajeId" else "nuevo-objeto"

    fun formularioObjetoConId(objetoId: Long) = "editar-objeto/$objetoId"
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier,
    onPersonajeCargado: (String) -> Unit,
    personajeViewModel: PersonajeViewModel = viewModel(),
    campaniaViewModel: CampaniaViewModel = viewModel(),
    objetoViewModel: ObjetoViewModel = viewModel()
) {
    val listacampanias by campaniaViewModel.listacampanias.collectAsStateWithLifecycle()
    val listapersonajes by personajeViewModel.listapersonajes.collectAsStateWithLifecycle()
    val listaobjetos by objetoViewModel.listaObjetos.collectAsStateWithLifecycle()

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
                    campaniaViewModel.eliminarCampanias(id)
                }
            )
        }
        composable(
            Rutas.DETALLECAMPANIA,
            arguments = listOf(navArgument("campaniaId") { type = NavType.LongType })
        ) { arg ->
            val campaniaId = arg.arguments?.getLong("campaniaId")
            val campania = listacampanias.find { it.id == campaniaId }
            if (campania != null) {
                DetalleCampaniaScreen(
                    modifier = Modifier,
                    campania = campania,
                    personajes = listapersonajes.filter { it.campaniaId == campaniaId },
                    onPersonajeClick = { personajeId ->
                        navController.navigate(Rutas.detallePersonajeConId(personajeId))
                    }
                )
            }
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
                    personajeViewModel.eliminarPersonaje(id)
                },
            )
        }

        composable(
            route = Rutas.DETALLEPERSONAJE,
            arguments = listOf(navArgument("personajeId") { type = NavType.LongType })
        ) { arg ->
            val personajeId = arg.arguments?.getLong("personajeId")
            val personaje = listapersonajes.find { it.id == personajeId }
            if (personaje != null) {
                val personajeConObjetos = personaje.copy(
                    objetos = listaobjetos.filter { it.personajeId == personaje.id }
                )
                DetallePersonajeScreen(
                    modifier = Modifier,
                    personaje = personajeConObjetos,
                    objetosDisponibles = listaobjetos.filter { it.personajeId == null },
                    onPersonajeCargado = onPersonajeCargado,
                    onAtributoClick = { nombreAtributo, valor ->
                        val registro = personajeViewModel.registrarTiradaAtributo(personajeConObjetos, nombreAtributo, valor)
                        personajeConObjetos.campaniaId?.let { campaniaId ->
                            campaniaViewModel.registrarTirada(campaniaId, registro)
                        }
                    },
                    onDadoClick = { caras ->
                        val registro = personajeViewModel.registrarTiradaDado(personajeConObjetos, caras)
                        personajeConObjetos.campaniaId?.let { campaniaId ->
                            campaniaViewModel.registrarTirada(campaniaId, registro)
                        }
                    },
                    onNuevoObjetoClick = {
                        navController.navigate(Rutas.nuevoObjeto(personaje.id))
                    },
                    onEditarObjetoClick = { objetoId ->
                        navController.navigate(Rutas.formularioObjetoConId(objetoId))
                    },
                    onQuitarObjetoClick = { objetoId ->
                        val objeto = listaobjetos.find { it.id == objetoId }
                        if (objeto != null) {
                            objetoViewModel.actualizarObjeto(
                                objeto.copy(personajeId = null, equipado = false)
                            )
                        }
                    },
                    onAsignarObjetoExistente = { objetoId ->
                        objetoViewModel.asignarAPersonaje(objetoId, personaje.id)
                    },
                    onToggleEquipadoClick = { objeto ->
                        objetoViewModel.toggleEquipado(objeto)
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
                    campaniaViewModel.agregarCampania(nuevaCampania)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }

        composable(
            Rutas.EDITAR_CAMPANIA,
            arguments = listOf(navArgument("campaniaId") { type = NavType.LongType })
        ) { arg ->
            val campania = listacampanias.find { it.id == arg.arguments?.getLong("campaniaId") }
            if (campania != null) {
                CampaniaFormScreen(
                    modifier = Modifier,
                    onSaveClick = { campaniaActualizada ->
                        campaniaViewModel.actualizarCampania(campaniaActualizada)
                        navController.popBackStack()
                    },
                    onCancelarClick = { navController.popBackStack() },
                    campaniaInicial = campania
                )
            }
        }

        composable(Rutas.NUEVO_PERSONAJE) {
            PersonajeFormScreen(
                modifier = Modifier,
                personajeInicial = null,
                campanias = listacampanias,
                onSaveClick = { nuevoPersonaje ->
                    personajeViewModel.agregarPersonaje(nuevoPersonaje)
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
                    personajeViewModel.actualizarPersonaje(personajeActualizado)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }

        composable(Rutas.OBJETOS) {
            ObjetosScreen(
                modifier = Modifier,
                objetos = listaobjetos,
                personajes = listapersonajes,
                onObjetoClick = { objetoId ->
                    navController.navigate(Rutas.formularioObjetoConId(objetoId))
                },
                onEditarObjetoClick = { objetoId ->
                    navController.navigate(Rutas.formularioObjetoConId(objetoId))
                },
                onBorrarObjetoClick = { objetoId ->
                    objetoViewModel.eliminarObjeto(objetoId)
                },
                onNuevoObjetoClick = {
                    navController.navigate(Rutas.nuevoObjeto())
                }
            )
        }

        composable(
            route = Rutas.NUEVO_OBJETO,
            arguments = listOf(
                navArgument("personajeId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { arg ->
            val argPersonajeId = arg.arguments?.getLong("personajeId") ?: -1L
            val personajePreseleccionadoId = if (argPersonajeId > 0L) argPersonajeId else null
            ObjetoFormScreen(
                modifier = Modifier,
                objetoInicial = null,
                personajes = listapersonajes,
                personajePreseleccionadoId = personajePreseleccionadoId,
                onSaveClick = { nuevoObjeto ->
                    objetoViewModel.agregarObjeto(nuevoObjeto)
                    navController.popBackStack()
                },
                onCancelarClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.EDITAR_OBJETO,
            arguments = listOf(navArgument("objetoId") { type = NavType.LongType })
        ) { arg ->
            val objeto = listaobjetos.find { it.id == arg.arguments?.getLong("objetoId") }
            if (objeto != null) {
                ObjetoFormScreen(
                    modifier = Modifier,
                    objetoInicial = objeto,
                    personajes = listapersonajes,
                    onSaveClick = { objetoActualizado ->
                        objetoViewModel.actualizarObjeto(objetoActualizado)
                        navController.popBackStack()
                    },
                    onCancelarClick = { navController.popBackStack() }
                )
            }
        }
    }
}
