package com.example.petcare.model

data class Recordatorio(
    val mascotaId: Long,
    val descripcion: String,
    val hora: String,
    val repetir: Boolean,
    val cumplido: Boolean,
    val id: Long = 0,
    val nombreMascota: String = "",
    val ultimaNotificacion: Long = 0
)
