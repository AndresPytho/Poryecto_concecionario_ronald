/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_ronald_concecionario;

/**
 *
 * @author Asus
 */
public class Vehiculo {

    private int idVehiculo; // ID necesario para el CRUD (Carga, Edición, Eliminación)
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    private String matricula;
    private String estado;
    private int kilometraje;
    private int idPropietario;
    private boolean disponible;


    // =========================================================================
    // 2. CONSTRUCTORES
    // =========================================================================

    /**
     * Constructor vacío. Es el más usado para crear objetos y luego llenar los datos con setters (ej. al Registrar).
     */
    public Vehiculo() {
        // CORRECCIÓN 1: El constructor debe estar vacío para que se pueda instanciar.
    }

    /**
     * Constructor con todos los atributos (útil para consultas o carga de datos).
     * @param marca
     * @param modelo
     * @param anio
     * @param precio
     * @param matricula
     * @param estado
     * @param kilometraje
     * @param idPropietario
     * @param disponible
     */
    public Vehiculo(String marca, String modelo, int anio, double precio, String matricula, String estado, int kilometraje, int idPropietario, boolean disponible) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        this.matricula = matricula;
        this.estado = estado;
        this.kilometraje = kilometraje;
        this.idPropietario = idPropietario;
        this.disponible = disponible;
    }


    // =========================================================================
    // 3. GETTERS Y SETTERS IMPLEMENTADOS
    // =========================================================================

    public int getIdVehiculo() {
        // CORRECCIÓN 2: Debe devolver el atributo int
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        // CORRECCIÓN 3: Debe asignar el valor al atributo
        this.idVehiculo = idVehiculo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public int getIdPropietario() {
        return idPropietario;
    }

    public void setIdPropietario(int idPropietario) {
        this.idPropietario = idPropietario;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}