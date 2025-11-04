/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_ronald_concecionario;

/**
 *
 * @author Asus
 */
public class Cita {
    
    private int idCita;
    private String fecha;
    private String hora;
    private String estado; // Pendiente, Aprobada, Cancelada, etc.
    private int idVehiculo; // Clave foránea del Vehiculo
    private String nombreUsuario; // 🛑 Clave foránea del Usuario/Cliente que agendó
    
    
    
     public Cita(int idCita, String fecha, String hora, String estado, int idVehiculo, String nombreUsuario) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.idVehiculo = idVehiculo;
        this.nombreUsuario = nombreUsuario;
        
     }

    public int getIdCita() {
        return idCita;
    }
    
    

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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
    
    
    
    public Cita ()
    {}

    public int getIdUsuario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    

    

   
    }
   
     
    
    
 
    
    

