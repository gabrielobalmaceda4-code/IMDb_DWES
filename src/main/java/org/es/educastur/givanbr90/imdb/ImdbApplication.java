package org.es.educastur.givanbr90.imdb;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

// Clase principal de la aplicación Spring Boot.
// Detecta automáticamente los componentes y las entidades de los subpaquetes.
@SpringBootApplication
public class ImdbApplication {

    public static void main(String[] args) {

        // Arranca el contexto de Spring Boot y ejecuta la aplicación.
        // También se ejecutan las comprobaciones de ComprobacionesConsola.
        SpringApplication.run(ImdbApplication.class, args);
    }

    // Comprueba las entidades JPA reconocidas por Hibernate
    // y muestra la estrategia de actualización del esquema.
    @Bean
    CommandLineRunner comprobarEntidades(EntityManagerFactory emf) {
        return args -> {

            System.out.println("\n===== ENTIDADES DETECTADAS POR HIBERNATE =====");

            // Obtiene todas las entidades registradas en el metamodelo JPA.
            emf.getMetamodel().getEntities().forEach(entity ->
                    System.out.println("ENTIDAD DETECTADA: " + entity.getName())
            );

            System.out.println("\n===== CONFIGURACIÓN HIBERNATE =====");

            // Muestra la estrategia de actualización de las tablas.
            System.out.println(
                    "DDL AUTO: " +
                            emf.getProperties().get("hibernate.hbm2ddl.auto")
            );

            System.out.println("==============================================\n");
        };
    }
}


