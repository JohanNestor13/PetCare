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