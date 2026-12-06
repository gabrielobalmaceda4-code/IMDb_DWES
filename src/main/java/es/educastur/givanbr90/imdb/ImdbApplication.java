package es.educastur.givanbr90.imdb;

// Imports utilizados en la comprobación temporal de Hibernate.
// Se conservan comentados por si necesitamos recuperar el diagnóstico.
// import jakarta.persistence.EntityManagerFactory;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ImdbApplication {

    public static void main(String[] args) {
        // Arranca la aplicación Spring Boot.
        // Las comprobaciones de consola se ejecutan desde ComprobacionesConsola.
        SpringApplication.run(ImdbApplication.class, args);
    }

    /*
    // COMPROBACIÓN TEMPORAL:
    // Permitía comprobar las entidades JPA detectadas por Hibernate
    // y consultar la estrategia de actualización del esquema (DDL AUTO).

    @Bean
    CommandLineRunner comprobarEntidades(EntityManagerFactory emf) {
        return args -> {
            System.out.println("\n===== ENTIDADES DETECTADAS POR HIBERNATE =====");

            emf.getMetamodel().getEntities().forEach(entity ->
                    System.out.println("ENTIDAD DETECTADA: " + entity.getName())
            );

            System.out.println("\n===== CONFIGURACIÓN HIBERNATE =====");

            System.out.println(
                    "DDL AUTO: " +
                    emf.getProperties().get("hibernate.hbm2ddl.auto")
            );

            System.out.println("==============================================\n");
        };
    }
    */
}
