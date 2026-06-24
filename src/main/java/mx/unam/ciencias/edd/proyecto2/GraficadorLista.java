package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;

/**
 * Clase para graficar listas doblemente ligadas como SVG.
 */
public class GraficadorLista {

    private static final int RADIO = 20;
    private static final int SEPARACION = 50;
    private static final int ALTURA = 100;

    /**
     * Genera el SVG para una lista doblemente ligada.
     * @param lista la lista a graficar.
     * @return el código SVG como String.
     */
    public static String graficar(Lista<Integer> lista) {
        int n = lista.getLongitud();
        int ancho = n * (2 * RADIO + SEPARACION) + SEPARACION;

        StringBuilder svg = new StringBuilder();
        svg.append(String.format("<svg width='%d' height='%d' xmlns='http://www.w3.org/2000/svg'>\n", ancho, ALTURA));

        int x = SEPARACION;
        for (int i = 0; i < n; i++) {
            int valor = lista.get(i);

            // Dibuja círculo
            svg.append(String.format("<circle cx='%d' cy='%d' r='%d' stroke='black' stroke-width='2' fill='lightblue'/>\n",
                                     x, ALTURA / 2, RADIO));
            // Dibuja valor
            svg.append(String.format("<text x='%d' y='%d' text-anchor='middle' dy='.3em' font-size='12'>%d</text>\n",
                                     x, ALTURA / 2, valor));

            // Flechas hacia adelante y atrás
            if (i < n - 1) {
                int siguienteX = x + RADIO + SEPARACION;
                int y = ALTURA / 2;

                // Flecha hacia adelante →
                svg.append(String.format(
                    "<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='black' marker-end='url(#flecha)' />\n",
                    x + RADIO, y - 5, siguienteX - RADIO, y - 5));

                // Flecha hacia atrás ←
                svg.append(String.format(
                    "<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='black' marker-end='url(#flecha)' />\n",
                    siguienteX - RADIO, y + 5, x + RADIO, y + 5));
            }

            x += 2 * RADIO + SEPARACION;
        }

        // Definición de flecha
        svg.append("<defs>\n");
        svg.append("<marker id='flecha' markerWidth='10' markerHeight='7' refX='10' refY='3.5' orient='auto'>\n");
        svg.append("<polygon points='0 0, 10 3.5, 0 7' fill='black' />\n");
        svg.append("</marker>\n");
        svg.append("</defs>\n");

        svg.append("</svg>\n");
        return svg.toString();
    }
}
