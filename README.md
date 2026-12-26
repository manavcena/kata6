# Kata 6 - Persistencia con SQLite

Práctica individual de Ingeniería de Software 2 (ULPGC). La idea es leer datos desde una base de datos SQLite manteniendo el dominio y el caso de uso desacoplados mediante una interfaz de repositorio, de forma que se pueda cambiar entre SQLite y un origen en memoria sin tocar la lógica.

Vídeo explicativo (máx. 7 min): [Ver vídeo](https://youtu.be/qRlOYI391qs)

## Requisitos

- OpenJDK 27
- Maven
- Driver `org.xerial:sqlite-jdbc` versión `3.55.0.0`

## Estructura

El código está en `src/main/java/software/ulpgc/katas/` y los datos en `data/`:

- `Book.java`: record del dominio, sin referencias a SQL.
- `BookRepository.java`: interfaz que actúa como puerto de salida.
- `SqliteBookRepository.java`: adaptador que lee de `data/kata6.db`, mapea las filas y gestiona errores.
- `InMemoryBookRepository.java`: adaptador alternativo con los mismos libros en memoria.
- `BookService.java`: caso de uso, solo conoce `BookRepository`.
- `Main.java`: ejecuta y compara ambos adaptadores.
- `data/init.sql` y `data/kata6.db`: script SQL y base de datos usada.

## Compilar y ejecutar

Desde IntelliJ IDEA basta con abrir el proyecto como Maven, esperar a que descargue `sqlite-jdbc` y ejecutar `software.ulpgc.katas.Main`.

Desde terminal:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="software.ulpgc.katas.Main"
```

En JDK 27 aparece un warning de acceso nativo al cargar el driver SQLite; no afecta a la ejecución. Si se quiere ocultar, se puede añadir `--enable-native-access=ALL-UNNAMED` en las VM options.

## Repeticiones

La kata se hizo en 3 pasos manteniendo la misma estructura (conexión, consulta, mapeo, puerto y ejecución desde `Main`):

1. **Repetición 1:** implementación inicial leyendo todos los libros desde SQLite con el puerto `BookRepository` y comparando con `InMemoryBookRepository`.
2. **Repetición 2 (`Repetition 2: sort SQLite query by title descending`):** cambio pequeño en la consulta de `SqliteBookRepository` añadiendo `ORDER BY title DESC`.
3. **Repetición 3 (`Repetition 3: validate database file existence before connecting`):** comprobación de existencia de `data/kata6.db` antes de abrir la conexión para lanzar un error claro en lugar de crear una base de datos vacía.

## Verificación

Ejecución normal con `data/kata6.db` presente:

```text
SQLite:  Total books: 3 -> [Book[id=3, title=Refactoring, author=Martin Fowler], Book[id=2, title=Designing Data-Intensive Applications, author=Martin Kleppmann], Book[id=1, title=Clean Code, author=Robert C. Martin]]
Memory:  Total books: 3 -> [Book[id=1, title=Clean Code, author=Robert C. Martin], Book[id=2, title=Designing Data-Intensive Applications, author=Martin Kleppmann], Book[id=3, title=Refactoring, author=Martin Fowler]]
```

Prueba de fallo controlado: al renombrar temporalmente `data/kata6.db` a `data/kata6.db.bak` y volver a ejecutar `Main`, salta `IllegalStateException: Database file not found: data/kata6.db` en lugar de devolver una lista vacía. Además, `Connection`, `PreparedStatement` y `ResultSet` se cierran con `try-with-resources`, `ResultSet` no sale del adaptador y cualquier `SQLException` se relanza con mensaje descriptivo.
