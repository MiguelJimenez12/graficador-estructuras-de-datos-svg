package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.*;

public class Graficador {
    
    public static void graficar(String estructura, Lista<Integer> elementos) {
        switch (estructura) {
	    
	case "Pila":
	    Pila<Integer> pila = new Pila<>();
	    for (Integer e : elementos)
		pila.mete(e);
	    String svgPila = GraficadorPila.graficar(pila);
	    System.out.println(svgPila);
	    break;
	case "Cola":
	    Cola<Integer> cola = new Cola<>();
	    for (Integer e : elementos)
		cola.mete(e);
	    String svgCola = GraficadorCola.graficar(cola);
	    System.out.println(svgCola);
	    break;
	    
	case "Lista":
	    Lista<Integer> lista = new Lista<>();
	    for (Integer e : elementos)
		lista.agregaFinal(e);
	    String svgLista = GraficadorLista.graficar(lista);
	    System.out.println(svgLista);
	    break;
	    
	case "ArbolBinario":
	    ArbolBinarioCompleto<Integer> arbolBinario = new ArbolBinarioCompleto<>();
	    for (Integer e : elementos)
		arbolBinario.agrega(e);
	    String svgAB = GraficadorArbolBinario.graficar(arbolBinario);
	    System.out.println(svgAB);
	    break;
	    
	case "ArbolBinarioOrdenado":
	    ArbolBinarioOrdenado<Integer> arbolOrdenado = new ArbolBinarioOrdenado<>();
	    for (Integer e : elementos)
		arbolOrdenado.agrega(e);
	    String svgABO = GraficadorArbolBinarioOrdenado.graficar(arbolOrdenado);
	    System.out.println(svgABO);
	    break;
	    
	case "ArbolBinarioCompleto":
	    ArbolBinarioCompleto<Integer> arbolCompleto = new ArbolBinarioCompleto<>();
	    for (Integer e : elementos)
		arbolCompleto.agrega(e);
	    String svgABC = GraficadorArbolBinarioCompleto.graficar(arbolCompleto);
	    System.out.println(svgABC);
	    break;
	    
	case "ArbolAVL":
	    ArbolAVL<Integer> arbolAVL = new ArbolAVL<>();
	    for (Integer e : elementos)
		arbolAVL.agrega(e);
	    String svgAVL = GraficadorArbolAVL.graficar(arbolAVL);
	    System.out.println(svgAVL);
	    break;
	    
	case "ArbolRojinegro":
	    ArbolRojinegro<Integer> arbolRN = new ArbolRojinegro<>();
	    for (Integer e : elementos)
		arbolRN.agrega(e);
	    String svgRN = GraficadorArbolRojinegro.graficar(arbolRN);
	    System.out.println(svgRN);
	    break;
	    
	case "Grafica":
	    if (elementos.getLongitud() % 2 != 0) {
		System.err.println("Error: una gráfica requiere un número par de elementos (pares de vértices/aristas).");
		return;
	    }
	    Grafica<Integer> grafica = new Grafica<>();
	    for (Integer v : elementos)
		grafica.agrega(v);
	    for (int i = 0; i < elementos.getLongitud(); i += 2)
		grafica.conecta(elementos.get(i), elementos.get(i + 1));
	    String svgGrafica = GraficadorGrafica.graficar(grafica);
	    System.out.println(svgGrafica);
	    break;
	    
	default:
	    System.err.println("Error: estructura desconocida \"" + estructura + "\".");
	    break;
        }
    }
}
