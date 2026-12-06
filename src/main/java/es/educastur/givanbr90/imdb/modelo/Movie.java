package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private Integer year;

    // Puede ser null en la base de datos
    private Float rating;

    @Column(name = "poster_url", length = 500)
    private String posterUrl;

    // Relación muchos a muchos con Director
    @ManyToMany
    @JoinTable(
            name = "movies_directors",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "director_id")
    )
    @ToString.Exclude
    private Set<Director> directors = new HashSet<>();

    // Relación muchos a muchos con Genre
    @ManyToMany
    @JoinTable(
            name = "movies_genres",
            joinColumns = @JoinColumn(name = "movie_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    @ToString.Exclude
    private Set<Genre> genres = new HashSet<>();

    // Relación uno a muchos inversa con Role
    @OneToMany(mappedBy = "movie")
    @ToString.Exclude
    private Set<Role> roles = new HashSet<>();

    // Relación uno a muchos inversa con Comment
    @OneToMany(mappedBy = "movie")
    @ToString.Exclude
    private Set<Comment> comments = new HashSet<>();
}