package com.example.telepass.model

import java.util.UUID

data class Employee(
    val id: String = UUID.randomUUID().toString(),
    val nombre: String,
    val apellidos: String,
    val idEmpleado: String,
    val puesto: String,
    val turno: String,
    val activo: Boolean
)
