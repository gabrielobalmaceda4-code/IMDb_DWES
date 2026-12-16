
package es.educastur.givanbr90.imdb.operaciones;

import lombok.RequiredArgsConstructor;
import org.es.educastur.givanbr90.imdb.model.*;
import org.es.educastur.givanbr90.imdb.repository.CommentRepository;
import org.es.educastur.givanbr90.imdb.repository.MovieListRepository;
import org.es.educastur.givanbr90.imdb.repository.MovieRepository;
import org.es.educastur.givanbr90.imdb.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Componente que agrupa las operaciones de escritura sobre usuarios,
// comentarios y listas de películas.
@Component
@RequiredArgsConstructor
public class UsuarioOperaciones {

    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final CommentRepository commentRepository;
    private final MovieListRepository movieListRepository;

    // 6.2a: Prepara un usuario de prueba limpio para repetir las operaciones.
    @Transactional
    public User prepararUsuarioDemo(String username, String email) {

        userRepository.findByUsername(username).ifPresent(u -> {
            commentRepository.deleteByUserId(u.getId());
            movieListRepository.deleteByUserId(u.getId());

            movieListRepository.flush();
            userRepository.delete(u);
            userRepository.flush();
        });

        return userRepository.save(
                new User(username, email, "clave-demo", UserRole.USER)
        );
    }

    // Cuenta las películas incluidas en una lista.
    @Transactional(readOnly = true)
    public int contarPeliculasDeLista(Long listId) {
        return movieListRepository.findById(listId)
                .orElseThrow()
                .getMovies()
                .size();
    }

    // Publica un comentario de un usuario sobre una película.
    @Transactional
    public Comment publicarComentario(Long userId, Integer movieId, String texto) {

        User u = userRepository.findById(userId).orElseThrow();
        Movie m = movieRepository.findById(movieId).orElseThrow();

        return commentRepository.save(new Comment(texto, u, m));
    }

    // Edita un comentario y fuerza la actualización para ejecutar @PreUpdate.
    @Transactional
    public Comment editarComentario(Long commentId, String nuevoTexto) {

        Comment c = commentRepository.findById(commentId).orElseThrow();
        c.setText(nuevoTexto);

        return commentRepository.saveAndFlush(c);
    }

    // 6.2b: Crea una lista con las películas indicadas, evitando duplicados.
    @Transactional
    public MovieList crearListaDesdePeliculas(
            Long userId,
            String nombre,
            List<Integer> movieIds) {

        if (movieListRepository.existsByUserIdAndNameIgnoreCase(userId, nombre)) {
            throw new IllegalArgumentException("Ya existe la lista: " + nombre);
        }

        User u = userRepository.findById(userId).orElseThrow();

        MovieList lista = new MovieList(
                nombre,
                "Creada desde búsqueda UT2",
                u
        );

        for (Integer id : movieIds) {
            movieRepository.findById(id).ifPresent(lista.getMovies()::add);
        }

        return movieListRepository.save(lista);
    }

    // 6.2c: Simula un error para comprobar que la transacción se revierte.
    @Transactional
    public void demoRollback(Long userId, String nombreLista) {

        User u = userRepository.findById(userId).orElseThrow();

        movieListRepository.saveAndFlush(
                new MovieList(nombreLista, "No debería guardarse", u)
        );

        throw new IllegalStateException(
                "Fallo simulado a mitad de transacción"
        );
    }
}
