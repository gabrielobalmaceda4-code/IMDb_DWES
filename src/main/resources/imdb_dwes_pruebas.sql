-- --------------------------------------------------------
-- Base de datos imdb_dwes · Datos de prueba de la aplicación · DWES 2026-27
--
-- Usuarios, comentarios y listas ficticios para probar las páginas desde la
-- entrega 2. Las tablas users, comments, movie_lists y movie_lists_movies no
-- existen hasta que Hibernate las crea, así que el orden es:
--   1. Ejecutar imdb_dwes_entidades.sql (borra y crea la base de datos).
--   2. Arrancar la aplicación una vez (Hibernate crea las tablas que faltan y
--      Spring carga imdb_dwes_relaciones.sql).
--   3. Ejecutar ESTE script en un cliente de bases de datos.
--
-- No lo copies en src/main/resources ni lo añadas a spring.sql.init: se ejecuta a
-- mano, una vez. Si lo vuelves a ejecutar, INSERT IGNORE no duplica nada
-- (todas las filas llevan su id), pero sí vuelve a crear lo que hayas borrado.
--
-- Requisito: el modelo común de la entrega 2 (paquete org.credencial.imdb.model),
-- que genera exactamente estas columnas.
--
-- La contraseña no se usa hasta la entrega 4 (inicio de sesión): por eso todas
-- llevan un texto fijo, que no es una contraseña real ni un hash.
-- --------------------------------------------------------

USE `imdb_dwes`;

-- Usuarios: dos usuarios registrados activos, uno dado de baja y un administrador.
INSERT IGNORE INTO `users` (`id`, `username`, `email`, `password`, `user_role`, `active`, `created_at`) VALUES
  (1, 'ana',   'ana@imdb-dwes.test',   'sin-contrasena-hasta-ut5', 'USER',  TRUE,  '2026-10-01 09:00:00'),
  (2, 'luis',  'luis@imdb-dwes.test',  'sin-contrasena-hasta-ut5', 'USER',  TRUE,  '2026-10-03 17:30:00'),
  (3, 'marta', 'marta@imdb-dwes.test', 'sin-contrasena-hasta-ut5', 'USER',  FALSE, '2026-10-05 12:10:00'),
  (4, 'admin', 'admin@imdb-dwes.test', 'sin-contrasena-hasta-ut5', 'ADMIN', TRUE,  '2026-09-28 08:00:00');

-- Comentarios. En Matrix (207992) hay tres: uno con etiquetas HTML en el texto
-- (para comprobar que la página las escapa), uno de una usuaria dada de baja
-- y uno editado (updated_at no es NULL).
INSERT IGNORE INTO `comments` (`id`, `text`, `created_at`, `updated_at`, `user_id`, `movie_id`) VALUES
  (1, 'Cambió el cine de acción. <b>Imprescindible</b>.',             '2026-11-02 10:15:00', NULL,                  1, 207992),
  (2, 'La vi en el cine en 1999 y sigue pareciendo nueva.',           '2026-11-05 18:40:00', NULL,                  3, 207992),
  (3, 'La primera es la mejor de la saga, con diferencia.',           '2026-11-10 21:05:00', '2026-11-12 09:30:00', 2, 207992),
  (4, 'Diálogos inolvidables & una estructura que no envejece.',      '2026-11-20 22:00:00', NULL,                  2, 267038),
  (5, 'La pelea de la Casa de las Hojas Azules es puro cine.',        '2026-11-25 19:45:00', NULL,                  1, 176711);

-- Listas: dos de ana y una de luis.
INSERT IGNORE INTO `movie_lists` (`id`, `name`, `description`, `created_at`, `user_id`) VALUES
  (1, 'Ciencia ficción',     'Mis películas de ciencia ficción favoritas', '2026-11-03 20:00:00', 1),
  (2, 'Para ver en Navidad', NULL,                                          '2026-11-28 18:00:00', 1),
  (3, 'Tarantino',           'Todas las de Quentin Tarantino',              '2026-11-21 10:30:00', 2);

-- Películas de cada lista.
-- Lista 1: las 6 del género Sci-Fi.
-- Lista 2: Shrek, The Little Mermaid y Planes, Trains & Automobiles.
-- Lista 3: las 4 de Quentin Tarantino.
INSERT IGNORE INTO `movie_lists_movies` (`list_id`, `movie_id`) VALUES
  (1, 313459), (1, 207992), (1, 10920), (1, 254943), (1, 350424), (1, 147603),
  (2, 300229), (2, 192017), (2, 257264),
  (3, 276217), (3, 267038), (3, 176711), (3, 176712);
