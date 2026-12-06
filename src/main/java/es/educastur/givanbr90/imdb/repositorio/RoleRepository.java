package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar los papeles interpretados
public interface RoleRepository extends JpaRepository<Role, Integer> {

    // 5.2b: Obtiene el reparto de una película mediante su ID
    // Ordena los personajes alfabéticamente por nombre
    List<Role> findByMovieIdOrderByCharacterNameAsc(Integer movieId);

    // 5.2c: Obtiene la filmografía de un actor mediante su ID
    // Ordena las películas por año descendente
    List<Role> findByActorIdOrderByMovieYearDesc(Integer actorId);
}
