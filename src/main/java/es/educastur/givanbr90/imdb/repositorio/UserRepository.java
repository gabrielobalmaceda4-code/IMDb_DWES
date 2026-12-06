package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Repositorio para consultar y gestionar los usuarios
public interface UserRepository extends JpaRepository<User, Long> {

    // 5.3a: Busca un usuario por su nombre de usuario
    Optional<User> findByUsername(String username);

    // Comprueba si ya existe un usuario con ese nombre
    boolean existsByUsername(String username);

    // Comprueba si ya existe un usuario con ese correo electrónico
    boolean existsByEmail(String email);
}
