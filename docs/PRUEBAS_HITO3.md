# Pruebas del Hito 3

## Automáticas

- 22 pruebas unitarias de ReglasNegocio: correctas.
- 12 pruebas de integración SQLite en Pixel 6 Pro API 37: correctas.
- Compilación assembleDebug y revisión lintDebug: sin errores (lint conserva advertencias).
- Las pruebas instrumentadas usan petcare_pruebas.db y no borran petcare.db.
- Resultados originales JUnit y resumen en resultados/.

## Recorrido de interfaz asistido por Codex

Las acciones se realizaron sobre la interfaz de la app mediante automatización ADB; las comprobaciones también consultaron copias reales de SQLite extraídas con run-as. En evidencias/hito3/recorrido.json se conservan los estados obtenidos. Estos pasos permiten repetir la comprobación manualmente; no se afirma que el estudiante ya haya realizado ese recorrido personalmente.

1. Abrir la lista nueva: vacía, sin objetos fijos.
2. Intentar registrar LunaH3 con peso cero: rechazado, sin inserción.
3. Registrar LunaH3 con 4.5 kg: fila visible y registro SQLite con ID asignado.
4. Forzar cierre de la app, abrirla y consultar: mismo ID y datos conservados.
5. Editar nombre y peso a LunaH3 Editada y 5.5 kg: mismo ID actualizado.
6. Intentar duplicar el nombre usando minúsculas: rechazado, permanece una sola mascota.
7. Intentar un recordatorio a las 25:90: rechazado. Guardarlo a las 08:30: creado.
8. Intentar eliminar la mascota con ese recordatorio pendiente: bloqueado, ambos registros conservados.
9. Editar el recordatorio a 09:00 y cumplido: mismo ID actualizado.
10. Eliminar el recordatorio con confirmación: lista vacía y cero filas en la tabla.
11. Eliminar la mascota con confirmación: lista vacía y cero filas en ambas tablas.
12. Crear MichiDemo y ConsultaDemo desde la propia interfaz para dejar un caso demostrable. Estos registros no están incluidos en el APK ni se insertan automáticamente.

## Límites de estas pruebas

No se probó un teléfono físico, API 30, orientación horizontal ni accesibilidad con lector de pantalla. No se grabó un video. Las pruebas de cerrar y reabrir no equivalen a probar una actualización de esquema SQLite. No se probó migración porque esta es la primera base persistente del proyecto.
