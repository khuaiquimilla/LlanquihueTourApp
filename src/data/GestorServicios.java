package data;

// Importamos las clases del paquete model
import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

public class GestorServicios {

    // Método que crea y retorna los objetos
    public ServicioTuristico[] generarServiciosDePrueba() {

        // Creamos un arreglo estándar con 2 objetos por cada subclase
        ServicioTuristico[] servicios = new ServicioTuristico[6];

        // Los dos objetos de RutaGastronomica
        servicios[0] = new RutaGastronomica("Ruta Sabores del Sur", 4, 3);
        servicios[1] = new RutaGastronomica("Ruta Cervecera Llanquihue", 3, 2);

        // Los dos objetos de PaseoLacustre
        servicios[2] = new PaseoLacustre("Paseo Lago Todos los Santos", 2, "Catamarán");
        servicios[3] = new PaseoLacustre("Tour Islas de Chiloé", 5, "Lancha a motor");

        // Los dos objetos de ExcursionCultural
        servicios[4] = new ExcursionCultural("Tour Iglesias Patrimoniales", 6, "Iglesia de Castro");
        servicios[5] = new ExcursionCultural("Visita Museo Colonial", 3, "Museo Colonial Alemán de Frutillar");

        return servicios;
    }
}