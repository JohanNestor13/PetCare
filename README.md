# PetCare - Hito 3

Aplicación Android en Kotlin con diseño básico para gestionar mascotas y recordatorios. Los datos se guardan en SQLite y permanecen al cerrar y volver a abrir la app.

## Qué funciona

- Registrar, consultar, editar y eliminar mascotas.
- Registrar, consultar, editar y eliminar recordatorios relacionados con una mascota.
- Guardar hora, repetición y estado pendiente o cumplido.
- Validar datos antes de escribir y explicar los errores.
- Mostrar carga, lista vacía y error con reintento.

## Cómo usar

1. Registrar una mascota desde inicio o desde la lista.
2. Abrir su fila para consultar el detalle, editar o eliminar con confirmación.
3. Registrar un recordatorio eligiendo una mascota existente.
4. Abrir la lista de recordatorios: pulsar una fila para editar; el formulario permite eliminar. Mantener pulsada la fila también permite eliminar.
5. Cerrar y volver a abrir la app: los datos siguen guardados.

Las horas y la opción de repetición se conservan, pero esta versión todavía no envía notificaciones.

## Reglas principales

- Nombre de mascota único, de 2 a 50 caracteres, sin distinguir mayúsculas ni espacios externos.
- Peso finito, mayor que cero y máximo 200 kg.
- Especie de la lista y raza de 2 a 60 caracteres.
- Recordatorio con mascota existente, descripción de 3 a 120 caracteres y hora HH:mm válida.
- No se elimina una mascota con recordatorios pendientes. Si solo tiene cumplidos, la confirmación elimina también esos recordatorios.

## Organización

- model: entidades y BaseDatos (SQLiteOpenHelper).
- negocio: ReglasNegocio y PetCareServicio.
- controller: Activities con eventos y navegación.
- view: adaptadores, ViewHolder y mensajes.
- res/layout: diseños XML con un atributo por línea.

## Ejecutar y probar

Abrir en Android Studio, sincronizar y ejecutar app. Requiere Android 11/API 30 o superior, SDK de compilación 37.0 y JDK 21 para Gradle.

Comandos de comprobación:

```text
gradlew.bat assembleDebug lintDebug testDebugUnitTest
gradlew.bat connectedDebugAndroidTest
```

Las pruebas instrumentadas necesitan un emulador conectado. Usan petcare_pruebas.db, separada de la base de la app. Resultados: 22 pruebas unitarias y 12 de integración correctas. La compilación y lint no tuvieron errores; lint conserva advertencias. Ver [pruebas documentadas](docs/PRUEBAS_HITO3.md).

## Documentación y evidencias

- [Informe PDF del Hito 3](docs/Hito3_MontejoJohan.pdf).
- [BITACORA.md](BITACORA.md): siete entradas anteriores, seis entradas del desarrollo (8 a 13) y la revisión del informe del 19/11/2026 (entrada 14).
- [Alcance y requisitos](docs/ALCANCE_HITO3.md).
- [Modelo de datos](docs/diagramas/modelo_datos.png).
- [Arquitectura](docs/diagramas/arquitectura.png).
- [Secuencia de guardado](docs/diagramas/secuencia_guardar.png).
- [Pruebas y resultados](docs/PRUEBAS_HITO3.md).
- [Guía para grabar el video](docs/GUION_VIDEO_HITO3.md).
- [Tareas completadas y pendientes](https://github.com/JohanNestor13/PetCare/issues).
- [Pull Requests](https://github.com/JohanNestor13/PetCare/pulls?q=is%3Apr).
- [Versión hito-3 y APK de prueba](https://github.com/JohanNestor13/PetCare/releases/tag/hito-3).

### Capturas actuales

![Lista vacía](evidencias/hito3/capturas/01_lista_vacia.png)
![Mascota creada](evidencias/hito3/capturas/03_crear_mascota.png)
![Persistencia al reabrir](evidencias/hito3/capturas/04_persistencia_reabrir.png)
![Mascota actualizada](evidencias/hito3/capturas/05_actualizar_mascota.png)
![Recordatorio creado](evidencias/hito3/capturas/08_crear_recordatorio.png)
![Borrado bloqueado](evidencias/hito3/capturas/09_regla_borrado_bloqueado.png)
![Recordatorio actualizado](evidencias/hito3/capturas/10_actualizar_recordatorio.png)
![Recordatorio eliminado](evidencias/hito3/capturas/11_eliminar_recordatorio.png)
![Mascota eliminada](evidencias/hito3/capturas/12_eliminar_mascota.png)

Las copias .db y sus consultas JSON están en evidencias/hito3/datos. Son datos de prueba creados desde la interfaz, no listas insertadas al instalar el APK. Las capturas de evidencias/capturas corresponden al Hito 1 y se conservan como historial.

## Pendientes y límites

El video narrado de tres a cinco minutos todavía debe grabarlo el estudiante y adjuntarlo en el aula virtual. El informe lo indica expresamente; hay que agregar el enlace real cuando exista. También falta probar en un teléfono físico, API 30, orientación horizontal y accesibilidad.

La base disponible fue el Hito 1. No se dispone del enunciado ni de una entrega verificable del Hito 2. El alcance final completo debe confirmarse con el docente; no se certifica un 70 % global solo a partir de estas funciones. El estudiante confirmó que invitó al docente al repositorio privado. Las cuentas autorizadas podrán abrir sus enlaces.

Informe revisado el 19/11/2026: once páginas con explicaciones más cortas y las evidencias del avance. El video obligatorio continúa pendiente.
