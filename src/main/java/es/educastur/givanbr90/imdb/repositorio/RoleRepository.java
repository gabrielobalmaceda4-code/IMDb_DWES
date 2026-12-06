package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar los papeles de los actores
public interface RoleRepository extends JpaRepository<Role, Integer> {

    // 5.2: Busca los papeles de una película ordenados por nombre del personaje
    List<Role> findByMovieIdOrderByCharacterNameAsc(Integer movieId);

    // 5.2: Busca los papeles de un actor ordenados por año de estreno descendente
    List<Role> findByActorIdOrderByMovieYearDesc(Integer actorId);

    // K2: Busca todos los papeles de una película ordenados por apellido
    // y nombre del actor, ambos en orden ascendente.
    List<Role> findByMovie_IdOrderByActor_LastNameAscActor_FirstNameAsc(
            Integer movieId
    );

    // K3: Busca todos los papeles de un actor ordenados por año de estreno
    // ascendente, incluyendo el nombre de la película y su personaje.
    List<Role> findByActor_IdOrderByMovie_YearAsc(Integer actorId);
}

