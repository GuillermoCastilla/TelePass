package com.example.telepass.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EmployeeForm() {
    // Estados del formulario
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var idEmpleado by remember { mutableStateOf("") }
    // Dejaremos los estados de puesto, turno y activo para la siguiente parte
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = "Registro de Empleado", modifier = Modifier.padding(bottom = 8.dp))
        
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = apellidos,
            onValueChange = { apellidos = it },
            label = { Text("Apellidos") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = idEmpleado,
            onValueChange = { idEmpleado = it },
            label = { Text("ID Empleado") },
            modifier = Modifier.fillMaxWidth()
        )
        
        // PENDIENTE (Siguiente avance):
        // - Selector de Puesto (Operador/Técnico/Supervisor)
        // - Selector de Turno (Mañana/Tarde/Noche)
        // - Switch de Empleado Activo
        // - Botón Registrar y validaciones
    }
}
