# 🎓 Sistema de Gestión de Alumnos — Versión 1.0


**Tecnología:** Java 21 · **Tipo:** aplicación de consola · **Almacenamiento:** archivos de texto · **Arquitectura:** tres capas

---

## 🎯 Objetivos de aprendizaje

Un centro educativo necesita una aplicación para registrar alumnos y consultar los datos almacenados.

Vamos a desarrollar una primera versión de esta aplicación utilizando archivos de texto para guardar la información.

Además de practicar `BufferedReader`, `BufferedWriter` y `try-with-resources`, aprenderemos a **organizar una aplicación en tres capas**, separando sus responsabilidades.

Trabajaremos con `Path`, `Files`, `ArrayList`, clases, objetos, métodos y excepciones.

Esta será la **primera versión de un proyecto que ampliaremos en próximas clases**.

---

## 🏗️ 1. Organización de la aplicación

Nuestra aplicación tendrá tres capas:

| Capa         | Clase              | Responsabilidad                              |
| ------------ | ------------------ | -------------------------------------------- |
| Presentación | `Main`             | Mostrar el menú e interactuar con el usuario |
| Negocio      | `AlumnoService`    | Coordinar las operaciones sobre alumnos      |
| Datos        | `AlumnoRepository` | Guardar y recuperar alumnos del archivo      |

Además, utilizaremos una clase `Alumno` para representar los datos de cada estudiante.

### Estructura del proyecto

```text
GestionAlumnos/
├── Main.java
├── Alumno.java
├── AlumnoService.java
├── AlumnoRepository.java
└── datos/
    └── alumnos.txt
```

El archivo `alumnos.txt` se creará automáticamente cuando registremos el primer alumno.

Por ahora, todas las clases estarán en el mismo directorio y no utilizaremos paquetes.

### Comunicación entre capas

```text
        USUARIO
           |
           v
         Main
     (Presentación)
           |
           v
     AlumnoService
       (Negocio)
           |
           v
    AlumnoRepository
         (Datos)
           |
           v
       alumnos.txt
```

> [!IMPORTANT]
> **Regla de oro:** solamente `AlumnoRepository` puede leer o escribir archivos.

> `Main` y `AlumnoService` no deben utilizar `BufferedReader` ni `BufferedWriter`.

---

## 🧑‍🎓 2. Crear la clase `Alumno`

La clase `Alumno` representará a un estudiante.

### Requisitos

1. Crear una clase llamada `Alumno`.
2. Declarar tres atributos privados: 
   - `nombre` (`String`).
   - `edad` (`int`).
   - `ciclo` (`String`).
3. Crear un constructor que inicialice los atributos.
4. Crear los getters correspondientes.
5. Sobrescribir `toString()` para mostrar los datos del alumno.

### Ejemplo de utilización

```java
Alumno alumno = new Alumno("Ana", 20, "DAM");

System.out.println(alumno);
```

Salida esperada:

```text
Ana - 20 años - DAM
```

> [!IMPORTANT]
> La clase `Alumno` no debe acceder a archivos ni solicitar información al usuario.

---

## 💾 3. Crear la capa de datos — `AlumnoRepository`

Esta clase será responsable de guardar y recuperar los alumnos.

Los datos se almacenarán en:

```text
datos/alumnos.txt
```

Cada alumno ocupará una línea con el siguiente formato:

```text
Nombre;Edad;Ciclo
```

Ejemplo:

```text
Ana;20;DAM
Pedro;22;DAW
Lucia;19;DAM
```

### Estructura inicial

```java
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class AlumnoRepository {

    private Path ruta;

    public AlumnoRepository(Path ruta) {
        this.ruta = ruta;
    }

    public void guardar(Alumno alumno) throws IOException {
        // Pendiente
    }

    public ArrayList<Alumno> obtenerTodos() throws IOException {
        // Pendiente
        return new ArrayList<>();
    }
}
```

### Parte A — Implementar guardar()

El método recibirá un objeto `Alumno` y lo añadirá al archivo.

**Requisitos:**

