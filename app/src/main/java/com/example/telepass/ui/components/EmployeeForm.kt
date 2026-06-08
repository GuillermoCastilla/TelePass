package com.example.telepass.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.telepass.model.Employee

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeForm(onAddEmployee: (Employee) -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var idEmpleado by remember { mutableStateOf("") }
    
    var puesto by remember { mutableStateOf("Operador") }
    val puestos = listOf("Operador", "Técnico", "Supervisor")
    var expandedPuesto by remember { mutableStateOf(false) }

    var turno by remember { mutableStateOf("Mañana") }
    val turnos = listOf("Mañana", "Tarde", "Noche")

    var activo by remember { mutableStateOf(true) }
    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Registro de Empleado",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it; showError = false },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth(),
            isError = showError && nombre.isBlank()
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = apellidos,
            onValueChange = { apellidos = it; showError = false },
            label = { Text("Apellidos") },
            modifier = Modifier.fillMaxWidth(),
            isError = showError && apellidos.isBlank()
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = idEmpleado,
            onValueChange = { idEmpleado = it; showError = false },
            label = { Text("ID Empleado") },
            modifier = Modifier.fillMaxWidth(),
            isError = showError && idEmpleado.isBlank()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Selector de Puesto
        ExposedDropdownMenuBox(
            expanded = expandedPuesto,
            onExpandedChange = { expandedPuesto = !expandedPuesto }
        ) {
            OutlinedTextField(
                value = puesto,
                onValueChange = {},
                readOnly = true,
                label = { Text("Puesto") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPuesto) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expandedPuesto,
                onDismissRequest = { expandedPuesto = false }
            ) {
                puestos.forEach { seleccion ->
                    DropdownMenuItem(
                        text = { Text(seleccion) },
                        onClick = {
                            puesto = seleccion
                            expandedPuesto = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Selector de Turno (Radio Buttons)
        Text(text = "Turno", style = MaterialTheme.typography.titleMedium)
        Row(Modifier.selectableGroup().fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            turnos.forEach { text ->
                Row(
                    Modifier
                        .selectable(
                            selected = (text == turno),
                            onClick = { turno = text },
                            role = Role.RadioButton
                        )
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (text == turno),
                        onClick = null // null recommended for accessibility with selectable
                    )
                    Text(
                        text = text,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Switch de Activo
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Empleado Activo", modifier = Modifier.weight(1f))
            Switch(
                checked = activo,
                onCheckedChange = { activo = it }
            )
        }

        if (showError) {
            Text(
                text = "Por favor, rellena los campos obligatorios.",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (nombre.isNotBlank() && apellidos.isNotBlank() && idEmpleado.isNotBlank()) {
                    val nuevoEmpleado = Employee(
                        nombre = nombre,
                        apellidos = apellidos,
                        idEmpleado = idEmpleado,
                        puesto = puesto,
                        turno = turno,
                        activo = activo
                    )
                    onAddEmployee(nuevoEmpleado)
                    // Resetear formulario
                    nombre = ""
                    apellidos = ""
                    idEmpleado = ""
                    puesto = "Operador"
                    turno = "Mañana"
                    activo = true
                    showError = false
                } else {
                    showError = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar Empleado")
        }
    }
}
