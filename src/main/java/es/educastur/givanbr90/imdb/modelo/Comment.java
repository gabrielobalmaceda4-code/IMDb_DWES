package es.educastur.givanbr90.imdb.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Texto del comentario obligatorio, con un máximo de 1000 caracteres
    @Column(nullable = false, length = 1000)
    private String text;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relación muchos a uno con User
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private User user;

    // Relación muchos a uno con Movie
    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    @ToString.Exclude
    private Movie movie;

    public Comment(String text, User user, Movie movie) {
        this.text = text;
        this.user = user;
        this.movie = movie;
    }

    // Establece la fecha de creación antes de insertar
    @PrePersist
    void alCrear() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    // Actualiza la fecha únicamente cuando se modifica el comentario
    @PreUpdate
    void alEditar() {
        updatedAt = LocalDateTime.now();
    }
}

