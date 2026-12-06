
package es.educastur.givanbr90.imdb;

// Imports utilizados en la comprobación temporal de Hibernate.
// Se conservan comentados para poder recuperar el diagnóstico si fuera necesario.
// import jakarta.persistence.EntityManagerFactory;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Clase principal de la aplicación Spring Boot.
// Detecta automáticamente los componentes y las entidades de los subpaquetes.
@SpringBootApplication
public class ImdbApplication {

    public static void main(String[] args) {

        // Arranca el contexto de Spring Boot y ejecuta la aplicación.
        // Las comprobaciones del proyecto se realizan desde ComprobacionesConsola.
        SpringApplication.run(ImdbApplication.class, args);
    }

    /*
     * COMPROBACIÓN TEMPORAL DE HIBERNATE
     *
     * Este método se utilizó durante el desarrollo para comprobar:
     * - Las entidades JPA reconocidas por Hibernate.
     * - La estrategia de actualización del esquema de la base de datos (DDL AUTO).
     *
     * Actualmente no es necesario ejecutarlo porque las comprobaciones
     * del proyecto están centralizadas en ComprobacionesConsola.
     *
     * Se conserva comentado como referencia.
     *
     * @Bean
     * CommandLineRunner comprobarEntidades(EntityManagerFactory emf) {
     *     return args -> {
     *         System.out.println("\n===== ENTIDADES DETECTADAS POR HIBERNATE =====");
     *
     *         emf.getMetamodel().getEntities().forEach(entity ->
     *                 System.out.println("ENTIDAD DETECTADA: " + entity.getName())
     *         );
     *
     *         System.out.println("\n===== CONFIGURACIÓN HIBERNATE =====");
     *
     *         System.out.println(
     *                 "DDL AUTO: " +
     *                 emf.getProperties().get("hibernate.hbm2ddl.auto")
     *         );
     *
     *         System.out.println("==============================================\n");
     *     };
     * }
     */
}

