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

    // toString
    @Override
    public String toString() {
        return super.toString() + " (" + lugarHistorico + ")";
    }

}
