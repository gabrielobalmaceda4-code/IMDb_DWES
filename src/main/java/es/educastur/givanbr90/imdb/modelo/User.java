
package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre de usuario obligatorio y único
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // Correo electrónico obligatorio y único
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Contraseña obligatoria
    @Column(nullable = false, length = 100)
    @ToString.Exclude
    private String password;

    // Guarda el enumerado como texto en la columna user_role
    @Enumerated(EnumType.STRING)
    @Column(name = "user_role", nullable = false, length = 20)
    private UserRole userRole = UserRole.USER;

    // Los usuarios están activos por defecto
    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // Relación inversa con Comment
    @OneToMany(mappedBy = "user")
    @ToString.Exclude
    private Set<Comment> comments = new HashSet<>();

    // Relación inversa con MovieList
    @OneToMany(mappedBy = "user")
    @ToString.Exclude
    private Set<MovieList> movieLists = new HashSet<>();

    public User(String username, String email, String password, UserRole userRole) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.userRole = userRole;
    }

    // Asigna automáticamente la fecha de creación antes de insertar
    @PrePersist
    void alCrear() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}

