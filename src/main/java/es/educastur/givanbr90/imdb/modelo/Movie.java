
package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

// Entidad que representa una película en la tabla movies.
@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Movie {

    // Identificador único generado automáticamente por la base de datos.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre de la película, obligatorio y con un máximo de 100 caracteres.
    @Column(nullable = false, length = 100)
    private String name;

    // Año de estreno de la película, obligatorio.
    @Column(nullable = false)
    private Integer year;

    // Valoración de la película. Puede ser null si no tiene puntuación.
    private Float rating;

    // URL del cartel de la película, con un máximo de 500 caracteres.
    @Column(name = "poster_url", length = 500)
    private String posterUrl;

    // Relación muchos a muchos con Director.
    // Una película puede tener varios directores y un director varias películas.
    @ManyToMany
    @JoinTable(
            name = "movies_directors",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "director_id")
    )
    @ToString.Exclude
    private Set<Director> directors = new HashSet<>();

    // Relación muchos a muchos con Genre.
    // Una película puede pertenecer a varios géneros y un género tener varias películas.
    @ManyToMany
    @JoinTable(
            name = "movies_genres",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    @ToString.Exclude
    private Set<Genre> genres = new HashSet<>();

    // Relación uno a muchos inversa con Role.
    // Una película puede tener varios papeles asociados a distintos actores.
    // CascadeType.REMOVE elimina también los papeles cuando se elimina la película.
    @OneToMany(mappedBy = "movie", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    private Set<Role> roles = new HashSet<>();

    // Relación uno a muchos inversa con Comment.
    // Una película puede tener varios comentarios de diferentes usuarios.
    // CascadeType.REMOVE elimina también los comentarios cuando se elimina la película.
    @OneToMany(mappedBy = "movie", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    private Set<Comment> comments = new HashSet<>();
}
