
package es.educastur.givanbr90.imdb.app;

import lombok.RequiredArgsConstructor;
import es.educastur.givanbr90.imdb.operaciones.*;
import org.es.educastur.givanbr90.imdb.model.*;
import org.es.educastur.givanbr90.imdb.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

// Ejecuta las pruebas de integración del modelo JPA al iniciar Spring Boot.
@Component
@RequiredArgsConstructor
public class ComprobacionesConsola implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final DirectorRepository directorRepository;
    private final GenreRepository genreRepository;
    private final RoleRepository roleRepository;
    private final CommentRepository commentRepository;
    private final MovieListRepository movieListRepository;

    private final CatalogoOperaciones catalogoOperaciones;
    private final UsuarioOperaciones usuarioOperaciones;

    @Override
    public void run(String... args) {

        System.out.println("=== 1. RECUENTOS GENERALES ===");

        // Comprueba el número de registros de las tablas principales.
        System.out.println("Movies: " + movieRepository.count()
                + " | Actors: " + actorRepository.count()
                + " | Directors: " + directorRepository.count()
                + " | Genres: " + genreRepository.count()
                + " | Roles: " + roleRepository.count());


        System.out.println("\n=== 2. TOP 10 PELÍCULAS ===");

        // Muestra las diez películas con mayor valoración.
        movieRepository.findTop10ByOrderByRatingDescNameAsc()
                .forEach(m -> System.out.println(
                        "  " + m.getRating() + " · "
                                + m.getName() + " (" + m.getYear() + ")"
                ));


        System.out.println("\n=== 3. BÚSQUEDA AVANZADA: SCI-FI (1980-1999) ===");

        // Busca el género Sci-Fi y filtra las películas por ese género y periodo.
        Genre scifi = genreRepository.findByNameIgnoreCase("Sci-Fi")
                .orElseThrow();

        List<Movie> encontradas = movieRepository.searchMovies(
                null, scifi.getId(), 1980, 1999, null
        );

        encontradas.forEach(m -> System.out.println(
                "  * " + m.getName() + " (" + m.getYear()
                        + ") · " + m.getRating()
        ));


        System.out.println("\n=== 4. RELACIONES LAZY DENTRO DE @Transactional ===");

        // Comprueba las relaciones de Matrix, su director y su actor.
        catalogoOperaciones.mostrarFichaPelicula(207992);
        catalogoOperaciones.mostrarFilmografiaDirector(78273);
        catalogoOperaciones.mostrarFilmografiaActor(393411);


        System.out.println("\n=== 5. SQL NATIVO: PELÍCULAS POR GÉNERO (TOP 5) ===");

        // Muestra los cinco géneros con más películas asociadas.
        genreRepository.countMoviesByGenreNative()
                .stream()
                .limit(5)
                .forEach(fila ->
                        System.out.println(
                                "  " + fila[0] + ": " + fila[1] + " películas"
                        )
                );


        System.out.println("\n=== 6. USUARIO, COMENTARIO, LISTA SIN DUPLICADOS Y ROLLBACK ===");

        // Prepara un usuario de prueba limpio.
        User demo = usuarioOperaciones.prepararUsuarioDemo(
                "demo_ut2", "demo@imdb.local"
        );

        // Publica un comentario sobre Matrix.
        Comment c = usuarioOperaciones.publicarComentario(
                demo.getId(), 207992, "Obra maestra"
        );

        System.out.println(
                "Comentario creado · updatedAt = " + c.getUpdatedAt()
        );

        // Edita el comentario y comprueba que updatedAt se actualiza.
        c = usuarioOperaciones.editarComentario(
                c.getId(), "Obra maestra (editado)"
        );

        System.out.println(
                "Comentario editado · updatedAt != null -> "
                        + (c.getUpdatedAt() != null)
        );

        System.out.println(
                "Comentarios totales en Matrix, The: "
                        + commentRepository
                        .findByMovieIdOrderByCreatedAtDesc(207992)
                        .size()
        );

        // Incluye dos veces la misma película para comprobar que el Set evita duplicados.
        List<Integer> idsConDuplicado = List.of(
                10920, 207992, 254943, 207992
        );

        MovieList lista = usuarioOperaciones.crearListaDesdePeliculas(
                demo.getId(), "Sci-Fi 80-90", idsConDuplicado
        );

        int totalPeliculas = usuarioOperaciones.contarPeliculasDeLista(
                lista.getId()
        );

        System.out.println(
                "Lista creada: " + lista.getName()
                        + " (películas únicas guardadas: "
                        + totalPeliculas + ")"
        );

        // Provoca una excepción para comprobar que Spring ejecuta el rollback.
        try {
            usuarioOperaciones.demoRollback(
                    demo.getId(), "Lista Fantasma"
            );

        } catch (IllegalStateException ex) {

            boolean existe = movieListRepository
                    .existsByUserIdAndNameIgnoreCase(
                            demo.getId(), "Lista Fantasma"
                    );

            System.out.println(
                    "Rollback verificado (" + ex.getMessage()
                            + ") · ¿Existe en BD? " + existe
            );
        }
    }
}

