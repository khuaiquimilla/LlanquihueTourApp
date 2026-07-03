package model;

public class Colaborador {
    private String nombre;
    private String rol;
    private Direccion direccion;

    // Constructor
    public Colaborador(String nombre, String rol, Direccion direccion) {
        this.nombre = nombre;
        this.rol = rol;
        this.direccion = direccion;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
    public Direccion getDireccion() { return direccion; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setRol(String rol) { this.rol = rol; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    // Método toString
    @Override
    public String toString() {
        return "Colaborador{" +
                "Nombre='" + nombre + '\'' +
                ", Rol='" + rol + '\'' +
                ", Direccion=[" + direccion.toString() + "]" +
                '}';
    }
}