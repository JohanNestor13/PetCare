package com.example.petcare.model

import java.io.Serializable

data class Mascota(
    val id: Int,
    val nombre: String,
    val especie: String,
    val raza: String,
    val peso: Double,
    val vacunado: Boolean,
    val notas: String
) : Serializable