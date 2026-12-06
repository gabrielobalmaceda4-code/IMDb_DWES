package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "genres")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre del género obligatorio, único y con un máximo de 100 caracteres
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    // Relación muchos a muchos inversa con Movie
    // Un género puede estar asociado a varias películas
    @ManyToMany(mappedBy = "genres")
    @ToString.Exclude
    private Set<Movie> movies = new HashSet<>();

    // Constructor para crear géneros a partir de su nombre
    public Genre(String name) {
        this.name = name;
    }
}


