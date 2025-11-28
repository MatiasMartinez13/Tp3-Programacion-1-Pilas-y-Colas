Listas Enlazadas

Este proyecto implementa un sistema académico utilizando listas enlazadas simples para gestionar información de estudiantes dentro de una universidad. El trabajo aplica los conceptos fundamentales de nodos, estructuras dinámicas y algoritmos de recorrido, ordenamiento y búsqueda.

 Estructura del Proyecto
src/
 ├── Nodo.java
 ├── ListaEnlazada.java
 ├── MiembroUniversidad.java
 ├── Estudiante.java
 ├── Profesor.java
 ├── Universidad.java
 └── Main.java

 Componentes Principales
 1. Nodo

Representa cada elemento de la lista.

Contiene:

dato → objeto almacenado

siguiente → referencia al próximo nodo

 2. ListaEnlazada

Implementa una lista enlazada simple con operaciones básicas:

agregar(Object dato)

getPrimero()

obtener(int indice)

eliminar(int indice)

tamaño()

Conversión entre array ↔ lista

 3. MiembroUniversidad

Clase base para todos los miembros de la universidad (estudiantes, profesores, etc.).
Incluye un método:

obtenerInformacionCompleta()

 4. Estudiante

Representa un estudiante con:

nombre

apellido

dni

Métodos getter
Incluye comparaciones por apellido para ordenamientos y búsquedas.

 5. Universidad

Clase que gestiona los miembros y provee algoritmos:

Agregar miembros a la lista

Listar miembros

Ordenar estudiantes por apellido (Selection Sort)

Búsqueda binaria de estudiantes por apellido

Conversión de listas ↔ arrays para aplicar algoritmos

 6. Main

Contiene la ejecución principal:

Creación de estudiantes

Agregado a la universidad

Listado

Ordenamiento

Búsqueda binaria

 Algoritmos Implementados
 Ordenamiento (Selection Sort)

Aplica sobre un array de estudiantes según apellido.

 Búsqueda Binaria

Permite encontrar un estudiante en el array previamente ordenado.

 Recorrido secuencial por Lista Enlazada

Siempre utilizando nodos y referencias, sin índices.

