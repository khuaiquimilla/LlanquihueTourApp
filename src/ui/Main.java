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
        // Muestra los servicios Turísticos (Polimorfismo + Colección)
        System.out.println("\n--- SISTEMA LLANQUIHUE TOUR (SEMANA 7) ---");
        GestorServicios serviciosGestor = new GestorServicios();

        // Recibimos el ArrayList polimórfico
        ArrayList<ServicioTuristico> listaServicios = serviciosGestor.generarServiciosDePrueba();

        // Recorrido polimórfico mediante la referencia de la superclase
        for (ServicioTuristico s : listaServicios) {
            s.mostrarInformacion();
        }

        System.out.println("\n--- FIN DE LA CARGA DE SERVICIOS ---");
    }
    }
