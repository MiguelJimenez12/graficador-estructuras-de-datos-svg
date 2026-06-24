package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Grafica;
import mx.unam.ciencias.edd.VerticeGrafica;
import mx.unam.ciencias.edd.Lista;

public class GraficadorGrafica {

    private static class Punto {
        int x, y;
        Punto(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static String graficar(Grafica<Integer> grafica) {
        StringBuilder svg = new StringBuilder();
        int r = 20, radio = 150;
        int cx = 200, cy = 200;

        int n = grafica.getElementos();
        if (n == 0)
            return "<svg xmlns='http://www.w3.org/2000/svg' width='100' height='100'/>\n";

        double angulo = 2 * Math.PI / n;

        Lista<VerticeGrafica<Integer>> vertices = new Lista<>();
        Lista<Punto> posiciones = new Lista<>();

        int i = 0;
        for (Integer e : grafica) {
            VerticeGrafica<Integer> v = grafica.vertice(e);
            vertices.agrega(v);
            int x = (int)(cx + radio * Math.cos(i * angulo));
            int y = (int)(cy + radio * Math.sin(i * angulo));
            posiciones.agrega(new Punto(x, y));
            i++;
        }

        svg.append(String.format("<svg xmlns='http://www.w3.org/2000/svg' width='%d' height='%d'>\n", cx * 2 + 50, cy * 2 + 50));

        int j = 0;
        for (VerticeGrafica<Integer> v : vertices) {
            Punto p1 = get(posiciones, j);
            for (VerticeGrafica<Integer> u : v.vecinos()) {
                int k = buscarIndice(vertices, u);
                if (k != -1 && j < k) {
                    Punto p2 = get(posiciones, k);
                    svg.append(String.format(
                        "<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='black'/>\n",
                        p1.x, p1.y, p2.x, p2.y));
                }
            }
            j++;
        }

        // Dibujar vértices
        j = 0;
        for (VerticeGrafica<Integer> v : vertices) {
            Punto p = get(posiciones, j);
            svg.append(String.format("<circle cx='%d' cy='%d' r='%d' fill='orange' stroke='black'/>\n", p.x, p.y, r));
            svg.append(String.format("<text x='%d' y='%d' font-size='14' text-anchor='middle' dominant-baseline='middle'>%d</text>\n", p.x, p.y, v.get()));
            j++;
        }

        svg.append("</svg>\n");
        return svg.toString();
    }

    private static int buscarIndice(Lista<VerticeGrafica<Integer>> lista, VerticeGrafica<Integer> v) {
        int i = 0;
        for (VerticeGrafica<Integer> u : lista) {
            if (u.get().equals(v.get()))
                return i;
            i++;
        }
        return -1;
    }

    private static Punto get(Lista<Punto> lista, int i) {
        int j = 0;
        for (Punto p : lista) {
            if (j == i)
                return p;
            j++;
        }
        return null;
    }
}
