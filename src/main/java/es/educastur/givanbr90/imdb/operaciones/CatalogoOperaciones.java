package es.educastur.givanbr90.imdb.operaciones;

import lombok.RequiredArgsConstructor;
import org.es.educastur.givanbr90.imdb.model.Actor;
import org.es.educastur.givanbr90.imdb.model.Director;
import org.es.educastur.givanbr90.imdb.model.Movie;
import org.es.educastur.givanbr90.imdb.repository.ActorRepository;
import org.es.educastur.givanbr90.imdb.repository.DirectorRepository;
import org.es.educastur.givanbr90.imdb.repository.MovieRepository;
import org.es.educastur.givanbr90.imdb.repository.RoleRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

// Componente que agrupa las operaciones de consulta del catálogo
@Component
@RequiredArgsConstructor
public class CatalogoOperaciones {

    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final DirectorRepository directorRepository;
    private final RoleRepository roleRepository;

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

        // K2: Obtiene todos los papeles de la película ordenados por apellido del actor.
        var reparto = roleRepository
                .findByMovie_IdOrderByActor_LastNameAscActor_FirstNameAsc(movieId);

        System.out.println("  Total de papeles en reparto: " + reparto.size());

        reparto.forEach(r ->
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

        // K4: Obtiene las películas del director ordenadas por año de estreno.
        var peliculas = movieRepository
                .findDistinctByDirectors_IdOrderByYearAsc(directorId);

        System.out.println("Director: " + d.getFirstName() + " "
                + d.getLastName() + " (" + peliculas.size() + " películas)");

        peliculas.forEach(m ->
                System.out.println("  * " + m.getName() + " (" + m.getYear() + ")"));
    }

    // 6.1c: Muestra la filmografía de un actor
    @Transactional(readOnly = true)
    public void mostrarFilmografiaActor(Integer actorId) {

        Actor a = actorRepository.findById(actorId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Actor no encontrado: " + actorId));

        // K3: Obtiene los papeles del actor ordenados por año de estreno.
        var papeles = roleRepository
                .findByActor_IdOrderByMovie_YearAsc(actorId);

        System.out.println("Actor: " + a.getFirstName() + " "
                + a.getLastName() + " [" + a.getGender() + "] ("
                + papeles.size() + " papeles)");

        papeles.forEach(r ->
                System.out.println("  * " + r.getMovie().getName()
                        + " (" + r.getMovie().getYear() + ") -> "
                        + r.getCharacterName()));
    }

    // K3: Busca a Kevin Bacon por nombre y apellido y muestra su filmografía.
    @Transactional(readOnly = true)
    public void mostrarFilmografiaKevinBacon() {

        Actor kevinBacon = actorRepository
                .findByFirstNameIgnoreCaseAndLastNameIgnoreCase("Kevin", "Bacon")
                .stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No se ha encontrado a Kevin Bacon"));

        mostrarFilmografiaActor(kevinBacon.getId());
    }

    // Comprobación adicional: Busca a Keanu Reeves y muestra su filmografía.
    @Transactional(readOnly = true)
    public void mostrarFilmografiaKeanuReeves() {

        Actor keanuReeves = actorRepository
                .findByFirstNameIgnoreCaseAndLastNameIgnoreCase("Keanu", "Reeves")
                .stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No se ha encontrado a Keanu Reeves"));

        mostrarFilmografiaActor(keanuReeves.getId());
    }
}

