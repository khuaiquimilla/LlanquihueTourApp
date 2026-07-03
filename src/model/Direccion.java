package model;

public class Direccion {
    private String calle;
    private String ciudad;

    // Constructor
    public Direccion(String calle, String ciudad) {
        this.calle = calle;
        this.ciudad = ciudad;
    }

    // Getters
    public String getCalle() { return calle; }
    public String getCiudad() { return ciudad; }

    // Setters
    public void setCalle(String calle) { this.calle = calle; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    // toString
    @Override
    public String toString() {
        return calle + ", " + ciudad;
    }
}