package com.example.telepass.ui.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.telepass.model.Employee

@Composable
fun EmployeeList(
    employees: List<Employee>,
    onDelete: (Employee) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(
            items = employees,
            key = { employee -> employee.id }
        ) { employee ->
            EmployeeCard(
                employee = employee,
                onDelete = { onDelete(employee) }
            )
        }
    }
}
