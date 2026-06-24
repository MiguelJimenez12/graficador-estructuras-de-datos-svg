package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.ArbolBinarioCompleto;
import mx.unam.ciencias.edd.VerticeArbolBinario;

public class GraficadorArbolBinarioCompleto {

    private static final int RADIO = 20;
    private static final int VERTICAL = 80;
    private static final int HORIZONTAL = 30;

    /**
     * Genera el SVG para un árbol binario completo.
     * @param arbol el árbol a graficar.
     * @return el SVG como una cadena.
     */
    public static String graficar(ArbolBinarioCompleto<Integer> arbol) {
        int altura = arbol.altura();
        int anchoTotal = (int)Math.pow(2, altura) * (RADIO * 2 + HORIZONTAL);
        int altoTotal = (altura + 2) * VERTICAL;

        StringBuilder svg = new StringBuilder();
        svg.append(String.format("<svg width='%d' height='%d'>\n", anchoTotal, altoTotal));
        svg.append("<defs>\n");
        svg.append("<marker id='punta' markerWidth='10' markerHeight='10' refX='5' refY='5' orient='auto'>\n");
        svg.append("<circle cx='5' cy='5' r='3' fill='black'/>\n");
        svg.append("</marker>\n");
        svg.append("</defs>\n");

        if (!arbol.esVacia())
            dibujaVertice(arbol.raiz(), svg, anchoTotal / 2, RADIO + 10, anchoTotal / 4);

        svg.append("</svg>");
        return svg.toString();
    }

    private static void dibujaVertice(VerticeArbolBinario<Integer> v, StringBuilder svg,
                                      int x, int y, int dx) {
        // Dibuja líneas a hijos si existen
        if (v.hayIzquierdo()) {
            int xi = x - dx;
            int yi = y + VERTICAL;
            svg.append(String.format("<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='black'/>\n", x, y, xi, yi));
            dibujaVertice(v.izquierdo(), svg, xi, yi, dx / 2);
        }

        if (v.hayDerecho()) {
            int xd = x + dx;
            int yd = y + VERTICAL;
            svg.append(String.format("<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='black'/>\n", x, y, xd, yd));
            dibujaVertice(v.derecho(), svg, xd, yd, dx / 2);
        }

        // Dibuja el círculo del nodo
        svg.append(String.format("<circle cx='%d' cy='%d' r='%d' stroke='black' stroke-width='2' fill='lightgreen'/>\n", x, y, RADIO));
        svg.append(String.format("<text x='%d' y='%d' text-anchor='middle' dy='.3em' font-size='12'>%d</text>\n", x, y, Integer.parseInt(v.toString())));
    }
}
