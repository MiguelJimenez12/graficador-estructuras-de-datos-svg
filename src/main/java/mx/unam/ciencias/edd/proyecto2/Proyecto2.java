package mx.unam.ciencias.edd.proyecto2;

import java.io.InputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * Clase principal del proyecto.
 */
public class Proyecto2 {

    public static void main(String[] args) {
        InputStream entrada = System.in;

        if (args.length > 1) {
            System.err.println("Uso: java Proyecto2 [archivo]");
            return;
        }

        if (args.length == 1) {
            try {
                entrada = new FileInputStream(args[0]);
            } catch (FileNotFoundException e) {
                System.err.println("Error: no se pudo abrir el archivo '" + args[0] + "'.");
                return;
            }
        }

        try {
            Entrada datos = new Entrada(entrada);
            Graficador.graficar(datos.getEstructura(), datos.getElementos());
        } catch (ExcepcionEntrada e) {
            System.err.println("Error de entrada: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }
    }
}
