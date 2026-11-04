
package com.romina.recordatoriosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Modelo inmutable de un recordatorio
data class Recordatorio(
    val id: Int,
    val titulo: String,
    val categoria: Categoria,
    val prioridad: Prioridad,
    val estado: Estado,
    val ubicacion: String? = null
)

// Categorías disponibles
enum class Categoria(val etiqueta: String) {
    ESTUDIO("Estudio"),
    TRABAJO("Trabajo"),
    PERSONAL("Personal"),
    SALUD("Salud")
}

// Prioridades posibles
enum class Prioridad(val etiqueta: String) {
    ALTA("Alta"),
    MEDIA("Media"),
    BAJA("Baja")
}

// Estados excluyentes de la aplicación
sealed class Estado {
    data object Pendiente : Estado()
    data object Completado : Estado()
    data object EnProceso : Estado()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F6FA)
                ) {
                    PantallaRecordatorios()
                }
            }
        }
    }
}

@Composable
fun PantallaRecordatorios() {
    val recordatorios = listOf(
        Recordatorio(
            1, "Estudiar Kotlin", Categoria.ESTUDIO,
            Prioridad.ALTA, Estado.Pendiente
        ),
        Recordatorio(
            2, "Organizar agenda", Categoria.TRABAJO,
            Prioridad.MEDIA, Estado.EnProceso
        ),
        Recordatorio(
            3, "Salir a caminar", Categoria.SALUD,
            Prioridad.BAJA, Estado.Completado
        ),
        Recordatorio(
            4, "Entregar actividad API1", Categoria.ESTUDIO,
            Prioridad.ALTA, Estado.Pendiente
        ),
        Recordatorio(
            5, "Comprar alimentos", Categoria.PERSONAL,
            Prioridad.MEDIA, Estado.Pendiente
        )
    )

    // Set: evita categorías repetidas
    val categorias = recordatorios.map { it.categoria }.toSet()

    // Map: relaciona cada categoría con un color
    val colores = mapOf(
        Categoria.ESTUDIO to Color(0xFF5267B8),
        Categoria.TRABAJO to Color(0xFF008577),
        Categoria.PERSONAL to Color(0xFF9C5AB5),
        Categoria.SALUD to Color(0xFFCA7045)
    )

    // List: filtra los recordatorios pendientes
    val pendientes = recordatorios.filter {
        it.estado == Estado.Pendiente
    }
    // Filtrar recordatorios de prioridad alta
    val prioridadesAltas = recordatorios.filter {
        it.prioridad == Prioridad.ALTA
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Mis recordatorios",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF24345C)
        )

        Spacer(modifier = Modifier.padding(6.dp))


        Text(
            text = "${pendientes.size} pendientes · ${categorias.size} categorías",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "${prioridadesAltas.size} recordatorios de prioridad alta",
            style = MaterialTheme.typography.bodyMedium
        )


        Spacer(modifier = Modifier.padding(6.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(recordatorios) { recordatorio ->
                TarjetaRecordatorio(
                    recordatorio = recordatorio,
                    colorCategoria = colores[recordatorio.categoria]
                        ?: Color.Gray
                )
            }
        }
    }
}

@Composable
fun TarjetaRecordatorio(
    recordatorio: Recordatorio,
    colorCategoria: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = recordatorio.titulo,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF24345C)
            )

            Spacer(modifier = Modifier.padding(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = recordatorio.categoria.etiqueta,
                    color = colorCategoria
                )

                Text(
                    text = "Prioridad: ${recordatorio.prioridad.etiqueta}"
                )
            }

            Spacer(modifier = Modifier.padding(4.dp))

            Text(
                text = "Estado: ${recordatorio.estado.nombreEstado()}",
                style = MaterialTheme.typography.bodyMedium
            )

            recordatorio.ubicacion?.let { ubicacion ->
                Text(
                    text = "Ubicación: $ubicacion",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

fun Estado.nombreEstado(): String = when (this) {
    Estado.Pendiente -> "Pendiente"
    Estado.Completado -> "Completado"
    Estado.EnProceso -> "En proceso"
}
