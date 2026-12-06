package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar los actores
public interface ActorRepository extends JpaRepository<Actor, Integer> {

    // 5.2a: Busca actores por coincidencia parcial en nombre o apellido
    // Ignora mayúsculas y minúsculas
    List<Actor> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String first,
            String last
    );
}