1. Obtener el nombre, la edad y el ciclo mediante los getters.
2. Construir un `String` con el formato `Nombre;Edad;Ciclo`.
3. Crear el directorio `datos` si todavía no existe.
4. Abrir el archivo utilizando `Files.newBufferedWriter()`.
5. Utilizar `StandardOpenOption.CREATE` y `StandardOpenOption.APPEND`.
6. Escribir el registro mediante `write()`.
7. Añadir un salto de línea mediante `newLine()`.
8. Utilizar `try-with-resources` para cerrar el escritor.

**Pista:**

```java
String registro = alumno.getNombre() + ";"
        + alumno.getEdad() + ";"
        + alumno.getCiclo();
```

Si registramos dos alumnos, el archivo deberá contener:

```text
Ana;20;DAM
Pedro;22;DAW
```

Los registros anteriores deben conservarse.

### Parte B — Implementar obtenerTodos()

El método deberá leer el archivo y devolver una lista de objetos `Alumno`.

**Requisitos:**

1. Crear un `ArrayList<Alumno>` vacío.
2. Comprobar si existe el archivo mediante `Files.exists()`.
3. Si no existe, devolver la lista vacía.
4. Abrir el archivo utilizando `Files.newBufferedReader()`.
5. Leer las líneas mediante `readLine()` y un bucle `while`.
6. Separar los campos de cada línea utilizando `split(";")`.
7. Convertir la edad a `int` mediante `Integer.parseInt()`.
8. Crear un objeto `Alumno` con los datos obtenidos.
9. Añadir el objeto a la lista.
10. Devolver la lista al finalizar.

**Pistas:**

```java
String[] campos = linea.split(";");

String nombre = campos[0];
int edad = Integer.parseInt(campos[1]);
String ciclo = campos[2];

Alumno alumno = new Alumno(nombre, edad, ciclo);
```

Por ahora, suponemos que todos los registros tienen el formato correcto.

> [!IMPORTANT]
> `obtenerTodos()` devuelve objetos `Alumno`, no cadenas de texto.

---

## ⚙️ 4. Crear la capa de negocio — `AlumnoService`

Esta clase se encargará de coordinar las operaciones de la aplicación.

No necesita conocer cómo se almacenan los alumnos. Simplemente utilizará los métodos del repositorio.

### Estructura inicial

```java
import java.io.IOException;
import java.util.ArrayList;

public class AlumnoService {

    private AlumnoRepository repository;

    public AlumnoService(AlumnoRepository repository) {
        this.repository = repository;
    }

    public void registrarAlumno(
            String nombre, int edad, String ciclo)
            throws IOException {

        // Pendiente
    }

    public ArrayList<Alumno> listarAlumnos()
            throws IOException {

        // Pendiente
        return new ArrayList<>();
    }
}
```

### Parte A — Implementar registrarAlumno()

El método deberá:

1. Recibir nombre, edad y ciclo como parámetros.
2. Crear un objeto `Alumno` con esos datos.
3. Llamar al método `guardar()` del repositorio.

**Pista:**

```java
Alumno alumno = new Alumno(nombre, edad, ciclo);
```

### Parte B — Implementar listarAlumnos()

El método deberá:

1. Llamar a `repository.obtenerTodos()`.
2. Devolver la lista obtenida.

> [!IMPORTANT]
> `AlumnoService` no debe utilizar `Scanner`, `BufferedReader` ni `BufferedWriter`.

---

## 🖥️ 5. Crear la capa de presentación — `Main`

La clase `Main` será responsable de mostrar el menú y comunicarse con el usuario.

### Preparación

En el método `main()`, crea los objetos necesarios:

```java
Path ruta = Path.of("datos", "alumnos.txt");

AlumnoRepository repository =
        new AlumnoRepository(ruta);

AlumnoService service =
        new AlumnoService(repository);
```

A partir de este momento, `Main` deberá utilizar los métodos de `AlumnoService` para trabajar con los alumnos.

### Menú

```text
===== GESTION DE ALUMNOS =====

1. Registrar alumno
2. Mostrar alumnos
3. Salir

Selecciona una opcion:
```

### Requisitos

