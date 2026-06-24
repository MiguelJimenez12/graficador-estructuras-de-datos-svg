package mx.unam.ciencias.edd.proyecto2;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;

import mx.unam.ciencias.edd.Lista;

/**
 * Clase encargada de procesar la entrada.
 */
public class Entrada {

    private String estructura;
    private Lista<Integer> elementos;

    public Entrada(InputStream in) throws ExcepcionEntrada {
        elementos = new Lista<>();
        try {
            leerEntrada(in);
        } catch (IOException e) {
            throw new ExcepcionEntrada("Error al leer la entrada.");
        }
    }

    private void leerEntrada(InputStream in) throws IOException, ExcepcionEntrada {
        InputStreamReader reader = new InputStreamReader(in);
        StringBuilder token = new StringBuilder();
        int c;

        while ((c = reader.read()) != -1) {
            char ch = (char) c;

            if (ch == '#') {
                while ((c = reader.read()) != -1 && (char) c != '\n');
                continue;
            }

            if (Character.isWhitespace(ch)) {
                if (token.length() > 0) {
                    procesaToken(token.toString());
                    token.setLength(0);
                }
            } else {
                token.append(ch);
            }
        }

        // Último token si no terminó en espacio
        if (token.length() > 0)
            procesaToken(token.toString());

        if (estructura == null)
            throw new ExcepcionEntrada("No se encontró una estructura válida en la entrada.");

        if (estructura.equals("Grafica") && elementos.getLongitud() % 2 != 0)
            throw new ExcepcionEntrada("Una gráfica debe tener un número par de enteros.");
    }

    private void procesaToken(String token) throws ExcepcionEntrada {
        if (estructura == null) {
            if (EstructuraValida.esValida(token)) {
                estructura = token;
            } else {
                throw new ExcepcionEntrada("Estructura desconocida: " + token);
            }
        } else {
            try {
                int e = Integer.parseInt(token);
                elementos.agregaFinal(e);
            } catch (NumberFormatException e) {
                throw new ExcepcionEntrada("Se esperaba un entero, pero se encontró: " + token);
            }
        }
    }

    public String getEstructura() {
        return estructura;
    }

    public Lista<Integer> getElementos() {
        return elementos;
    }
}
