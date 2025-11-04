/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_dao;

import proyecto_ronald_concecionario.ConexionSQLite; // CRÍTICO
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet; // Si usas obtenerTodos
import java.util.logging.Level; 
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import java.util.ArrayList; // Si usas obtenerTodos
import java.util.List;      // Si usas obtenerTodos
import proyecto_ronald_concecionario.Vehiculo;

public class Vehiculo_dao {
    
 private static final Logger logger = Logger.getLogger(Vehiculo_dao.class.getName());

    // Agrega el método INSERTAR (con la firma correcta)
    public boolean insertar(Vehiculo vehiculo) { 
        
        Connection conn = null; // 1. Declaración de recursos
        PreparedStatement ps = null; // 2. Declaración de recursos
        
        // 3. Sentencia SQL
        String SQL = "INSERT INTO Vehiculo (marca, modelo, anio, precio, matricula, estado, kilometraje, idPropietario, disponible) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            // 🛑 CORRECCIÓN CLAVE: Usar la clase ConexionSQLite
            conn = ConexionSQLite.getConnection(); 
            if (conn == null) {
                JOptionPane.showMessageDialog(null, "No se pudo establecer la conexión a la base de datos (SQLite).", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            ps = conn.prepareStatement(SQL);
            
            // Asignación de parámetros 1 a 9
            ps.setString(1, vehiculo.getMarca());
            ps.setString(2, vehiculo.getModelo());
            ps.setInt(3, vehiculo.getAnio());
            ps.setDouble(4, vehiculo.getPrecio());
            ps.setString(5, vehiculo.getMatricula());
            ps.setString(6, vehiculo.getEstado());
            ps.setInt(7, vehiculo.getKilometraje());
            ps.setInt(8, 1);    // idPropietario
            ps.setBoolean(9, true); // disponible

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al insertar: " + e.getMessage(), "Error de SQL", JOptionPane.ERROR_MESSAGE);
            logger.log(Level.SEVERE, "Error SQL en insertar vehículo", e);
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                // 🛑 CORRECCIÓN CLAVE: Usar la clase ConexionSQLite para cerrar
                if (conn != null) ConexionSQLite.close(conn);
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error al cerrar recursos en insertar", e);
            }
        }
    }
    // ... Aquí deben continuar el resto de métodos (obtenerTodos, etc.)

    public List<Vehiculo> obtenerTodos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}