# IMDb_DWES

# imdb_dwes

Proyecto del módulo **Desarrollo Web en Entorno Servidor** (2.º DAW). Versión reducida de IMDb desarrollada con Spring Boot, Spring MVC, Thymeleaf, JPA y MariaDB.

**Autor:** Gabriel Iván Balmaceda Rivera

**Entrega actual:** `entrega-ut3`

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

2. Crear una base de datos nueva llamada `imdb_dwes` en MariaDB.

3. Ejecutar el script `imdb_dwes_entidades.sql` para crear las tablas iniciales e insertar los datos originales del catálogo.

4. Comprobar el fichero `src/main/resources/application.properties` y adaptar los datos de conexión a MariaDB según la configuración del equipo:

   ```properties
   spring.datasource.url=jdbc:mariadb://localhost:3306/imdb_dwes
   spring.datasource.username=root
   spring.datasource.password=
   ```

5. Abrir el proyecto en IntelliJ IDEA y ejecutar la clase `ImdbApplication`. En este primer arranque, Hibernate comprueba las entidades y actualiza el esquema de la base de datos mediante la configuración `spring.jpa.hibernate.ddl-auto=update`.

6. Detener la aplicación y ejecutar manualmente el script `imdb_dwes_pruebas.sql` sobre la base de datos `imdb_dwes`. Este script incorpora los datos necesarios para comprobar las funcionalidades de la aplicación.

7. Volver a ejecutar `ImdbApplication` desde IntelliJ IDEA.

8. Abrir el navegador y acceder a:

   **http://localhost:8080/**

## Qué hace

### Entrega 1 · UT2

- Se han mapeado las ocho entidades del modelo (`Movie`, `Director`, `Genre`, `Actor`, `Role`, `User`, `Comment` y `MovieList`) mediante JPA.
- Se han configurado las relaciones entre entidades, incluyendo relaciones `@ManyToMany`, `@OneToMany` y `@ManyToOne`.
- Se han definido los enumerados `Gender` y `UserRole`.
- Se han creado ocho repositorios Spring Data JPA con consultas derivadas, JPQL y SQL nativo.
- Se han implementado las clases `CatalogoOperaciones` y `UsuarioOperaciones` para realizar operaciones de consulta y escritura.
- Se han realizado comprobaciones de los repositorios, las relaciones y las operaciones sobre usuarios, comentarios y listas.

### Entrega 2 · UT3 y UT4

Se ha incorporado una interfaz web con Spring MVC y Thymeleaf para consultar la información almacenada en MariaDB.

| Página | Ruta | Qué muestra |
|---|---|---|
| Portada | `GET /` | Las diez películas mejor valoradas, ordenadas por nota descendente y título como desempate. |
| Ficha de película | `GET /movies/{id}` | Cartel, datos de la película, géneros, directores, reparto y comentarios. |
| Ficha de actor | `GET /actors/{id}` | Datos del actor y su filmografía con los personajes interpretados. |
| Ficha de director | `GET /directors/{id}` | Datos del director y películas dirigidas ordenadas por año. |
| Lista de películas | `GET /lists/{id}` | Nombre, descripción, propietario y películas de la lista. |

También se han incorporado páginas de error personalizadas para las solicitudes incorrectas y los recursos no encontrados, junto con fragmentos Thymeleaf reutilizables para la cabecera, el pie de página y la configuración de cada página.

## Cómo se prueba

Se han realizado las comprobaciones desde el navegador, verificando tanto el contenido mostrado como los códigos de respuesta HTTP.

| N.º | Dirección o comprobación | Resultado esperado | Resultado |
|---|---|---|---|
| 1 | `/` | Diez películas mejor valoradas, ordenadas correctamente y sin películas sin nota. | OK |
| 2 | `/movies/207992` | Ficha de Matrix (1999), nota 8.5, géneros, directores, 36 papeles y 3 comentarios. | OK |
| 3 | `/movies/30959` | Ficha de Batman Begins (2005), sin nota y sin comentarios. | OK |
| 4 | `/actors/22591` | Ficha de Kevin Bacon con nueve películas en su filmografía. | OK |
| 5 | `/directors/78273` | Ficha de Quentin Tarantino con sus cuatro películas del catálogo. | OK |
| 6 | `/lists/1` | Lista Ciencia ficción, creada por `ana`, con descripción y seis películas ordenadas. | OK |
| 7 | Rutas inexistentes y parámetros incorrectos | Respuestas 404 y 400 con las páginas de error correspondientes. | OK |

**Comprobación 7: detalle de los errores**

| Dirección | Código HTTP | Resultado |
|---|---:|---|
| `/movies/9999` | 404 | Película no encontrada. |
| `/actors/9999` | 404 | Actor no encontrado. |
| `/lists/999` | 404 | Lista no encontrada. |
| `/no/existe` | 404 | Página inexistente. |
| `/movies/abc` | 400 | Parámetro de ruta con formato incorrecto. |

