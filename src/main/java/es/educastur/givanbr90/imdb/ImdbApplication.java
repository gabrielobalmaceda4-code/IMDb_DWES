package es.educastur.givanbr90.imdb;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ImdbApplication {

    public static void main(String[] args) {
        SpringApplication.run(ImdbApplication.class, args);
    }

    // Comprueba qué entidades JPA ha reconocido Hibernate al iniciar la aplicación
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
}
