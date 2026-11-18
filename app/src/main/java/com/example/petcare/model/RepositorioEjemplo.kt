package com.example.petcare.model

object RepositorioEjemplo {
    fun obtenerMascotas(): ArrayList<Mascota> {
        val mascotas = ArrayList<Mascota>()
        mascotas.add(Mascota("Boby", "Perro", "Husky", 24.5, true))
        mascotas.add(Mascota("Michi", "Gato", "Mestizo", 4.2, true))
        mascotas.add(Mascota("Rocky", "Perro", "Pastor alemán", 31.0, false))
        mascotas.add(Mascota("Luna", "Gato", "Persa", 3.8, true))
        mascotas.add(Mascota("Toby", "Perro", "Mestizo", 11.5, false))
        return mascotas
    }
}
