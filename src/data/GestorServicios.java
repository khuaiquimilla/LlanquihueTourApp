package data;
import java.util.ArrayList;

// Importamos la superclase y sus subclases desde el paquete model
import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

public class GestorServicios {

    public ArrayList<ServicioTuristico> generarServiciosDePrueba() {

        // Se crea la lista
        ArrayList<ServicioTuristico> listaServicios = new ArrayList<>();

        // Se instancian los objetos

        // 1. Agregamos dos Rutas Gastronómicas
        listaServicios.add(new RutaGastronomica("Ruta Sabores del Sur", 4, 3));
        listaServicios.add(new RutaGastronomica("Ruta Cervecera Llanquihue", 3, 2));

        // 2. Agregamos dos Paseos Lacustres
        listaServicios.add(new PaseoLacustre("Paseo Lago Todos los Santos", 2, "Catamarán"));
        listaServicios.add(new PaseoLacustre("Tour Islas de Chiloé", 5, "Lancha a motor"));

        // 3. Agregamos una Excursión Cultural
        listaServicios.add(new ExcursionCultural("Tour Iglesias Patrimoniales", 6, "Iglesia de Castro"));

        // Retornamos la lista completa. El 'Main' la recibirá para poder imprimirla.
        return listaServicios;
    }
}