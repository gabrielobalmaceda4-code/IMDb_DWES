package es.educastur.givanbr90.imdb.operaciones;

import lombok.RequiredArgsConstructor;
import es.educastur.givanbr90.imdb.modelo.*;
import es.educastur.givanbr90.imdb.repositorio.*;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

// Componente que agrupa las operaciones de consulta del catálogo
@Component
@RequiredArgsConstructor
public class CatalogoOperaciones {

    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final DirectorRepository directorRepository;

    // 6.1a: Muestra la ficha de una película con sus relaciones
    @Transactional(readOnly = true)
    public void mostrarFichaPelicula(Integer movieId) {

        Movie m = movieRepository.findById(movieId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Película no encontrada: " + movieId));

        System.out.println("Película: " + m.getName() + " (" + m.getYear()
                + ") · Nota: " + m.getRating());

        System.out.print("  Directores: ");
        m.getDirectors().forEach(d ->
                System.out.print(d.getFirstName() + " " + d.getLastName() + " | "));
        System.out.println();

        System.out.print("  Géneros: ");
        m.getGenres().forEach(g ->
                System.out.print(g.getName() + " | "));
        System.out.println();

        System.out.println("  Total de papeles en reparto: " + m.getRoles().size());

        m.getRoles().stream()
                .limit(5)
                .forEach(r ->
                        System.out.println("    - " + r.getActor().getFirstName() + " "
                                + r.getActor().getLastName() + " como "
                                + r.getCharacterName()));
    }

    // 6.1b: Muestra la filmografía de un director
    @Transactional(readOnly = true)
    public void mostrarFilmografiaDirector(Integer directorId) {

        Director d = directorRepository.findById(directorId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Director no encontrado: " + directorId));

        System.out.println("Director: " + d.getFirstName() + " "
                + d.getLastName() + " (" + d.getMovies().size() + " películas)");

        d.getMovies().forEach(m ->
                System.out.println("  * " + m.getName() + " (" + m.getYear() + ")"));
    }

    // 6.1c: Muestra la filmografía de un actor
    @Transactional(readOnly = true)
    public void mostrarFilmografiaActor(Integer actorId) {

        Actor a = actorRepository.findById(actorId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Actor no encontrado: " + actorId));

        System.out.println("Actor: " + a.getFirstName() + " "
                + a.getLastName() + " [" + a.getGender() + "] ("
                + a.getRoles().size() + " papeles)");

        a.getRoles().forEach(r ->
                System.out.println("  * " + r.getMovie().getName()
                        + " (" + r.getMovie().getYear() + ") -> "
                        + r.getCharacterName()));
    }
}
