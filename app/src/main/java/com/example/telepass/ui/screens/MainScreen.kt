package com.example.telepass.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.telepass.model.Employee
import com.example.telepass.ui.components.EmployeeForm
import com.example.telepass.ui.components.EmployeeList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val employees = remember { mutableStateListOf<Employee>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TelePass Staff") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Formulario
            EmployeeForm(
                onAddEmployee = { newEmployee ->
                    employees.add(newEmployee)
                }
            )
            
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            
            // Contador (Extra opcional)
            Text(
                text = "Total de empleados registrados: ${employees.size}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )
            
            // Lista
            EmployeeList(
                employees = employees,
                onDelete = { employeeToDelete ->
                    employees.remove(employeeToDelete)
                },
                modifier = Modifier.weight(1f)
            )
        }
    }
}
