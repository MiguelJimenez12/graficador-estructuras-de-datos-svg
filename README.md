# Graficador de Estructuras de Datos en SVG
---
## Descripción

Este proyecto implementa un programa capaz de leer una representación textual de diversas estructuras de datos y generar una representación gráfica de las mismas en formato **SVG (Scalable Vector Graphics)**.

El programa recibe una descripción de una estructura de datos y sus elementos, construye la estructura correspondiente y genera un documento SVG que puede visualizarse en cualquier navegador web moderno.

---

## Estructuras Soportadas

* Lista
* Pila
* Cola
* Árbol Binario Completo
* Árbol Binario Ordenado
* Árbol AVL
* Árbol Rojinegro
* Gráfica

---

## Características

* Lectura desde archivos de texto.
* Lectura desde la entrada estándar.
* Validación de la entrada.
* Generación automática de documentos SVG.
* Implementación orientada a objetos.
* Uso de las estructuras de datos desarrolladas durante el curso.

---

## Estructura del Proyecto

| Clase                                 | Descripción                                |
| ------------------------------------- | ------------------------------------------ |
| `Proyecto2.java`                      | Punto de entrada principal del programa.   |
| `Entrada.java`                        | Lectura y procesamiento de la entrada.     |
| `Graficador.java`                     | Clase base para la generación de SVG.      |
| `GraficadorLista.java`                | Graficador de listas.                      |
| `GraficadorPila.java`                 | Graficador de pilas.                       |
| `GraficadorCola.java`                 | Graficador de colas.                       |
| `GraficadorArbolBinario.java`         | Funcionalidad común para árboles binarios. |
| `GraficadorArbolBinarioCompleto.java` | Graficador de árboles binarios completos.  |
| `GraficadorArbolBinarioOrdenado.java` | Graficador de árboles binarios ordenados.  |
| `GraficadorArbolAVL.java`             | Graficador de árboles AVL.                 |
| `GraficadorArbolRojinegro.java`       | Graficador de árboles rojinegros.          |
| `GraficadorGrafica.java`              | Graficador de gráficas.                    |

---

## Compilación

Compilar el proyecto:

```bash
mvn compile
```

Generar el archivo JAR:

```bash
mvn package
```

---

## Ejecución

### Linux y macOS

Generar un SVG a partir de un archivo de entrada:

```bash
java -jar target/proyecto2.jar entrada.txt > estructura.svg
```

Abrir el SVG:

```bash
xdg-open estructura.svg
```

En macOS:

```bash
open estructura.svg
```

---

### Windows (PowerShell)

Generar un SVG:

```powershell
java -jar target/proyecto2.jar entrada.txt > estructura.svg
```

Abrir el SVG:

```powershell
start estructura.svg
```

---

## Uso con Entrada Estándar

### Linux y macOS

```bash
java -jar target/proyecto2.jar > estructura.svg
```

Finalizar la entrada con:

```text
Ctrl + D
```

### Windows (PowerShell)

```powershell
java -jar target/proyecto2.jar > estructura.svg
```

Finalizar la entrada con:

```text
Ctrl + Z
```

y posteriormente presionar `Enter`.

---

## Ejemplo

Archivo `entrada.txt`:

```text
ArbolAVL
7 3 9 1 5 8 10
```

Generar el SVG:

```bash
java -jar target/proyecto2.jar entrada.txt > arbol.svg
```

El archivo `arbol.svg` puede abrirse en cualquier navegador web para visualizar la representación gráfica de la estructura.

---

## Tecnologías Utilizadas

* Java
* Maven
* SVG (Scalable Vector Graphics)

---

## Créditos

Proyecto realizado por **Miguel Ángel Jiménez Ramírez** para la materia **Estructuras de Datos** de la Facultad de Ciencias de la UNAM.

La especificación y los requerimientos del proyecto fueron proporcionados por el profesor **Canek Peláez Valdés**.
