Bitácora de Desarrollo - Hito 1

Estudiante: Johan Néstor Montejo Sánchez

Proyecto: PetCare - Gestión Integral de Mascotas

Curso: Desarrollo de Aplicaciones Móviles

Institución: Universidad de Huánuco

Entrada 1

Fecha: 05/11/2026

Qué se avanzó:

Creación del proyecto base en Android Studio con plantilla Empty Views Activity.

Configuración del repositorio Git local, vinculación remota con GitHub en modo privado e invitación al docente evaluador.

Reestructuración del proyecto bajo el patrón arquitectónico MVC mediante los paquetes model, view y controller.

Qué dificultad apareció:

Al intentar ejecutar git add . desde la terminal integrada de PowerShell, se presentó el error fatal: not a git repository (or any of the parent directories): .git debido a que la consola apuntaba a la ruta del escritorio (C:\Users\PC-24\Desktop) y no al directorio del proyecto. Adicionalmente, se produjo un error de sintaxis al tipear involuntariamente gi add ..

Cómo se resolvió:

Se navegó a la carpeta raíz del proyecto ejecutando cd PetCare. Una vez ubicada la terminal en Desktop\PetCare, se inicializó el repositorio con git init y se ejecutó la sintaxis correcta git add . para indexar y subir el commit inicial a GitHub.

Entrada 2

Fecha: 05/11/2026

Qué se avanzó:

Implementación de la clase de datos Mascota con soporte para serialización (Serializable).

Creación del repositorio en memoria RepositorioEjemplo con 5 registros estáticos de prueba (sin base de datos, cumpliendo los requisitos del Hito 1).

Centralización de todos los textos de la interfaz en res/values/strings.xml y creación del menú de navegación en res/menu/menu_principal.xml.

Qué dificultad apareció:

En el editor visual de diseño de Android Studio, la pantalla renderizaba los nombres técnicos de los recursos (@string/titulo_inicio, @string/btn_ir_registro) en lugar del texto real en español, dificultando previsualizar el espaciado y tamaño real de los componentes.

Cómo se resolvió:

En la barra de herramientas del diseñador visual de Android Studio, se desplegó el menú de configuración de vista (ícono del ojo) y se desmarcó la opción Show Resource Names, permitiendo visualizar las cadenas reales asignadas.

Entrada 3

Fecha: 05/11/2026

Qué se avanzó:

Diseño de la pantalla principal (activity_main.xml) mediante tarjetas CardView para categorizar las funciones de la app (registro sanitario, expedientes y tratamientos).

Creación de FormMascotaActivity con 4 controles de interfaz diferenciados (EditText, Spinner, CheckBox y Button).

Programación de validaciones en FormMascotaActivity.kt para impedir el envío de formularios con campos en blanco.

Qué dificultad apareció:

La estructura inicial de la pantalla principal utilizaba botones simples centrados que ocupaban de forma desproporcionada la pantalla y no representaban una interfaz móvil adecuada para un sistema de gestión veterinaria.

Cómo se resolvió:

Se sustituyó la disposición básica por un contenedor ScrollView con tarjetas CardView individuales, asignando títulos de módulo, descripciones funcionales y estilos consistentes para cada acción del menú.

Entrada 4

Fecha: 17/11/2026

Qué se avanzó:

Con apoyo de Codex se completaron las Activities y los recursos que faltaban para el Hito 1: formularios, listado, detalle y navegación con botones y menú. Se conectó la lista a las cinco mascotas estáticas de RepositorioEjemplo.

Qué dificultad apareció:

El listado hacía referencia a DatabaseHelper, que no existía y no correspondía al alcance del Hito 1. Faltaban diseños, textos y la pantalla de detalle. Las bibliotecas requerían SDK 37, pero el proyecto compilaba con 36.1. Un primer tema elegido para la barra superior no estaba disponible.

Cómo se resolvió:

Se eliminó la referencia a la base de datos y se usaron datos de ejemplo. Se completaron los archivos faltantes y se eligió un tema compatible. Se configuró el SDK 37.0 ya instalado, manteniendo el mínimo API 30 y el target API 36. La compilación, lint y las pruebas unitarias de plantilla pasaron en esa primera versión. Estas pruebas de plantilla no comprobaban los formularios y luego se retiraron con la limpieza del proyecto.

Entrada 5

Fecha: 17/11/2026

Qué se avanzó:

Después de eliminarse las Activities y los modelos, se reconstruyó una versión más básica con apoyo de Codex. Quedaron cinco Activities, dos modelos y un Adapter. Los diseños usan LinearLayout, textos, campos y botones normales. El recordatorio contiene mascota, descripción, hora y una casilla de repetición.

Qué dificultad apareció:

