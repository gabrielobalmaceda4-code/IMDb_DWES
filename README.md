# IMDb_DWES
# imdb_dwes

Proyecto del módulo **Desarrollo Web en Entorno Servidor** (2.º DAW). Versión reducida de IMDb con Spring Boot, JPA y MariaDB.

**Autor o autora:** Gabriel Iván Balmaceda Rivera

**Entrega actual:** `entrega-ut2`

## Modelo de clases

Este es el modelo de clases del enunciado general.

```mermaid
classDiagram
  direction LR
  class Movie {
    Integer id
    String name
    Integer year
    Float rating
    String posterUrl
  }
  class Director {
    Integer id
    String firstName
    String lastName
  }
  class Genre {
    Integer id
    String name
  }
  class Actor {
    Integer id
    String firstName
    String lastName
    Gender gender
  }
  class Role {
    Integer id
    String characterName
  }
  class Gender {
    <<enumeration>>
    M
    F
  }
  class User {
    Long id
    String username
    String email
    String password
    UserRole userRole
    boolean active
    LocalDateTime createdAt
  }
  class UserRole {
    <<enumeration>>
    USER
    ADMIN
  }
  class Comment {
    Long id
    String text
    LocalDateTime createdAt
    LocalDateTime updatedAt
  }
  class MovieList {
    Long id
    String name
    String description
    LocalDateTime createdAt
  }
  Movie "1..*" -- "1..*" Director : dirigida por
  Movie "*" -- "1..*" Genre : clasificada en
  Actor "1" -- "*" Role : interpreta
  Movie "1" -- "*" Role : reparto
  Actor ..> Gender
  User ..> UserRole
  User "1" -- "*" Comment : escribe
  Movie "1" -- "*" Comment : recibe
  User "1" -- "*" MovieList : crea
  MovieList "*" --> "*" Movie : contiene
```

## Cómo arrancar

1. **Requisitos:** JDK 21, MariaDB e IntelliJ IDEA.
2. Crear la base de datos `imdb_dwes` y ejecutar el script inicial `imdb_dwes_entidades.sql` en HeidiSQL para crear las tablas e insertar los datos originales.
3. Comprobar el fichero `src/main/resources/application.properties`. Configurar el acceso a MariaDB según el usuario y contraseña del equipo:

   ```properties
   spring.datasource.url=jdbc:mariadb://localhost:3306/imdb_dwes
   spring.datasource.username=root
   spring.datasource.password=
   ```

4. Comprobar que `imdb_dwes_relaciones.sql` está dentro de `src/main/resources/`. Este segundo script se ejecuta automáticamente al iniciar la aplicación, después de que Hibernate actualice el esquema.
5. Abrir el proyecto en IntelliJ IDEA y ejecutar la clase `ImdbApplication`.
6. Si la configuración es correcta, Spring Boot iniciará la aplicación, Hibernate comprobará el mapeo de las entidades y se ejecutarán las comprobaciones de `ComprobacionesConsola` en el terminal.

## Qué hace

### Entrega 1 · UT2

- Se han mapeado las ocho entidades del modelo (`Movie`, `Director`, `Genre`, `Actor`, `Role`, `User`, `Comment` y `MovieList`) mediante JPA.
- Se han configurado las relaciones entre entidades, incluyendo relaciones `@ManyToMany`, `@OneToMany` y `@ManyToOne`.
- Se han definido los enumerados `Gender` y `UserRole`.
- Se han creado ocho repositorios Spring Data JPA con consultas derivadas, JPQL y SQL nativo.
- Se han implementado las clases `CatalogoOperaciones` y `UsuarioOperaciones` para realizar operaciones de consulta y escritura.
- La clase `ComprobacionesConsola` ejecuta pruebas para verificar el funcionamiento de los repositorios, las relaciones y las operaciones sobre usuarios, comentarios y listas.

## Cómo se prueba

1. Iniciar MariaDB y comprobar que existe la base de datos `imdb_dwes`.
2. Ejecutar `ImdbApplication` desde IntelliJ IDEA.
3. Comprobar en la consola los resultados de `ComprobacionesConsola`, incluyendo:
    - El número de registros de las entidades principales.
    - Las diez películas mejor valoradas.
    - Las búsquedas de películas por género y año.
    - Las fichas y filmografías de películas, directores y actores.
    - El recuento de películas por género.
    - Las operaciones de creación y edición de comentarios.
    - La creación de listas y la comprobación de duplicados.
    - La prueba de rollback de una operación fallida.
