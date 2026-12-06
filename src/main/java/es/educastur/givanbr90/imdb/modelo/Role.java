
package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relación muchos a uno con Actor
    // Cada papel pertenece a un único actor
    @ManyToOne
    @JoinColumn(name = "actor_id", nullable = false)
    @ToString.Exclude
    private Actor actor;

    // Relación muchos a uno con Movie
    // Cada papel pertenece a una única película
    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    @ToString.Exclude
    private Movie movie;

    // Nombre del personaje obligatorio, con un máximo de 100 caracteres
    // Se utiliza "role" como nombre de columna en MariaDB
    @Column(name = "role", nullable = false, length = 100)
    private String characterName;

    // Constructor para crear papeles asociados a un actor y una película
    public Role(Actor actor, Movie movie, String characterName) {
        this.actor = actor;
        this.movie = movie;
        this.characterName = characterName;
    }
}
