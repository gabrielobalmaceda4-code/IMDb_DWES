package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Director;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar los directores
public interface DirectorRepository extends JpaRepository<Director, Integer> {

    // Busca directores cuyo nombre o apellido contenga el texto indicado
    List<Director> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String first,
            String last
    );
}
