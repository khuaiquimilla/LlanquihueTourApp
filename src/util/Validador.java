package util;

public class Validador {
    // Usamos 'throws Exception' para que el error viaje hacia el GestorPersonas
    public static void validarDatos(String[] datos) throws Exception {
        if (datos.length != 4) {
            throw new Exception("La línea no tiene los 4 datos requeridos.");
        }
        if (datos[0].trim().isEmpty() || datos[1].trim().isEmpty()) {
            throw new Exception("El nombre y el rol no pueden estar vacíos.");
        }
    }
}