4. Comprobar en MariaDB que las tablas de relaciones mantienen los registros esperados después de iniciar la aplicación dos veces:

   | Tabla | Registros esperados |
      |---|---:|
   | `movies_directors` | 41 |
   | `movies_genres` | 103 |
   | `roles` | 1989 |

5. La salida completa de una ejecución correcta se encuentra en el fichero `salida-consola.txt`, situado en la raíz del proyecto.

## Decisiones y limitaciones

### 1. Lado propietario de cada relación muchos a muchos

En la relación entre películas y directores, el lado propietario es `Movie.directors`, que define la tabla intermedia `movies_directors`. Por su parte, `Director.movies` utiliza `mappedBy = "directors"` y es el lado inverso. Entre películas y géneros ocurre lo mismo: `Movie.genres` es propietaria y `Genre.movies` es inversa. En `MovieList.movies`, la relación es unidireccional y `MovieList` es la propietaria.

### 2. Por qué `Role` es una entidad propia y no un `@ManyToMany` directo

La relación entre actores y películas necesita guardar información adicional: el personaje que interpreta cada actor. Ese dato se almacena en la columna `role`, mapeada mediante el atributo `Role.characterName`. Por eso `Role` tiene su propia entidad e identificador. Además, contiene dos relaciones `@ManyToOne`, una hacia `Actor` y otra hacia `Movie`.

### 3. Por qué usamos `Set` en lugar de `List` en las colecciones

Utilizamos `Set` en las relaciones muchos a muchos para evitar elementos duplicados dentro de las colecciones. Esto es importante en `MovieList.movies`, porque una misma película no debe aparecer dos veces en una lista. Además, el mapeo de las tablas intermedias permite utilizar claves primarias compuestas, necesarias para que `INSERT IGNORE` del script SQL evite insertar relaciones duplicadas.

### 4. Mapeo de enumerados y restricciones de la base de datos

En `Actor.gender` y `User.userRole` utilizamos `@Enumerated(EnumType.STRING)` para almacenar los valores de los enumerados como texto. En `Actor.gender` se mantiene además la definición `char(1)`. Utilizamos `nullable = false`, restricciones `unique` y `@UniqueConstraint` en `MovieList` para proteger los datos. `Movie.rating` permite valores nulos porque hay películas originales que no tienen una valoración registrada.

### 5. Por qué evitamos `@Data` y excluimos relaciones en `@ToString`

En las entidades utilizamos anotaciones de Lombok por separado, como `@Getter`, `@Setter`, `@NoArgsConstructor` y `@ToString`. Evitamos `@Data` porque genera automáticamente métodos que pueden recorrer las relaciones bidireccionales y provocar llamadas recursivas hasta producir un `StackOverflowError`. Por eso excluimos las asociaciones mediante `@ToString.Exclude`, evitando también acceder accidentalmente a relaciones `LAZY` fuera de una sesión.

### 6. Para qué usamos `@Transactional` y cuándo aparece `LazyInitializationException`

Utilizamos `@Transactional(readOnly = true)` en `CatalogoOperaciones` para realizar consultas que necesitan acceder a relaciones `LAZY` mientras la sesión de Hibernate permanece abierta. En `UsuarioOperaciones` utilizamos `@Transactional` para agrupar operaciones de escritura y garantizar su atomicidad. Si intentamos acceder a una colección `LAZY` después de cerrar la sesión, puede producirse una `LazyInitializationException`.

### 7. Por qué utilizamos `Integer` y `Long` para los identificadores

En las entidades originales del catálogo (`Movie`, `Director`, `Genre`, `Actor` y `Role`) utilizamos identificadores `Integer`, porque corresponden a las columnas identificadoras del modelo y de las tablas originales.

En las entidades propias de la aplicación (`User`, `Comment` y `MovieList`) utilizamos `Long`, que ofrece un rango de valores mayor y permite disponer de más identificadores si la aplicación crece.

Los dos tipos son compatibles con JPA y se utilizan como identificadores generados automáticamente mediante `GenerationType.IDENTITY`.
### Limitaciones

- Esta entrega se centra en el modelo de entidades JPA, los repositorios y las comprobaciones mediante consola.
- No se ha implementado todavía una interfaz web para interactuar con la aplicación.

## Uso de IA

Se ha utilizado ChatGPT como herramienta de apoyo durante el desarrollo para resolver dudas sobre JPA, Spring Data, las relaciones entre entidades, las consultas de los repositorios y la configuración de MariaDB. También se ha utilizado para revisar errores, comprender las decisiones de mapeo y organizar la documentación. El código se ha integrado y comprobado en el entorno de desarrollo del proyecto.