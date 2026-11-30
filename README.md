# Proyecto de árboles binarios

Programa de consola en Java para trabajar con árboles AVL, árboles Red-Black y árboles de expresiones aritméticas. El proyecto está organizado en paquetes para separar la interfaz de consola (`cli`), los modelos de nodos (`model`), las estructuras y algoritmos (`service`) y la lectura y presentación de datos (`util`).

## Requisitos

- JDK 17 o posterior.
- Una terminal con PowerShell, Bash u otro intérprete de comandos.
- No se requiere Maven ni Gradle.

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

## Uso

El programa presenta un menú principal para elegir una estructura y regresar al menú anterior. Las claves de los árboles de búsqueda son números enteros. En el árbol Red-Black, las claves duplicadas se ignoran; la opción de mostrar indica el color de cada nodo.

El evaluador de expresiones admite números enteros y decimales, paréntesis y los operadores binarios `+`, `-`, `*`, `/` y `^`. Respeta precedencia y asociatividad (la potencia es asociativa por la derecha). Por ejemplo, `3 + 4 * (2 - 1)` corresponde a la RPN `3 4 2 1 - * +` y su resultado es `7.0`. No admite operadores unarios ni multiplicación implícita, por lo que los negativos deben expresarse, por ejemplo, como `0 - 3`.

## Estado de implementación

- **Red-Black:** inserción, búsqueda, eliminación y visualización están conectadas al menú.
- **AVL:** los algoritmos de inserción y eliminación están en `service/AVLTree.java`, pero las opciones del menú todavía no invocan esas operaciones; búsqueda y visualización también están pendientes.
- **Expresiones aritméticas:** `service/ArithmeticExpressionTree.java` contiene tokenización, conversión a postfija, construcción del árbol, recorrido postorden y evaluación RPN. La interfaz de consola todavía no está conectada a esos métodos ni muestra el árbol.

Por lo tanto, la experiencia completa de AVL y expresiones aún está en desarrollo. Esta sección describe el comportamiento comprobado en el código actual y debe actualizarse cuando se terminen de integrar esos menús.

## Estructura del código

```text
src/
├── Main.java
├── cli/       # Menús de consola
├── model/     # Nodos y colores
├── service/   # Árboles y algoritmos
└── util/      # Impresión y lectura de entradas
```

## Archivos ignorados

El `.gitignore` excluye bytecode (`*.class`), salidas de compilación (`out/`, `build/`, `target/`), configuraciones locales de IntelliJ, Eclipse y NetBeans, caché de Gradle, registros y paquetes generados. El código fuente y los recursos dentro de `src/` se mantienen bajo control de versiones.