Los códigos de estado se han comprobado desde las herramientas de desarrollador del navegador, en la pestaña **Red (Network)**.

## Decisiones y limitaciones

### 1. Recorrido de una petición y gestión del error 404

Cuando el navegador solicita `GET /movies/9999`, Spring MVC recibe la petición mediante `DispatcherServlet` y la dirige a `MovieController.detail()`. Este controlador llama al método de consulta de `MovieService`, cuya implementación busca la película mediante `MovieRepository.findById()`. Al no encontrarla, se lanza `NoEncontradoException`, que captura `ManejadorErrores.noEncontrado()`. La anotación `@ResponseStatus(HttpStatus.NOT_FOUND)` es la que establece el código HTTP 404 y se muestra la plantilla `error/404.html`.

### 2. Uso de DTO en los controladores

Los controladores utilizan DTO, como `MovieSummaryDto` y `MovieDetailDto`, para enviar a las vistas únicamente los datos necesarios, sin exponer directamente las entidades ni sus relaciones internas. Esto también evita mostrar accidentalmente información sensible, como la contraseña de un usuario. Si se enviase la entidad `Movie` directamente al `Model`, con `open-in-view=false` las relaciones `LAZY` podrían intentar cargarse cuando la sesión de Hibernate ya estuviera cerrada. Esto provocaría una `LazyInitializationException` al mostrar la ficha.

### 3. Lectura del reparto y los comentarios

El reparto y los comentarios se consultan dentro del método de detalle de `MovieServiceImpl`, utilizando `RoleRepository` y `CommentRepository`. Durante la construcción de los DTO también se accede a relaciones `LAZY`, como el actor de un papel y el autor de un comentario. No aparece `LazyInitializationException` porque el método utiliza `@Transactional(readOnly = true)`, manteniendo abierta la sesión de Hibernate mientras se recuperan los datos y se construyen los DTO.

### 4. Interfaces, implementaciones e inyección por constructor

Cada servicio tiene una interfaz y una implementación, por ejemplo `MovieService` y `MovieServiceImpl`. La interfaz define las operaciones disponibles y la implementación contiene la lógica para realizarlas. Así, los controladores dependen del contrato y no de los detalles internos del servicio, lo que facilita las pruebas y los cambios futuros. Los repositorios se inyectan mediante el constructor para declarar dependencias obligatorias, utilizar atributos `final` y evitar que puedan quedar sin inicializar.

### 5. Seguridad de los comentarios con Thymeleaf

En `movies/detail.html`, el texto de los comentarios se muestra mediante `th:text`. Por eso, el comentario de Matrix que contiene `<b>Imprescindible</b>` aparece con las etiquetas escritas literalmente, ya que Thymeleaf escapa el HTML. Si utilizásemos `th:utext`, el navegador interpretaría esas etiquetas y mostraría la palabra en negrita. Sin embargo, permitir HTML sin escapar en comentarios escritos por usuarios supondría un riesgo de XSS, ya que podrían introducir código JavaScript malicioso que se ejecutase en el navegador de otros visitantes.

### 6. Fragmentos reutilizables de Thymeleaf

Los fragmentos comunes están centralizados en `templates/fragmentos.html`: `cabeza(titulo)`, `cabecera` y `pie`. El único que recibe un parámetro es `cabeza(titulo)`, que permite establecer el título específico de cada página y cargar la hoja de estilos. Si se quisiera añadir un enlace llamado «Mis listas» al menú de todas las páginas, bastaría con modificar el fragmento `cabecera` de `fragmentos.html`, porque las vistas lo reutilizan mediante `th:replace`.

### Limitaciones

- La aplicación permite consultar las páginas implementadas, pero todavía no dispone de un sistema de autenticación ni de gestión de sesiones de usuario.
- No se han implementado las funcionalidades de búsqueda, administración o edición de películas.
- Las listas se consultan mediante su identificador, pero todavía no existe una sección personalizada para gestionar las listas de un usuario.
- El modelo de películas utilizado no dispone de un campo de descripción, por lo que las fichas muestran únicamente la información existente en la base de datos.
- La aplicación cuenta con una plantilla de error 500, pero no se ha desarrollado un sistema completo de recuperación de errores internos.

## Uso de IA

Se ha utilizado ChatGPT como herramienta de apoyo durante el desarrollo de esta entrega para resolver dudas sobre Spring Boot, Spring MVC, Thymeleaf, DTO, JPA y la gestión de errores. También se ha empleado para revisar fragmentos de código, comprender las relaciones entre las distintas capas de la aplicación, solucionar errores y mejorar los estilos CSS y la documentación.

Las propuestas de código se han revisado, adaptado a la estructura real del proyecto y comprobado mediante su ejecución en IntelliJ IDEA y las pruebas realizadas desde el navegador.