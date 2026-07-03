package data;

import model.Colaborador;
import model.Direccion;
import util.Validador;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorPersonas {

    public ArrayList<Colaborador> leerDesdeArchivo(String ruta) {
        ArrayList<Colaborador> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                try {
                    String[] datos = linea.split(";");

                    // Aqui se usa el validador del paquete util
                    Validador.validarDatos(datos);

                    String nombre = datos[0];
                    String rol = datos[1];
                    String calle = datos[2];
                    String ciudad = datos[3];

                    // Instanciamos el objeto componente
                    Direccion dir = new Direccion(calle, ciudad);
                    // Instanciamos el objeto principal (Composición)
                    Colaborador colab = new Colaborador(nombre, rol, dir);

                    lista.add(colab);

                } catch (Exception e) {
                    System.out.println("Error procesando dato: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error grave al leer el archivo: " + e.getMessage());
        }
        return lista;
    }
}