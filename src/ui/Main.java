package ui;

import data.GestorDatos;
import data.GestorPersonas;
import model.Colaborador;
import model.Tour;
import java.util.ArrayList;
import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        // Inicializa el gestor de datos
        GestorDatos gestor = new GestorDatos();

        // Variable para la ruta del archivo tours.txt
        String rutaArchivo = "resources/tours.txt";
        ArrayList<Tour> catalogoTours = gestor.leerToursDesdeArchivo(rutaArchivo);

        // Inicializa el gestor de personas
        GestorPersonas gestor2 = new GestorPersonas();

        // Variable para la ruta del archivo colaboradores.txt
        String rutaArchivoColaboradores = "resources/colaboradores.txt";
        ArrayList<Colaborador> personal = gestor2.leerDesdeArchivo(rutaArchivoColaboradores);

        // Muestra el recorrido de los Tours
        System.out.println("--- TODOS LOS TOURS DISPONIBLES ---");
        for (Tour t : catalogoTours) {
            System.out.println(t.toString());
        }

        // Filtra los tours según una condición e imprime los resultados
        System.out.println("\n--- FILTRO: TOURS GASTRONÓMICOS ---");
        for (Tour t : catalogoTours) {
            if (t.getTipo().equalsIgnoreCase("gastronómico")) {
                System.out.println(t.toString());
            }
        }

        // Muestra el recorrido de los Las personas
        System.out.println("\n--- REGISTRO COMPLETO DE LLANQUIHUE TOUR ---");
        for (Colaborador c : personal) {
            System.out.println(c.toString());
        }

        // Muestra solo los guías turísticos
        System.out.println("\n--- FILTRO: SOLO GUÍAS TURÍSTICOS ---");
        for (Colaborador c : personal) {
            if (c.getRol().equalsIgnoreCase("Guia")) {
                System.out.println(c.toString());
            }
        }

        // Muestra solo los operadores
        System.out.println("\n--- FILTRO: SOLO OPERADORES ---");
        for (Colaborador c : personal) {
            if (c.getRol().equalsIgnoreCase("Operador")) {
                System.out.println(c.toString());
            }
        }

        System.out.println("\n--- SISTEMA LLANQUIHUE TOUR ---");

        // Instanciamos la clase encargada de los datos
        GestorServicios servicios = new GestorServicios();

        // Llamamos al método que trae nuestros objetos de prueba
        ServicioTuristico[] listaServicios = servicios.generarServiciosDePrueba();

        // Recorremos el arreglo y mostramos los objetos por consola
        for (int i = 0; i < listaServicios.length; i++) {
            // Se pasa el objeto al println, y se llama automáticamente al método toString() de cada subclase
            System.out.println("- " + listaServicios[i].toString());
        }


    }
}