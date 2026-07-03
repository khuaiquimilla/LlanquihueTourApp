package model;

public class ServicioTuristico {

    // Declaración de variables
    private String nombre;
    private Integer duracionHoras;

    // Constructor
    public ServicioTuristico(String nombre, Integer duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getDuracionHoras() { return duracionHoras; }
    public void setDuracionHoras(Integer duracionHoras) { this.duracionHoras = duracionHoras; }

    // toString
    @Override
    public String toString() {
        return nombre + " (" + duracionHoras + " horas)";
    }

}
