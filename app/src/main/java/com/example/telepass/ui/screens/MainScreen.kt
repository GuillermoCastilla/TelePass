package com.example.telepass.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.telepass.model.Employee
import com.example.telepass.ui.components.EmployeeForm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    // Estado principal de la aplicación: la lista de empleados
    val employees = remember { mutableStateListOf<Employee>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TelePass Staff") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Aquí irá el EmployeeForm en el futuro
            EmployeeForm()
            
            // Aquí irá el contador de empleados
            Text(text = "Total de empleados: ${employees.size}")
            
            // Aquí irá el EmployeeList en el futuro
            Text(text = "Lista de Empleados (Pendiente)")
        }
    }
}
