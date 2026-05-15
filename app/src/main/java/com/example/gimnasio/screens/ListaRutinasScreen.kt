package com.example.gimnasio.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.platform.LocalContext
import com.example.gimnasio.data.database.AppDatabase
import com.example.gimnasio.data.entities.Rutina
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRutinasScreen(navController: NavController, usuarioId: Int) {
    val context = LocalContext.current
    val db = remember { AppDatabase.obtenerBaseDatos(context) }
    val rutinaDao = db.rutinaDao()

    var rutinas by remember { mutableStateOf<List<Rutina>>(emptyList()) }
    var rutinaAEliminar by remember { mutableStateOf<Rutina?>(null) }

    val scope = rememberCoroutineScope()

    fun cargarRutinas() {
        scope.launch {
            rutinas = rutinaDao.listarPorUsuario(usuarioId)
        }
    }

    LaunchedEffect(Unit) {
        rutinas = rutinaDao.listarPorUsuario(usuarioId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis rutinas") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("agregar/$usuarioId") }
            ) {
                Text("+")
            }
        }
    ) { paddingValues ->

        if (rutinas.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "No tienes rutinas registradas.",
                    style = MaterialTheme.typography.titleMedium
                )

                Text("Presiona el botón + para agregar una rutina.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(rutinas) { rutina ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = rutina.nombreEjercicio,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text("Series: ${rutina.series}")
                            Text("Repeticiones: ${rutina.repeticiones}")
                            Text("Peso: ${rutina.pesoKg} kg")

                            Row(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                TextButton(
                                    onClick = {
                                        navController.navigate("detalle/${rutina.id}")
                                    }
                                ) {
                                    Text("Editar")
                                }

                                Spacer(modifier = Modifier.weight(1f))

                                TextButton(
                                    onClick = {
                                        rutinaAEliminar = rutina
                                    }
                                ) {
                                    Text("Eliminar")
                                }
                            }
                        }
                    }
                }
            }
        }

        if (rutinaAEliminar != null) {
            AlertDialog(
                onDismissRequest = { rutinaAEliminar = null },
                title = { Text("Confirmar eliminación") },
                text = { Text("¿Deseas eliminar esta rutina?") },
                confirmButton = {
                    Button(
                        onClick = {
                            scope.launch {
                                rutinaDao.eliminar(rutinaAEliminar!!)
                                rutinaAEliminar = null
                                cargarRutinas()
                            }
                        }
                    ) {
                        Text("Eliminar")
                    }
                },
                dismissButton = {
                    OutlinedButton(
                        onClick = { rutinaAEliminar = null }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}