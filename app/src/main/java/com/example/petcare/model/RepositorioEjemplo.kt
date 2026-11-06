package com.example.petcare.model

object RepositorioEjemplo {
    fun obtenerMascotas(): ArrayList<Mascota> {
        return arrayListOf(
            Mascota(1, "Boby", "Perro", "Husky Siberiano", 24.5, true, "Vacunas al día y control antiparasitario"),
            Mascota(2, "Michi", "Gato", "Maine Coon", 4.2, true, "Control periódico de peso"),
            Mascota(3, "Rocky", "Perro", "Pastor Alemán", 31.0, false, "Pendiente refuerzo anual"),
            Mascota(4, "Luna", "Gato", "Persa", 3.8, true, "Alimentación baja en sodio"),
            Mascota(5, "Toby", "Perro", "Mestizo", 11.5, false, "Cita veterinaria programada")
        )
    }
}