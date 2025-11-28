
## Descripción
El objetivo de esta etapa es demostrar el manejo de estructuras LIFO y FIFO para resolver problemas comunes en sistemas de gestión, como el historial de acciones ("Deshacer") y el procesamiento de solicitudes por orden de llegada.

## Funcionalidades Nuevas

### 1. Historial de Cambios de Notas (Uso de Pila / Stack)
Implementamos una estructura **LIFO (Last In, First Out)** para registrar las modificaciones en las notas de los alumnos.
* **Clase:** `HistorialCambios`
* **Estructura:** `Pila` (basada en `ListaEnlazada`).
* **Funcionalidad:** Permite "apilar" cada cambio de nota y "desapilar" para deshacer el último cambio realizado, restaurando el valor anterior.
* **Entidad:** `CambioNota` (registra alumno, materia, nota anterior, nota nueva y fecha).

### 2. Gestor de Inscripciones (Uso de Cola / Queue)
Implementamos una estructura **FIFO (First In, First Out)** para gestionar las solicitudes de inscripción a materias.
* **Clase:** `GestorInscripciones`
* **Estructura:** `Cola` (basada en `ListaEnlazada`).
* **Funcionalidad:** Garantiza la equidad en el procesamiento; el primer estudiante en solicitar la inscripción es el primero en ser procesado.
* **Entidad:** `SolicitudInscripcion`.

### 3. Métodos Recursivos
Se implementaron algoritmos recursivos para operaciones sobre las estructuras:
* Conteo de elementos en la Pila.
* Procesamiento total ("vaciar") de la Cola de inscripciones.

---

##  Estructura del Proyecto

### Núcleo (Estructuras de Datos)
* **`ListaEnlazada.java`**: Se añadieron métodos para soportar el comportamiento de pila/cola (`agregarAlInicio`, `eliminarInicio`).
* **`Pila.java`**: Implementación de comportamiento LIFO.
* **`Cola.java`**: Implementación de comportamiento FIFO.
* **`Nodo.java`**: Clase base para los elementos dinámicos.

### Lógica de Negocio
* **`Universidad.java`**: Controlador principal que integra el `HistorialCambios` y el `GestorInscripciones`.
* **`HistorialCambios.java`**: Gestiona la pila de cambios.
* **`GestorInscripciones.java`**: Gestiona la cola de solicitudes.

### Entidades
* `CambioNota.java`
* `SolicitudInscripcion.java`
* *(Clases previas: Estudiante, Profesor, Materia, Persona, etc.)*

---

##  Ejemplos de Uso

### Ejemplo: Deshacer un cambio de nota
```java
