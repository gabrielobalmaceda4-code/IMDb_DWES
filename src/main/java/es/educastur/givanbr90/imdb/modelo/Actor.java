package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "actors")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nombre del actor obligatorio, con un máximo de 100 caracteres
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    // Apellido del actor obligatorio, con un máximo de 100 caracteres
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    // Guarda el género como texto (M o F) en una columna CHAR(1)
    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false, length = 1, columnDefinition = "char(1)")
    private Gender gender;

    // Relación uno a muchos inversa con Role
    // Un actor puede interpretar varios papeles
    @OneToMany(mappedBy = "actor")
    @ToString.Exclude
    private Set<Role> roles = new HashSet<>();

    // Constructor para crear actores con nombre, apellido y género
    public Actor(String firstName, String lastName, Gender gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }
}


