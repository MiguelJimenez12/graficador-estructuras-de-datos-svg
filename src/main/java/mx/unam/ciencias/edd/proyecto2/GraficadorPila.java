package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Pila;

public class GraficadorPila {

    public static String graficar(Pila<Integer> pila) {
        StringBuilder svg = new StringBuilder();
        int x = 10, y = 10, width = 60, height = 40;
        int incrementoY = 50;
        int elementos = 0;

        // Extraer elementos en orden visual (de arriba hacia abajo)
        String[] elementosTexto = pila.toString().split("\n");

        // Inicia SVG
        svg.append(String.format(
            "<svg xmlns='http://www.w3.org/2000/svg' width='200' height='%d'>\n",
            elementosTexto.length * incrementoY + 20
        ));

        for (String elemento : elementosTexto) {
            if (elemento.isBlank()) continue;

            svg.append(String.format(
                "<rect x='%d' y='%d' width='%d' height='%d' fill='lightblue' stroke='black'/>\n",
                x, y, width, height
            ));
            svg.append(String.format(
                "<text x='%d' y='%d' font-size='14' text-anchor='middle' dominant-baseline='middle'>%s</text>\n",
                x + width / 2, y + height / 2, elemento
            ));

            y += incrementoY;
            elementos++;
        }

        // Cierra SVG
        svg.append("</svg>\n");
        return svg.toString();
    }
}
