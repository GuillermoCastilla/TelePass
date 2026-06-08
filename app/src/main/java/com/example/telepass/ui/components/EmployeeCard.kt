package com.example.telepass.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.telepass.model.Employee

@Composable
fun EmployeeCard(employee: Employee, onDelete: () -> Unit) {
    // Color según activo o inactivo (Extra opcional)
    val cardColor = if (employee.activo) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.errorContainer
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${employee.nombre} ${employee.apellidos}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "ID: ${employee.idEmpleado}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "${employee.puesto} - Turno ${employee.turno}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            
            // Icono de eliminar (Extra opcional)
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar empleado",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
