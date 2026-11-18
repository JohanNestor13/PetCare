# PetCare - Hito 1

Aplicación de ejemplo para registrar mascotas y recordatorios. Los formularios solo validan los campos: no guardan información ni programan alarmas.

## Pantallas

- Inicio: tres botones y menú de opciones.
- Registro de mascota: nombre, especie, raza, peso y vacunación.
- Registro de recordatorio: mascota, descripción, hora y casilla de repetición.
- Lista: cinco mascotas de ejemplo en un RecyclerView.
- Detalle: recibe con putExtra la mascota seleccionada y muestra sus datos.

## Organización

- model: Mascota y RepositorioEjemplo.
- view: MascotaAdapter con su ViewHolder.
- controller: las cinco Activities.
- res/layout: diseños XML sencillos con LinearLayout.

## Ejecutar

Abrir en Android Studio, sincronizar Gradle y ejecutar app. Requiere Android 11 (API 30) o superior, SDK de compilación 37.0 y JDK 21 para Gradle.

## Comprobar

Enviar ambos formularios vacíos y comprobar los errores. Completar los campos y guardar. Abrir la lista, pulsar una mascota y regresar. Probar las tres opciones del menú de inicio.

## Evidencias

Las capturas se guardan en evidencias/capturas y la bitácora está en [BITACORA.md](BITACORA.md), con seis entradas. Cada entrada incluye fecha, avance, dificultad y solución.

Se conservan los siete commits anteriores y se registran por separado los cambios actuales del código y de las evidencias. Cuatro mensajes antiguos no tienen los prefijos solicitados; queda pendiente consultar ese punto con el docente, sin reescribir el historial.

Falta grabar el video de uno a dos minutos y adjuntarlo en Classroom, subir los commits a GitHub y verificar el acceso del docente al repositorio privado.

## Capturas actuales

![Inicio](evidencias/capturas/01_inicio.png)

![Registro](evidencias/capturas/02_registro.png)

![Recordatorio](evidencias/capturas/03_recordatorio.png)

![Lista](evidencias/capturas/04_lista.png)

![Detalle](evidencias/capturas/05_detalle.png)

![Menú](evidencias/capturas/06_menu.png)

Comprobado en el emulador Pixel 6 Pro (API 37): ambos formularios vacíos y válidos, listado con cinco mascotas, detalle de Boby, regreso y tres opciones del menú. La compilación y lint finalizaron sin errores. No se probó esta versión en API 30 ni en orientación horizontal.

## Revisión de requisitos del Hito 1

- R1: cinco Activities declaradas en AndroidManifest.xml, incluida la pantalla de inicio.
- R2: dos formularios con EditText, Spinner, CheckBox y Button; etiquetas, hints y validación de campos vacíos. No guardan datos.
- R3: RecyclerView con cinco mascotas de ejemplo, Adapter, ViewHolder y fila XML propia. Al pulsar una mascota se abre su detalle.
- R4: botones e Intents explícitos, menú con tres destinos y envío del objeto Mascota con putExtra. Se comprobó el regreso a la pantalla anterior.
- R5: paquetes model, view y controller. Los datos se definen en model y los diseños XML se ubican en res/layout, como requiere Android.
- R6: textos de interfaz en strings.xml, mismo color de barra superior y nombres descriptivos de vistas.

No se utiliza Room, SQLite, Firebase ni conexión a servicios web. La grabación de video y el acceso del docente son pendientes de entrega; las capturas y la bitácora están incluidas en el proyecto.
