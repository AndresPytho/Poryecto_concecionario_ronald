/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_ronald_concecionario;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Asus
 */
public class ConexionSQLite {
    
    
   // Asumimos que el archivo 'concesionario.db' está en la carpeta 'database' dentro del proyecto.
    private static final String DB_URL = "jdbc:sqlite:database/concesionario.db";
    private static final Logger logger = Logger.getLogger(ConexionSQLite.class.getName());

    /**
     * 🟢 CORRECCIÓN 1: Este método ahora es ESTÁTICO.
     * Es el método que tus DAOs (Vehiculo_dao) deben llamar: ConexionSQLite.getConnection().
     * Intentará conectar cada vez que se le llame.
     * @return El objeto Connection, o null si la conexión falló.
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 1. Cargar el driver JDBC de SQLite (la librería ya está en tu proyecto)
            Class.forName("org.sqlite.JDBC");
            
            // 2. Establecer la conexión usando la ruta RELATIVA.
            conn = DriverManager.getConnection(DB_URL);
            
            logger.log(Level.INFO, "✅ Conexión a SQLite establecida con éxito.");
            
        } catch (ClassNotFoundException e) {
            logger.log(Level.SEVERE, "No se encontró el driver SQLite JDBC.", e);
            JOptionPane.showMessageDialog(null, 
                "❌ ERROR: No se encontró el driver SQLite JDBC.", 
                "Error de Driver", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error de conexión SQL. Revise la ruta de la DB.", e);
            JOptionPane.showMessageDialog(null, 
                "❌ ERROR DE CONEXIÓN: La base de datos no se puede abrir. ¿Está en 'database/concesionario.db'?", 
                "Error Crítico de SQL", JOptionPane.ERROR_MESSAGE);
        }
        return conn;
    }

    /**
     * 🟢 CORRECCIÓN 2: Método estático para cerrar la conexión (necesario en los finally de los DAOs).
     * @param conn
     */
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                logger.log(Level.INFO, "Conexión a DB cerrada.");
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error al intentar cerrar la conexión.", e);
            }
        }
    }
    
    // Los métodos 'close', 'getConnection' sin static, el constructor y el atributo 'conexion' ya no son necesarios
    // con este diseño estático, y fueron eliminados para evitar confusiones.

    public void cerrarConexion(Connection conn) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Connection getConexion() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}