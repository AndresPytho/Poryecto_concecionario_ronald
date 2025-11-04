/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_ronald_concecionario;

/**
 *
 * @author Asus
 */
public class Venta {
    private int idVenta;
    private String fechaVenta;
    private double precioFinal; // Precio acordado
    private String metodoPago;
    private int idVehiculo; // Clave foránea del Vehiculo vendido
    private String nombreUsuario; // 🛑 Clave foránea del Usuario/Cliente que compró

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public String getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(String fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(double precioFinal) {
        this.precioFinal = precioFinal;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public Venta(int idVenta, String fechaVenta, double precioFinal, String metodoPago, int idVehiculo, String nombreUsuario) {
        this.idVenta = idVenta;
        this.fechaVenta = fechaVenta;
        this.precioFinal = precioFinal;
        this.metodoPago = metodoPago;
        this.idVehiculo = idVehiculo;
        this.nombreUsuario = nombreUsuario;
    }
    
    
    public Venta ()
    {}

    public int getIdUsuario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getIdPropietario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
