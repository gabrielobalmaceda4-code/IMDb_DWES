package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio para consultar y gestionar los usuarios.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    // Busca un usuario por su nombre de usuario.
    Optional<User> findByUsername(String username);

    /*
    // Comprueba si ya existe un usuario con ese nombre.
    boolean existsByUsername(String username);

    // Comprueba si ya existe un usuario con ese correo electrónico.
    boolean existsByEmail(String email);
    */

}

