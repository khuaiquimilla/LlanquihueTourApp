package model;

public class RutaGastronomica extends ServicioTuristico {

    // Declaración de variables de RutaGastronómica
    private Integer numeroDeParadas;

    // Constructor
    public RutaGastronomica(String nombre, Integer duracionHoras, Integer numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    // Getters y Setters
    public Integer getNumeroDeParadas() { return numeroDeParadas; }
    public void setNumeroDeParadas(Integer numeroDeParadas) { this.numeroDeParadas = numeroDeParadas; }

    // Sobrescritura del método
    @Override
    public void mostrarInformacion() {
        // Llama al print de la superclase y le añade el dato de paradas gastronómicas
        super.mostrarInformacion();
        System.out.println(" - Categoría: Ruta Gastronómica [" + numeroDeParadas + " paradas].");
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + " (" + numeroDeParadas + " paradas)";
    }
}