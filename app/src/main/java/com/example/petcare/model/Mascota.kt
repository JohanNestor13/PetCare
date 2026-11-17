package com.example.petcare.model

import java.io.Serializable

data class Mascota(
    val id: Int = 0,
    val nombre: String,
    val especie: String,
    val raza: String,
    val peso: Double,
    val vacunado: Boolean,
    val alimentacion: String = "",
    val notas: String = ""
) :
    Serializable