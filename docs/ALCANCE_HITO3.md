# Alcance y requisitos - Hito 3

Base disponible: Hito 1 publicado. No se dispone del enunciado ni de una entrega verificable del Hito 2; no se afirma que se hayan realizado sus requisitos.

El alcance adoptado para este avance es gestionar mascotas y sus recordatorios locales. La interfaz mantiene pantallas y controles básicos.

## Funciones

- Crear, consultar, editar y eliminar mascotas persistidas.
- Crear, consultar, editar y eliminar recordatorios asociados a una mascota existente.
- Marcar un recordatorio como pendiente o cumplido y guardar la opción de repetición.
- Conservar los datos al cerrar y reabrir la aplicación.
- Mostrar carga, vacío, errores y posibilidad de reintentar las listas.

## Reglas

1. Nombre de mascota: de 2 a 50 caracteres tras quitar espacios externos; único sin distinguir mayúsculas.
2. Especie: Perro, Gato, Ave o Conejo; raza de 2 a 60 caracteres.
3. Peso finito, mayor que cero y máximo 200 kg. Es un límite de entrada del proyecto, no una recomendación veterinaria.
4. Recordatorio: mascota existente, descripción de 3 a 120 caracteres y hora HH:mm entre 00:00 y 23:59.
5. No se elimina una mascota con recordatorios pendientes. Si solo tiene recordatorios cumplidos, estos se eliminan junto con la mascota tras la confirmación del usuario.

## Modelo implementado

Ver diagramas/modelo_datos.png y model/BaseDatos.kt. Relación 1 a N con clave foránea y borrado en cascada de recordatorios cuando se permite eliminar la mascota. nombre_clave contiene el nombre normalizado y tiene una restricción UNIQUE. El esquema SQLite es versión 1; el Hito 1 no creó una base persistente que requiera migración. Antes de aumentar la versión se deberán implementar migraciones que preserven datos.

## Pendientes reales

- Notificaciones o alarmas: la hora y repetición se almacenan pero no programan avisos del sistema.
- Video narrado de tres a cinco minutos, a cargo del estudiante.
- Pruebas en teléfono físico, orientación horizontal y accesibilidad.
- Confirmar con el docente el alcance final y la fecha de entrega del proyecto completo. No se puede certificar un 70 % global sin ese alcance.
