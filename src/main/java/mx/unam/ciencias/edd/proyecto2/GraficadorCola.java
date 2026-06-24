package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Cola;

public class GraficadorCola {

    public static String graficar(Cola<Integer> cola) {
        StringBuilder svg = new StringBuilder();
        int xInicial = 30;
        int y = 30;
        int anchoElemento = 60;
        int altoElemento = 30;
        int incrementoX = 70;
        int elementos = 0;

        Cola<Integer> copia = new Cola<>();
        while (!cola.esVacia()) {
            copia.mete(cola.saca());
            elementos++;
        }

        while (!copia.esVacia()) {
            cola.mete(copia.saca());
        }

        // Calcular dimensiones
        int anchoSVG = (elementos == 0) ? 100 : 
            xInicial + (elementos * incrementoX) + (anchoElemento - incrementoX) + xInicial;
        int altoSVG = 100;

        // Encabezado SVG
        svg.append(String.format(
            "<svg xmlns='http://www.w3.org/2000/svg' width='%d' height='%d'>\n",
            anchoSVG, altoSVG
        ));

        // Dibujar elementos (iterar nuevamente)
        int x = xInicial;
        while (!cola.esVacia()) {
            Integer elemento = cola.saca();
            
            // Rectángulo
            svg.append(String.format(
                "<rect x='%d' y='%d' width='%d' height='%d' " +
                "fill='lightgreen' stroke='black'/>\n",
                x, y, anchoElemento, altoElemento
            ));
            
            // Texto
            svg.append(String.format(
                "<text x='%d' y='%d' font-size='14' " +
                "text-anchor='middle' dominant-baseline='middle'>%d</text>\n",
                x + (anchoElemento / 2), y + (altoElemento / 2), elemento
            ));
            
            x += incrementoX;
            // Restaurar elemento a la cola original si es necesario
            copia.mete(elemento);
        }

        // Restaurar cola original
        while (!copia.esVacia()) {
            cola.mete(copia.saca());
        }

        svg.append("</svg>");
        return svg.toString();
    }
}
