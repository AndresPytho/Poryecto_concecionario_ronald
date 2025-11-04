/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Asus
 */
class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/senautos_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = "tu_password_aqui";

    // Método para establecer y devolver la conexión a la base de datos
    public static Connection getConnection() {
        try {
            // Asegura que el driver de MySQL esté cargado (puede ser opcional en JDBC moderno)
            // Class.forName("com.mysql.cj.jdbc.Driver"); 
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            // En un caso real, aquí deberías manejar un error más sofisticado
            throw new RuntimeException("No se pudo establecer la conexión a la DB.", e);
        }
    }

    // Método de prueba para cerrar la conexión
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
    

