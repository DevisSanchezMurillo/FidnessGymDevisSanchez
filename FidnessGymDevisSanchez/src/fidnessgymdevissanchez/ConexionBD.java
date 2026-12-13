package fidnessgymdevissanchez;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    private static final String URL = "jdbc:derby:FidnessDB;create=true";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void inicializarBaseDatos() {
        try (Connection conn = obtenerConexion(); Statement stmt = conn.createStatement()) {
            // Tabla Usuarios
            try {
                stmt.executeUpdate(
                    "CREATE TABLE USUARIOS (" +
                    "ID_USUARIO INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1), " +
                    "NOMBRE_USUARIO VARCHAR(50) UNIQUE NOT NULL, " +
                    "CONTRASENA VARCHAR(50) NOT NULL)"
                );
            } catch (SQLException e) {
                if (!e.getSQLState().equals("X0Y32")) throw e; // X0Y32 = La tabla ya existe
            }

            // Tabla Ejercicios
            try {
                stmt.executeUpdate(
                    "CREATE TABLE EJERCICIOS (" +
                    "ID_EJERCICIO INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1), " +
                    "NOMBRE VARCHAR(100) NOT NULL, " +
                    "GRUPO_MUSCULAR VARCHAR(50) NOT NULL, " +
                    "INSTRUCCIONES VARCHAR(500) NOT NULL)"
                );
            } catch (SQLException e) {
                if (!e.getSQLState().equals("X0Y32")) throw e;
            }

            // Tabla Rutinas
            try {
                stmt.executeUpdate(
                    "CREATE TABLE RUTINAS (" +
                    "ID_RUTINA INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1), " +
                    "NOMBRE_RUTINA VARCHAR(100) NOT NULL, " +
                    "FECHA_CREADO DATE NOT NULL, " +
                    "ID_USUARIO INT NOT NULL REFERENCES USUARIOS(ID_USUARIO))"
                );
            } catch (SQLException e) {
                if (!e.getSQLState().equals("X0Y32")) throw e;
            }

            // Tabla Intermedia Rutina_Ejercicios
            try {
                stmt.executeUpdate(
                    "CREATE TABLE RUTINA_EJERCICIOS (" +
                    "ID_RUTINA INT NOT NULL REFERENCES RUTINAS(ID_RUTINA), " +
                    "ID_EJERCICIO INT NOT NULL REFERENCES EJERCICIOS(ID_EJERCICIO))"
                );
            } catch (SQLException e) {
                if (!e.getSQLState().equals("X0Y32")) throw e;
            }

        } catch (SQLException e) {
            System.err.println("Error al inicializar tablas en Derby: " + e.getMessage());
        }
    }
}
