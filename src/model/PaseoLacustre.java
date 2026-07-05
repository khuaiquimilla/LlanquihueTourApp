package model;

public class PaseoLacustre extends ServicioTuristico {

    // Declaración de variables de PaseoLacustre
    private String tipoEmbarcacion;

    // Constructor
    public PaseoLacustre(String nombre, Integer duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    // Getters y Setters
    public String getTipoEmbarcacion() { return tipoEmbarcacion; }
    public void setTipoEmbarcacion(String tipoEmbarcacion) { this.tipoEmbarcacion = tipoEmbarcacion; }

    // Sobrescritura del método
    @Override
    public void mostrarInformacion() {
        // Llama al print de la superclase y le añade el tipo de embarcación
        super.mostrarInformacion();
        System.out.println(" - Categoría: Paseo Lacustre [Embarcación: " + tipoEmbarcacion + "].");
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + " (" + tipoEmbarcacion + ")";
    }
}