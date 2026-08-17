package com.evidencia;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de conectar Java
 * con la base de datos MySQL.
 */
public class Conexion {

    // Dirección de nuestra base de datos.
    private static final String URL =
            "jdbc:mysql://localhost:3306/beauty_store"
                    + "?useSSL=false&serverTimezone=UTC";

    // Usuario de MySQL.
    private static final String USUARIO = "root";

    // Contraseña de MySQL.
    private static final String PASSWORD = "2026";

    /**
     * Método para establecer la conexión
     * con la base de datos.
     */
    public static Connection conectar() {

        try {

            // Intentamos conectarnos a MySQL.
            Connection conexion =
                    DriverManager.getConnection(
                            URL,
                            USUARIO,
                            PASSWORD
                    );

            // Mensaje que aparecerá si la conexión funciona.
            System.out.println(
                    "Conexión exitosa con beauty_store."
            );

            return conexion;

        } catch (SQLException e) {

            // Mensaje que aparecerá si existe un problema.
            System.out.println(
                    "Error de conexión: "
                            + e.getMessage()
            );

            return null;
        }
    }
}