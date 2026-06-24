
package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.ArbolAVL;
import mx.unam.ciencias.edd.VerticeArbolBinario;

public class GraficadorArbolAVL {

    public static String graficar(ArbolAVL<Integer> arbol) {
        StringBuilder svg = new StringBuilder();

        if (arbol.esVacia()) {
            svg.append("<svg xmlns='http://www.w3.org/2000/svg' width='100' height='100'/>\n");
            return svg.toString();
        }

        int radio = 20;
        int verticalGap = 70;
        int svgWidth = (int) Math.pow(2, arbol.altura() + 1) * radio;
        int svgHeight = (arbol.altura() + 1) * verticalGap + 50;

        svg.append(String.format("<svg xmlns='http://www.w3.org/2000/svg' width='%d' height='%d'>\n", svgWidth, svgHeight));

        int rootX = svgWidth / 2;
        int rootY = 40;

        graficarVertice(arbol.raiz(), rootX, rootY, svgWidth / 4, svg, radio, verticalGap);

        svg.append("</svg>\n");
        return svg.toString();
    }

    private static void graficarVertice(VerticeArbolBinario<Integer> v,
                                        int x, int y, int dx,
                                        StringBuilder svg,
                                        int radio, int dy) {
        if (v.hayIzquierdo()) {
            int childX = x - dx;
            int childY = y + dy;
            svg.append(String.format(
                "<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='black'/>\n", x, y, childX, childY));
            graficarVertice(v.izquierdo(), childX, childY, dx / 2, svg, radio, dy);
        }

        if (v.hayDerecho()) {
            int childX = x + dx;
            int childY = y + dy;
            svg.append(String.format(
                "<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='black'/>\n", x, y, childX, childY));
            graficarVertice(v.derecho(), childX, childY, dx / 2, svg, radio, dy);
        }

        // Calcular balance manualmente
        int altIzq = v.hayIzquierdo() ? v.izquierdo().altura() : -1;
        int altDer = v.hayDerecho() ? v.derecho().altura() : -1;
        int balance = altIzq - altDer;

        // Dibuja el nodo
        svg.append(String.format(
            "<circle cx='%d' cy='%d' r='%d' fill='white' stroke='black'/>\n", x, y, radio));
        svg.append(String.format(
            "<text x='%d' y='%d' font-size='14' fill='black' text-anchor='middle' dominant-baseline='middle'>%d</text>\n",
            x, y, v.get()));

        // Texto del nivel y balance sobre el nodo
        svg.append(String.format(
            "<text x='%d' y='%d' font-size='12' fill='black' text-anchor='middle'>{%d/%d}</text>\n",
            x, y - radio - 5, v.altura(), balance));
    }
}
