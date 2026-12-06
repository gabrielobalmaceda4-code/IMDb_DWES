package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "directors")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Director {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre del director obligatorio, con un máximo de 100 caracteres
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    // Apellido del director obligatorio, con un máximo de 100 caracteres
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    // Relación muchos a muchos inversa con Movie
    // Un director puede estar asociado a varias películas
    @ManyToMany(mappedBy = "directors")
    @ToString.Exclude
    private Set<Movie> movies = new HashSet<>();

    // Constructor para crear directores con nombre y apellido
    public Director(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
}


