# PetCare

Aplicación Android en Kotlin para registrar mascotas y sus recordatorios. Usa SQLite local y una interfaz básica con formularios, botones y listas.

## Funciones

- Registrar, consultar, editar y eliminar mascotas.
- Registrar, consultar, editar, cumplir y eliminar recordatorios.
- Validar nombre único, peso, mascota asociada y hora HH:mm.
- Impedir borrar una mascota con recordatorios pendientes.
- Mostrar avisos locales con permiso de Android; repetirlos cada día si se elige esa opción.
- Cancelar avisos al cumplir o eliminar y recuperar la programación al abrir la app y mediante el receptor de reinicio.

Los avisos son inexactos: Android puede retrasarlos por batería. Si la hora ya pasó, se usa el día siguiente. Un aviso no marca el recordatorio como cumplido. Tras una detención forzada desde Ajustes hay que abrir la app nuevamente.

## Ejecutar

Abrir PetCare en Android Studio, sincronizar y ejecutar app en Android API 30 o superior. Requiere SDK 37.0. El proyecto usa Gradle 9.5, AGP 9.3.3 y JVM 21 para Gradle. Versión de la app: 1.0, código 2.

La base se crea automáticamente desde base_de_datos/01_estructura.sql. La actualización desde versión 1 conserva los registros y agrega el control de envío con 03_migracion_v1_v2.sql. Los datos de 02_datos_prueba.sql son opcionales para una copia de prueba; no se insertan al instalar.

```text
gradlew.bat assembleDebug lintDebug testDebugUnitTest
gradlew.bat connectedDebugAndroidTest
```

Resultado del 03/12/2026: 28 pruebas JVM y 23 instrumentadas correctas, sin fallos. Compilación y lint sin errores; lint conserva advertencias. Emulador Pixel 6 Pro con API 37. No se certifica una prueba en teléfono físico ni toda la gama de versiones Android.

## Organización

- controller: Activities y navegación.
- view y res/layout: adaptadores, mensajes y pantallas XML.
- model: entidades y BaseDatos.
- negocio: reglas, servicio y cálculo de horarios.
- avisos: programación, receptores y notificaciones Android.
- base_de_datos: scripts reales de SQLite.
- documentacion: los tres Word del Hito Final, diagramas y evidencias.

## Documentos del Hito Final

- [Análisis y diseño](documentacion/AnalisisDiseno_PetCare.docx).
- [Desarrollo y pruebas](documentacion/InformeDesarrolloPruebas_PetCare.docx).
- [Instalación y uso](documentacion/ManualInstalacionUso_PetCare.docx).

Los documentos del Hito 1 y Hito 3 se conservan en sus rutas originales como historial. Las evidencias finales nuevas están en documentacion/evidencias. Las copias SQLite contienen datos ficticios ingresados en el emulador temporal.

## Entrega pendiente del propietario

Grabar el video con voz propia, máximo 20 minutos; comprobar acceso sin iniciar sesión y añadir el enlace a las tres portadas. El PDF exige repositorio público: continúa privado hasta que su propietario autorice el cambio. Los commits de esta sesión tienen fecha real; no acreditan por sí solos la distribución en tres días que exige el Hito Final.

La base de partida fue el Hito 1 y el trabajo del Hito 3; no se dispone del enunciado del Hito 2. La bitácora registra el apoyo de Codex. El estudiante debe revisar el código y poder explicar sus decisiones en la sustentación.
