# Proyecto de árboles binarios

Aplicación interactiva de consola escrita en Java para explorar tres estructuras: árboles AVL, árboles Red-Black y árboles binarios de expresiones aritméticas. Los menús permiten operar con las estructuras durante una misma sesión, y el proyecto incluye documentación de la API generada con Javadoc.

## Requisitos

- JDK 17 o posterior.
- Una terminal con PowerShell, Bash u otro intérprete de comandos.
- No se requiere Maven ni Gradle.

## Funcionalidades

### Árbol AVL

- Insertar, buscar, eliminar y mostrar claves enteras.
- Mantener el balance después de inserciones y eliminaciones mediante rotaciones simples y dobles.
- Ignorar claves duplicadas.
- Mostrar la estructura jerárquica del árbol.

### Árbol Red-Black

- Insertar, buscar, eliminar y mostrar claves enteras.
- Reparar las propiedades del árbol mediante recoloreo y rotaciones.
- Ignorar claves duplicadas y mostrar el color de cada nodo.

### Árbol de expresiones aritméticas

- Ingresar una expresión infija y visualizar su árbol binario.
- Convertir la expresión a notación polaca inversa (RPN) mediante un recorrido postorden.
- Evaluar la RPN con una pila y mostrar la secuencia y el resultado.
- Reconocer números enteros y decimales, paréntesis y los operadores binarios `+`, `-`, `*`, `/` y `^`. La potencia se agrupa de derecha a izquierda.
- Rechazar operadores unarios y multiplicación implícita. Para representar un número negativo, se puede escribir como una resta, por ejemplo, `0 - 3`.

Las claves de búsqueda de AVL y Red-Black son enteros. Al regresar al menú principal y volver a entrar a un submenú, los datos permanecen disponibles durante la ejecución del programa.

## Organización

El código se separa por responsabilidad:

- `src/cli/`: menús y flujo de interacción.
- `src/model/`: nodos, enlaces y colores.
- `src/service/`: algoritmos de árboles y evaluación de expresiones.
- `src/util/`: lectura de entradas y presentación de menús.
- `docs/api/`: documentación navegable de clases y métodos generada con Javadoc.

## Compilar y ejecutar

Ejecuta los comandos desde la carpeta raíz del repositorio.

### PowerShell

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -d out $files
java -cp out Main
```

### Linux, macOS o Git Bash

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out Main
```

Los archivos compilados se guardan en `out/`, que está excluido del control de versiones.

## Documentación y videos

- [Documentación de la API](docs/api/index.html): paquetes, clases y métodos del proyecto.
- [Explicación de la implementación](https://youtu.be/7oVT-t94ciM): recorrido detallado de las estructuras y sus algoritmos.
- [Manual de usuario en video](https://youtu.be/QR3FPfvU4qM): navegación por los menús y uso de las operaciones.

## Estructura del repositorio

```text
src/
├── Main.java
├── cli/       # Menús de consola
├── model/     # Nodos y colores
├── service/   # Árboles y algoritmos
└── util/      # Impresión y lectura de entradas

docs/
└── api/       # Documentación Javadoc
```
