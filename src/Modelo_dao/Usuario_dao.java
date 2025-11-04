/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_dao;

import proyecto_ronald_concecionario.ConexionSQLite; 
import proyecto_ronald_concecionario.Usuario; 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet; 

import javax.swing.JOptionPane;
import proyecto_ronald_concecionario.Propietario;
/**
 *
 * @author Asus
 */
public class Usuario_dao {
    
   public boolean registrarUsuarioCompleto(Usuario usuario, Propietario propietario) {
    ConexionSQLite connDB = new ConexionSQLite();
    Connection conn = connDB.getConexion();
    boolean exito = false;

    // Asumimos:
    // 1. Usuarios.nombre_usuario = Correo Electrónico
    // 2. Propietarios.cedula = Propietario.cedula
    
    String sqlUsuario = "INSERT INTO Usuarios (nombre_usuario, contrasena, rol) VALUES (?, ?, 'Cliente')";
    String sqlPropietario = "INSERT INTO Propietarios (cedula, nombre_completo, telefono, direccion) VALUES (?, ?, ?, ?)"; 

    try {
        conn.setAutoCommit(false); // Inicia la transacción

        // A. INSERCIÓN EN TABLA USUARIOS
        try (PreparedStatement psUser = conn.prepareStatement(sqlUsuario)) {
            psUser.setString(1, usuario.getNombreUsuario()); // Correo/Nombre de Usuario
            psUser.setString(2, usuario.getContrasena());
            psUser.executeUpdate();
        }

        // B. INSERCIÓN EN TABLA PROPIETARIOS
        try (PreparedStatement psProp = conn.prepareStatement(sqlPropietario)) {
            psProp.setString(1, propietario.getCedula());
            psProp.setString(2, propietario.getNombreCompleto());
            psProp.setString(3, propietario.getTelefono());
            psProp.setString(4, propietario.getDireccion());
            psProp.executeUpdate();
        }

        conn.commit(); // Confirma ambas operaciones
        exito = true;

    } catch (SQLException e) {
        try {
            if (conn != null) {
                conn.rollback(); // Revierte si algo falla
            }
        } catch (SQLException ex) {
            System.err.println("Error durante el rollback: " + ex.getMessage());
        }
        
        String mensaje = "Error al registrar en la DB. Verifique que la Cédula o el Correo no existan ya.";
        if (e.getMessage().contains("UNIQUE constraint failed")) {
             mensaje = "❌ Error: La Cédula o el Correo/Usuario ya existen.";
        }
        JOptionPane.showMessageDialog(null, mensaje + "\nDetalle: " + e.getMessage(), 
                                      "Error de Registro", JOptionPane.ERROR_MESSAGE);
        
    } finally {
        try {
            if (conn != null) { conn.setAutoCommit(true); }
        } catch (SQLException ex) { /* Error */ }
        connDB.cerrarConexion(conn);
    }
    return exito;
   }

  public Usuario autenticar(String nombreUsuario, String contrasena, String rolSeleccionado) {
    
    // 1. Declarar la instancia de la clase de conexión (como en registrarUsuarioCompleto)
    ConexionSQLite conexion = new ConexionSQLite(); 
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    String sql = "SELECT nombre_usuario, rol FROM Usuarios WHERE nombre_usuario = ? AND contrasena = ? AND rol = ?";

    try {
        // 🛑 CORRECCIÓN CLAVE: Usar el método de instancia getConexion()
        conn = conexion.getConexion(); // Obtener la conexión usando la instancia creada arriba
        
        ps = conn.prepareStatement(sql);
        // ... (resto de tu código es correcto)
        
    } catch (SQLException e) {
        // ...
    } finally {
        // 🛑 CORRECCIÓN CLAVE: Cerrar la conexión usando el método de instancia cerrarConexion()
        // No necesitas cerrar ps y rs aquí, es mejor usar try-with-resources.
        conexion.cerrarConexion(conn); // Asegúrate de que tu método de cierre acepte el Connection
        // Si no tienes un método en ConexionSQLite que acepte 'conn'
        // usa el que tienes en el otro método, probablemente sea:
        // conexion.cerrarConexion(); 
        
        // Vamos a asumir que tu método de cierre para la instancia es:
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            // Si tu ConexionSQLite maneja el cierre de la conexión internamente, solo llama:
            // conexion.cerrarConexion(); 
            
            // Si insistes en cerrar aquí (opción más segura):
            if (conn != null) conn.close(); 
        } catch (SQLException e) {
             System.err.println("Error al cerrar recursos: " + e.getMessage());
        }
    }

  
