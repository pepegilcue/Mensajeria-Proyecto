# Registro de Organización

## 1. Equipo formado por:
* **Alumno A (Identificador):** Jose Gil Cué
* **Alumno B (Identificador):** Javier Oliveros Lepe

## 2. Bitácora de Turnos de Programación
* **Turno 1 (Conductor Alumno A):** Se ha creado el proyecto y el repositorio. Se definió la estructura de la clase `Mensaje.java` con los atributos privados `usuario`, `fecha`, `ip`, `texto` y la constante estática `APIPA` con valor `169.254.0.1`. Se implementaron los constructores `Mensaje()` que genera un mensaje por defecto con usuario "System" y texto encriptado, y `Mensaje(String usuario, String ip, String texto)` que valida la IP antes de asignarla. Se añadieron los getters `getUsuario()`, `getFecha()` que formatea la fecha como `dd/MM/yyyy`, `getIp()` y `getTexto()` que devuelve el texto ya desencriptado. Se desarrolló el método privado estático `esValida(String ip)` que comprueba si la IP tiene un formato válido con octetos entre 1 y 254 mediante la expresión regular `^((25[0-4]|2[0-4][0-9]|1[0-9][0-9]|[1-9][0-9]|[1-9])\.){3}(25[0-4]|2[0-4][0-9]|1[0-9][0-9]|[1-9][0-9]|[1-9])$`.

* **Turno 2 (Conductor Alumno B):** Se implementó el método estático `reverse(String cad)` que divide el texto por espacios con `split(" ", -1)` e invierte las letras de cada palabra individualmente usando `StringBuilder.reverse()`, uniéndolas de nuevo con espacios. Se desarrolló el método privado estático `encripta(String msg)` que convierte el texto a mayúsculas, lo invierte con `reverse()` y aplica cifrado César desplazando cada letra 3 posiciones a la derecha volviendo al inicio del abecedario si supera la `Z`. Se implementó `desencripta(String msg)` que aplica el proceso inverso restando 3 a cada letra, volviendo desde la `Z` si baja de la `A`, y finalmente aplica `reverse()` para recuperar el orden original. <br>
Se ha creado la clase `Cola.java` con un único atributo privado `tCola` de tipo `LinkedList<Object>`. El constructor por defecto inicializa la lista vacía. Se han añadido los métodos `meterEnCola(Object obj)` que inserta el objeto al final con `addLast()`, `sacarDeCola()` que extrae y elimina el primer elemento con `removeFirst()` devolviendo `null` si la cola está vacía, y `esColaVacia()` que delega en `isEmpty()` de la lista.

* **Turno 3 (Conductor Alumno A):** Implementación de la clase `Mensajeria.java` con el método estático `LeerByte()` que lee un `short` con `Leer.datoShort()`, valida que esté en el rango -128 a 127 y captura excepciones por entrada no numérica repitiendo la petición. Se implementó el `main` con un `do-while` que muestra el menú continuamente hasta elegir salir. La opción 1 crea un `new Mensaje()` por defecto y lo mete en cola mostrando confirmación. La opción 2 solicita `usuario`, `ip` y `texto` con `Leer.dato()`, construye un `new Mensaje(usuario, ip, texto)` y lo encola.

* **Turno 4 (Conductor Alumno B):** Implementación de la opción 3 que comprueba `esColaVacia()` antes de sacar un mensaje con `sacarDeCola()`, hace el cast a `Mensaje` y muestra por pantalla `getUsuario()`, `getFecha()`, `getIp()` y `getTexto()`. La opción 4 comprueba si quedan mensajes pendientes en cola y en tal caso solicita confirmación con `Leer.datoChar()`, convirtiendo la respuesta a mayúsculas con `Character.toUpperCase()` para permitir salir solo si el usuario introduce `S`.

## 3. Evidencia del Trabajo Síncrono
<img width="1920" height="1036" alt="Captura_Validacion_Llamada" src="https://github.com/user-attachments/assets/e22dd887-76ae-415f-8336-14514a602645" />
