package mx.unam.ciencias.edd.proyecto2;

/**
 * Verifica si un nombre de estructura es válido.
 */
public class EstructuraValida {
    public static boolean esValida(String s) {
        return s.equals("Pila") ||
	       s.equals("Cola") ||
	       s.equals("Lista") ||
	       s.equals("ArbolAVL") ||
	       s.equals("ArbolRojinegro") ||
	       s.equals("ArbolBinario") ||
	       s.equals("ArbolBinarioOrdenado") ||
	       s.equals("ArbolBinarioCompleto") ||
               s.equals("Grafica");
    }
}
