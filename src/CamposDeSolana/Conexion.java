package CamposDeSolana;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:postgresql://localhost:5432/campos_solana";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Cacaroto1234";

    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Error de conexión ❌: " + e.getMessage());
            throw new RuntimeException("No se pudo conectar a la base de datos");
        }
    }
}