El primer diseño era más elaborado de lo solicitado. Tras borrar archivos, los recursos y el adaptador quedaron separados del código de las pantallas. Además, la barra superior cubría contenido en la primera versión probada.

Cómo se resolvió:

Se rehízo el conjunto de pantallas con el mismo estilo básico. Se retiraron las tarjetas, BaseActivity y los recursos de plantilla que ya no se usaban. Cada pantalla utiliza una Toolbar y un contenedor con fitsSystemWindows. Los formularios validan campos vacíos y muestran una confirmación sin guardar datos ni programar alarmas. Se conservaron la configuración necesaria de Android y los archivos de Git.

Entrada 6

Fecha: 17/11/2026

Qué se avanzó:

Se comprobó la versión básica en el emulador Pixel 6 Pro API 37. Se obtuvieron seis capturas actuales y se incluyeron en README. Se formatearon los seis layouts, el menú y el Manifest con atributos en líneas separadas. Se contrastó el proyecto con las instrucciones del Hito 1 y se prepararon los commits del código y de las evidencias.

Qué dificultad apareció:

Los XML tenían los atributos juntos y eran difíciles de leer. Las capturas anteriores ya no correspondían al diseño básico. La bitácora tenía varias actualizaciones del día agrupadas en una sola entrada y su nombre no coincidía exactamente con BITACORA.md.

Cómo se resolvió:

Se separaron los atributos y se verificó que el formato no cambiara elementos ni valores. Se sustituyeron las capturas por imágenes reales del nuevo diseño. Se ordenaron las actualizaciones de hoy con fecha, avance, dificultad y solución, conservando las tres entradas originales. assembleDebug y lintDebug terminaron sin errores. En el emulador se comprobaron ambos formularios vacíos y válidos, las cinco mascotas, el detalle de Boby, el regreso y los tres destinos del menú. No se probó esta versión en API 30 ni en orientación horizontal.

Entrada 7

Fecha: 17/11/2026

Qué se avanzó:

Se subieron los commits de la versión básica a develop. Después de revisar nuevamente GitHub, se actualizó el README para reflejar el estado real de la entrega y se preparó la publicación de esa misma versión en main. El estudiante confirmó que ya invitó al docente y que realizará el video.

Qué dificultad apareció:

Git utilizaba la cuenta universitaria, pero el repositorio pertenece a la cuenta personal. Tras la primera subida, main todavía contenía una versión anterior y el README seguía mostrando tareas ya realizadas como pendientes. Cuatro mensajes antiguos no tenían los prefijos solicitados.

Cómo se resolvió:

Se autorizó la cuenta personal y se configuró únicamente este proyecto para usarla. Se corrigieron los textos de estado y se normalizaron los cuatro mensajes antiguos conservando los contenidos, autores y fechas. Se guardó una copia local del historial anterior y se preparó la sincronización de main y develop con la versión final. Esta corrección de mensajes no agrega avances anteriores ni cambia sus fechas.

Pendiente de entrega:

- El estudiante debe grabar el video de uno a dos minutos y adjuntarlo en Classroom.


Entrada 8 - Hito 3

Fecha: 17/11/2026

Qué se avanzó:

Se definieron dos entidades y la base SQLite petcare.db con operaciones CRUD.

Qué dificultad apareció:

El Hito 1 solo usaba cinco objetos estáticos y sus formularios no guardaban datos.

Cómo se resolvió:

Se creó BaseDatos con mascotas y recordatorios relacionados por clave foránea. No se insertan ejemplos al iniciar. Esta fase parte del Hito 1; no se dispone del enunciado ni de una entrega del Hito 2. Implementación realizada con apoyo de Codex.


Entrada 9 - Hito 3

Fecha: 17/11/2026

Qué se avanzó:

Se separaron las reglas de negocio en negocio y se añadieron 22 pruebas unitarias de límites y casos inválidos.

Qué dificultad apareció:

Las validaciones del Hito 1 estaban dentro de las Activities y no había reglas para datos persistentes.

Cómo se resolvió:

ReglasNegocio valida nombre, especie, raza, peso, descripción y hora. PetCareServicio aplica nombre único, existencia de mascota y bloqueo de borrado con recordatorios pendientes. Los resultados se comunican con códigos, sin textos de interfaz en la capa de negocio.


Entrada 10 - Hito 3

Fecha: 17/11/2026

Qué se avanzó:

Se conectaron el formulario, el listado y el detalle de mascotas al servicio de negocio y SQLite.

Qué dificultad apareció:

El registro anterior solo mostraba un mensaje y el detalle recibía una copia fija del objeto.

Cómo se resolvió:

