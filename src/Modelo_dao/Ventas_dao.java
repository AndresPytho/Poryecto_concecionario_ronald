/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import proyecto_ronald_concecionario.Cita;
import proyecto_ronald_concecionario.Venta;

/**
 *
 * @author Asus
 */
public class Ventas_dao {
    
    
    public boolean agendarCita(Cita cita) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        // 🛑 Importante: La cita SÍ incluye el id_usuario y el id_vehiculo
        String SQL = "INSERT INTO Citas (fecha, hora, estado, id_vehiculo, id_usuario) VALUES (?, ?, 'Pendiente', ?, ?)";
        
        try {
            conn = Conexion.getConnection();
            ps = conn.prepareStatement(SQL);
            ps.setString(1, cita.getFecha());
            ps.setString(2, cita.getHora());
            ps.setInt(3, cita.getIdVehiculo());
            ps.setInt(4, cita.getIdUsuario()); // El ID del cliente que la agenda

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            return false;
        } finally {
            // Cierre de recursos
            // ... (implementación de cierre)
            try {
                if (ps != null) ps.close();
                Conexion.close(conn);
            } catch (SQLException e) {
            }
        }
    }

    // 💰 Método para que el Administrador registre una Venta
    public boolean registrarVenta(Venta venta) {
        Connection conn = null;
        PreparedStatement psVenta = null;
        PreparedStatement psVehiculo = null; // Necesario para marcar el auto como VENDIDO
        
        // 1. Inserción de la venta
        String SQL_VENTA = "INSERT INTO Ventas (fecha_venta, precio_final, metodo_pago, id_vehiculo, id_usuario, id_propietario) VALUES (?, ?, ?, ?, ?, ?)";
        // 2. Actualización del vehículo (marcarlo como no disponible)
        String SQL_ACTUALIZAR_VEHICULO = "UPDATE Vehiculos SET disponible = FALSE WHERE id_vehiculo = ?";

        try {
            conn = Conexion.getConnection();
            // Opcional: Iniciar Transacción aquí (conn.setAutoCommit(false)) para asegurar que ambas queries se ejecuten o ninguna.

            // Ejecutar la inserción de la Venta
            psVenta = conn.prepareStatement(SQL_VENTA);
            psVenta.setString(1, venta.getFechaVenta());
            psVenta.setDouble(2, venta.getPrecioFinal());
            psVenta.setString(3, venta.getMetodoPago());
            psVenta.setInt(4, venta.getIdVehiculo());
            psVenta.setInt(5, venta.getIdUsuario());
            psVenta.setInt(6, venta.getIdPropietario()); // El propietario original, crucial para el traspaso
            psVenta.executeUpdate();
            
            // Ejecutar la actualización del Vehículo
            psVehiculo = conn.prepareStatement(SQL_ACTUALIZAR_VEHICULO);
            psVehiculo.setInt(1, venta.getIdVehiculo());
            psVehiculo.executeUpdate();
            
            // Opcional: Confirmar Transacción (conn.commit())

            return true;
        } catch (SQLException e) {
           
            return false;
        } finally {
            // Cierre de recursos
            // ... (implementación de cierre)
            try {
                if (psVenta != null) psVenta.close();
                if (psVehiculo != null) psVehiculo.close();
                Conexion.close(conn);
            } catch (SQLException e) {
            }
        }
    }

    // ⚠️ TODO: Implementar métodos para obtener citas pendientes, actualizar estado de citas, etc.
}
    
