Kata 2 - Entrada, salida y carga de datos

## Objetivo de la entrega

Familiarizarse con el uso de InputStream y OutputStream con el fin de conocer como recibir datos mediante streams, como validarlos y como producir una salida entendible.

## Dependencias y versión de JDK

El proyecto utiliza Maven como herramienta de construcción y no incluye dependencias externas en `pom.xml`, apoyándose únicamente en la biblioteca estándar de Java:

Versión de JDK: Java 25 
Gestor de construcción: Apache Maven 
Codificación de caracteres: UTF-8

## Estructura de la entrega y clases principales

El código fuente sigue la estructura estándar de Maven bajo el paquete `software.ulpgc.kata2`, organizado en las ramas `main` (entrega estable) y `develop` (desarrollo incremental):

* `pom.xml`: Descriptor del proyecto Maven configurado para compilar con Java 25 y codificación UTF-8.
* `.gitignore`: Exclusión de archivos en git.
* `src/main/java/software/ulpgc/kata2/Main.java`: Clase principal que mediante distintas variaciones define los datos de entrada en memoria, lee el flujo mediante `InputStream` y `BufferedReader.readAllLines()`, transforma las filas en objetos `Movie`, agrupa y cuenta las películas por director con `Collectors.groupingBy(Movie::director, Collectors.counting())` y escribe el resumen a través de un `OutputStream`.
* `src/main/java/software/ulpgc/kata2/Movie.java`: `record` inmutable con los atributos `name` (`String`), `year` (`int`), `director` (`String`) y `duration` (`int`).
* `src/main/resources/movies.tsv`: Recurso de datos TSV incluido en la estructura de la kata.

## Cómo compilar y ejecutar

Desde la raíz del repositorio en la terminal:

```bash
git clone [https://github.com/hugoperez107/kata2.git](https://github.com/hugoperez107/kata2.git)
cd kata2
mvn clean compile
mvn exec:java -Dexec.mainClass="software.ulpgc.kata2.Main"
```

También se puede ejecutar directamente desde IntelliJ IDEA abriendo el proyecto Maven con un SDK de Java 25 configurado y lanzando la clase `Main` (la cual emplea la firma compacta `static void main()`).

## Repetición de la kata y variación introducida

La kata se desarrolló de forma incremental sobre la rama `develop` antes de integrarse en `main` en su versión original y se desarrollaron en total tres repeticiones mediante repositorios clonados del original, manteniendo la estructura general pero con ligeras variaciones en la entrada/salida, cambiando el origen de entrada a URL y el destino de salida a fichero respectivamente.

## Evidencias de verificación y pruebas realizadas

Se comprobó el funcionamiento del parseo de columnas separadas por tabuladores (`\t`), la conversión numérica de año y duración, y la agrupación por director ejecutando `Main` con el conjunto de cuatro películas (`Nolan` con dos títulos, `Raimi` con uno y `Wachowski` con uno). La salida obtenida en consola fue:

```text
SUMMARY - MOVIES PER DIRECTOR
Raimi: 1 movie(s)
Wachowski: 1 movie(s)
Nolan: 2 movie(s)
```

## Vídeo explicativo