Ahora se crea o edita según el ID, la lista se vuelve a consultar al regresar, el detalle lee datos actuales y el borrado pide confirmación. La lista incluye estados de carga, vacío y error con reintento. Los accesos de guardado y las consultas de lista se ejecutan fuera del hilo de interfaz.


Entrada 11 - Hito 3

Fecha: 17/11/2026

Qué se avanzó:

Se implementó el CRUD completo de recordatorios, el estado pendiente/cumplido y el acceso desde inicio y menú.

Qué dificultad apareció:

El formulario anterior no tenía una lista para recuperar o modificar recordatorios y usaba mascotas fijas.

Cómo se resolvió:

El selector consulta mascotas persistidas. Si no hay mascotas muestra el motivo y permite registrar una. Los recordatorios se editan al pulsar una fila y se eliminan con confirmación. Se retiró RepositorioEjemplo. Las notificaciones quedan fuera de este avance y se informa de ello en pantalla.


Entrada 12 - Hito 3

Fecha: 17/11/2026

Qué se avanzó:

Se ejecutaron 22 pruebas unitarias y 12 pruebas de integración SQLite, y se recorrió el CRUD desde las pantallas. Se extrajeron copias de petcare.db y capturas de la misma información.

Qué dificultad apareció:

El sistema del emulador mostró bloqueos durante la captura de evidencias. Además, la ejecución instrumentada retiró la app al finalizar.

Cómo se resolvió:

Se detuvo el proceso de compilación ya terminado, se reinició el emulador y se reinstaló el APK de prueba. El recorrido verificó crear, consultar, editar y eliminar ambas entidades, el cierre y reapertura y cuatro casos de reglas. Las bases extraídas se comprobaron con PRAGMA integrity_check. No se modificaron datos para fabricar las evidencias.


Entrada 13 - Hito 3

Fecha: 17/11/2026

Qué se avanzó:

Se documentaron el alcance, el modelo de datos, los diagramas de arquitectura y secuencia, las pruebas y el informe PDF del Hito 3.

Qué dificultad apareció:

No se dispone del Hito 2 ni del alcance final completo. El documento exige evidencias que no deben confundirse con tareas todavía pendientes, especialmente el video y la prueba física.

Cómo se resolvió:

El informe declara la base real del Hito 1, las estimaciones de avance y las limitaciones. Se eligieron arquitectura y secuencia como evidencias complementarias. El video narrado de tres a cinco minutos queda pendiente del estudiante. Las seis entradas de este avance corresponden al trabajo real del 17/11/2026, no a sesiones inventadas del Hito 2.


Entrada 14 - Revisión del informe

Fecha: 19/11/2026

Qué se avanzó:

Se simplificó la redacción del informe del Hito 3 y se organizó en once páginas, conservando las secciones y evidencias disponibles.

Qué dificultad apareció:

La versión anterior tenía explicaciones más extensas de lo solicitado. Había que reducir el texto sin quitar capturas del CRUD, las consultas SQLite ni los diagramas.

Cómo se resolvió:

Se dejaron párrafos cortos y pies de figura. Se conservaron el modelo de datos, las operaciones CRUD, las reglas, los resultados de pruebas, las seis entradas del desarrollo y los dos diagramas complementarios. Se añadió un extracto real de la bitácora. El video sigue marcado como pendiente, sin afirmar que ya se realizó. La revisión se hizo con apoyo de Codex y no cambió el código de la app.


## Revisión final del 03/12/2026

Con apoyo de Codex se completaron los avisos locales manteniendo formularios y diseño básicos. Se agregó el permiso de notificaciones, la programación por hora, la repetición diaria, la cancelación y el receptor de reinicio. SQLite pasa a versión 2 sin borrar los datos anteriores; los scripts están en base_de_datos.

La principal dificultad fue evitar avisos duplicados y conservar la información del Hito 3. Se agregó ultima_notificacion y se verificó la migración con registros existentes. Pasaron 28 pruebas JVM y 23 de Android; también la compilación y lint, con advertencias de lint pendientes. Las capturas de interfaz se hicieron en una copia temporal del emulador. Un mensaje del lanzador de Android afectó una captura y se repitió.

Se prepararon los tres Word del Hito Final con diagramas PlantUML y evidencia real. El video con la explicación del estudiante y el permiso para hacer público el repositorio siguen pendientes. No se han cambiado fechas de commits para aparentar trabajo en tres días. Falta verificar en un teléfono físico y otras versiones de Android.


## Documentos separados del repositorio 03/12/2026

Por indicación del estudiante se retiraron los tres Word de la rama actual y de los adjuntos de la publicación. Las copias locales se conservaron y se simplificaron las explicaciones y el formato. Los documentos anteriores siguen en el historial de Git; no se reescribieron commits ni etiquetas.