1. Utilizar `Scanner` para leer las opciones.
2. Mantener el menú mediante un bucle `while` o `do-while`.
3. Utilizar `switch` para gestionar las opciones.
4. Mostrar un mensaje cuando la opción sea incorrecta.
5. Finalizar cuando el usuario seleccione la opción 3.

### Opción 1 — Registrar alumno

1. Solicitar nombre, edad y ciclo.
2. Guardar los datos en variables.
3. Llamar a `service.registrarAlumno()`.
4. Mostrar un mensaje confirmando el registro.
5. Capturar las posibles excepciones.

Ejemplo:

```text
Nombre: Ana
Edad: 20
Ciclo: DAM

Alumno registrado correctamente.
```

### Opción 2 — Mostrar alumnos

1. Llamar a `service.listarAlumnos()`.
2. Recibir el `ArrayList<Alumno>`.
3. Comprobar si está vacío.
4. Si está vacío, mostrar un mensaje.
5. Si contiene alumnos, recorrerlo mediante un `for-each`.
6. Mostrar cada alumno utilizando su método `toString()`.

Ejemplo:

```text
===== ALUMNOS REGISTRADOS =====

Ana - 20 años - DAM
Pedro - 22 años - DAW
Lucia - 19 años - DAM
```

### Gestión de errores

Utiliza `try-catch` en `Main` para mostrar un mensaje comprensible cuando se produzca una `IOException`.

Para simplificar esta primera versión, suponemos que el usuario introduce una edad numérica válida.

---

## ✅ 6. Comprobar el funcionamiento

Una vez terminada la aplicación:

1. Ejecutar el programa.
2. Registrar tres alumnos.
3. Mostrar el listado y comprobar que aparecen los tres.
4. Salir del programa.
5. Ejecutarlo nuevamente.
6. Mostrar los alumnos sin registrar ninguno nuevo.
7. Comprobar que los registros anteriores siguen almacenados.
8. Registrar un cuarto alumno.
9. Comprobar que aparecen los cuatro.

### Resultado esperado

```text
GestionAlumnos/
├── Main.java
├── Alumno.java
├── AlumnoService.java
├── AlumnoRepository.java
└── datos/
    └── alumnos.txt
```

Contenido de `alumnos.txt`:

```text
Ana;20;DAM
Pedro;22;DAW
Lucia;19;DAM
Carlos;25;ASIR
```

---

## 📋 7. Preguntas para responder

1. ¿Qué responsabilidad tiene cada una de las tres capas?
2. ¿Por qué `Main` no utiliza directamente `BufferedWriter`?
3. ¿Qué ventaja tiene devolver un `ArrayList<Alumno>` en lugar de un `ArrayList<String>`?
4. ¿Por qué utilizamos `APPEND` al registrar alumnos?
5. ¿Qué ocurre si ejecutamos la aplicación varias veces?
6. ¿Qué clase modificaríamos si quisiéramos guardar los alumnos en otro formato?
7. ¿Qué tendríamos que cambiar si quisiéramos utilizar una base de datos en lugar de un archivo?

---

## 🚫 Restricciones técnicas

- ✅ Utilizar **Java 21**.
- ✅ Mantener las **cuatro clases** indicadas.
- ✅ Utilizar `BufferedReader` y `BufferedWriter` para acceder al archivo.
- ✅ Utilizar `try-with-resources`.
- ✅ Utilizar `ArrayList<Alumno>` para recuperar los registros.
- ❌ **No** utilizar `Files.readAllLines()`, `Files.readString()` ni `Files.writeString()`.
- ❌ **No** utilizar Streams ni expresiones lambda.
- ❌ **No** utilizar `Scanner` fuera de `Main`.
- ❌ **No** acceder a archivos desde `Main` ni desde `AlumnoService`.
- ❌ **No** mostrar mensajes por consola desde `AlumnoRepository` ni desde `AlumnoService`.

### 🎯 Objetivo final

 desarrollar una aplicación que permita registrar y consultar alumnos, manteniendo separadas las responsabilidades de presentación, negocio y datos.

> [!NOTE]
> Esta será nuestra **versión 1.0**. Conservaremos el proyecto para ampliarlo en próximas clases.
