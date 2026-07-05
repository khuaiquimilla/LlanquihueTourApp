package model;

public class ExcursionCultural extends ServicioTuristico{

    // Declaración de variables de Excursion Cultural
    private String lugarHistorico;

    // Constructor
    public ExcursionCultural(String nombre, Integer duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    // Getters y Setters
    public String getLugarHistorico() { return lugarHistorico; }
    public void setLugarHistorico(String lugarHistorico) { this.lugarHistorico = lugarHistorico; }

    // Sobrescritura del método

    @Override
    public void mostrarInformacion() {
        // Llama al print de la superclase y le añade el lugar histórico visitado
        super.mostrarInformacion();
        System.out.println(" - Categoría: Excursión Cultural [Lugar histórico: " + lugarHistorico + "].");
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + " (" + lugarHistorico + ")";
    }

}
