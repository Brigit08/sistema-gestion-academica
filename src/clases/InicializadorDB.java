package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InicializadorDB {
    private static final String URL_SERVIDOR = "jdbc:mysql://localhost:3306/?serverTimezone=America/Lima";
    private static final String URL_DB = "jdbc:mysql://localhost:3306/gestion_academica_udh?serverTimezone=America/Lima";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // <-- Pon tu clave si usas MySQL 8, o déjalo vacío si usas XAMPP

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL_DB, USER, PASSWORD);
    }

    public static void inicializar() {
        try (Connection conn = DriverManager.getConnection(URL_SERVIDOR, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS gestion_academica_udh CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
            stmt.executeUpdate("USE gestion_academica_udh");

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS facultades (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL UNIQUE,
                    max_creditos_regular INT DEFAULT 22,
                    max_creditos_alto_rendimiento INT DEFAULT 26,
                    promedio_minimo_bono DECIMAL(4,2) DEFAULT 14.00
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS estudiantes (
                    codigo VARCHAR(20) PRIMARY KEY,
                    nombres VARCHAR(100) NOT NULL,
                    apellidos VARCHAR(100) NOT NULL,
                    facultad_id INT NOT NULL,
                    promedio_ponderado DECIMAL(4,2) DEFAULT 0.00,
                    FOREIGN KEY (facultad_id) REFERENCES facultades(id)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS cursos (
                    codigo VARCHAR(20) PRIMARY KEY,
                    nombre VARCHAR(120) NOT NULL,
                    creditos INT NOT NULL,
                    ciclo INT NOT NULL
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS prerrequisitos (
                    curso_codigo VARCHAR(20),
                    prerrequisito_codigo VARCHAR(20),
                    PRIMARY KEY (curso_codigo, prerrequisito_codigo),
                    FOREIGN KEY (curso_codigo) REFERENCES cursos(codigo),
                    FOREIGN KEY (prerrequisito_codigo) REFERENCES cursos(codigo)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS secciones (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    codigo_seccion VARCHAR(10) NOT NULL,
                    curso_codigo VARCHAR(20) NOT NULL,
                    docente VARCHAR(100),
                    capacidad_maxima INT NOT NULL,
                    matriculados_actuales INT NOT NULL DEFAULT 0,
                    dia_semana VARCHAR(15) NOT NULL,
                    hora_inicio TIME NOT NULL,
                    hora_fin TIME NOT NULL,
                    CONSTRAINT chk_cupos CHECK (matriculados_actuales <= capacidad_maxima),
                    FOREIGN KEY (curso_codigo) REFERENCES cursos(codigo)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS matriculas (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    estudiante_codigo VARCHAR(20) NOT NULL,
                    seccion_id INT NOT NULL,
                    fecha_matricula TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    estado VARCHAR(20) DEFAULT 'MATRICULADO',
                    UNIQUE (estudiante_codigo, seccion_id),
                    FOREIGN KEY (estudiante_codigo) REFERENCES estudiantes(codigo),
                    FOREIGN KEY (seccion_id) REFERENCES secciones(id)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS notas (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    matricula_id INT NOT NULL UNIQUE,
                    nota_final DECIMAL(4,2) NOT NULL,
                    FOREIGN KEY (matricula_id) REFERENCES matriculas(id)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS auditoria_notas (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    matricula_id INT NOT NULL,
                    nota_anterior DECIMAL(4,2),
                    nota_nueva DECIMAL(4,2) NOT NULL,
                    usuario_responsable VARCHAR(80) NOT NULL,
                    motivo VARCHAR(255) NOT NULL,
                    fecha_cambio TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (matricula_id) REFERENCES matriculas(id)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS asistencias (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    matricula_id INT NOT NULL,
                    fecha DATE NOT NULL,
                    estado ENUM('PRESENTE', 'FALTA', 'TARDANZA', 'JUSTIFICADO') NOT NULL,
                    FOREIGN KEY (matricula_id) REFERENCES matriculas(id)
                )
            """);

            stmt.executeUpdate("""
                INSERT IGNORE INTO facultades (id, nombre, max_creditos_regular, max_creditos_alto_rendimiento) 
                VALUES (1, 'Ingeniería', 22, 26), (2, 'Derecho y Ciencias Políticas', 20, 24)
            """);

            System.out.println("Base de datos y tablas verificadas/creadas correctamente en MySQL.");

        } catch (SQLException e) {
            System.err.println("Error al inicializar MySQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}