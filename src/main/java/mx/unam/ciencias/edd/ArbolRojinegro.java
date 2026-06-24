package mx.unam.ciencias.edd;

/**
 * Clase para árboles rojinegros. Un árbol rojinegro cumple las siguientes
 * propiedades:
 *
 * <ol>
 *  <li>Todos los vértices son NEGROS o ROJOS.</li>
 *  <li>La raíz es NEGRA.</li>
 *  <li>Todas las hojas (<code>null</code>) son NEGRAS (al igual que la raíz).</li>
 *  <li>Un vértice ROJO siempre tiene dos hijos NEGROS.</li>
 *  <li>Todo camino de un vértice a alguna de sus hojas descendientes tiene el
 *      mismo número de vértices NEGROS.</li>
 * </ol>
 *
 * Los árboles rojinegros se autobalancean.
 */
public class ArbolRojinegro<T extends Comparable<T>>
    extends ArbolBinarioOrdenado<T> {

    /**
     * Clase interna protegida para vértices.
     */
    protected class VerticeRojinegro extends Vertice {

        /** El color del vértice. */
        public Color color;

        /**
         * Constructor único que recibe un elemento.
         * @param elemento el elemento del vértice.
         */
        public VerticeRojinegro(T elemento) {
            super(elemento);
            this.color = Color.NINGUNO;
        }

        /**
         * Regresa una representación en cadena del vértice rojinegro.
         * @return una representación en cadena del vértice rojinegro.
         */
        @Override public String toString() {
            if(this.color == Color.NEGRO)
                return "N{" + elemento + "}";
            else
                return "R{" + elemento + "}";
        }      

        /**
         * Compara el vértice con otro objeto. La comparación es
         * <em>recursiva</em>.
         * @param objeto el objeto con el cual se comparará el vértice.
         * @return <code>true</code> si el objeto es instancia de la clase
         *         {@link VerticeRojinegro}, su elemento es igual al elemento de
         *         éste vértice, los descendientes de ambos son recursivamente
         *         iguales, y los colores son iguales; <code>false</code> en
         *         otro caso.
         */
        @Override public boolean equals(Object objeto) {
            if (objeto == null || getClass() != objeto.getClass())
                return false;
            @SuppressWarnings("unchecked")
                VerticeRojinegro vertice = (VerticeRojinegro)objeto;
            return (color == vertice.color && super.equals(objeto));
        }
    }

    /**
     * Constructor sin parámetros. Para no perder el constructor sin parámetros
     * de {@link ArbolBinarioOrdenado}.
     */
    public ArbolRojinegro() { super(); }

    /**
     * Construye un árbol rojinegro a partir de una colección. El árbol
     * rojinegro tiene los mismos elementos que la colección recibida.
     * @param coleccion la colección a partir de la cual creamos el árbol
     *        rojinegro.
     */
    public ArbolRojinegro(Coleccion<T> coleccion) {
        super(coleccion);
    }

    /**
     * Construye un nuevo vértice, usando una instancia de {@link
     * VerticeRojinegro}.
     * @param elemento el elemento dentro del vértice.
     * @return un nuevo vértice rojinegro con el elemento recibido dentro del mismo.
     */
    @Override protected Vertice nuevoVertice(T elemento) {
        return new VerticeRojinegro(elemento);
    }

    /**
     * Regresa el color del vértice rojinegro.
     * @param vertice el vértice del que queremos el color.
     * @return el color del vértice rojinegro.
     * @throws ClassCastException si el vértice no es instancia de {@link
     *         VerticeRojinegro}.
     */
    public Color getColor(VerticeArbolBinario<T> vertice) {
        VerticeRojinegro rjn=(VerticeRojinegro) vertice;
        return rjn.color;
    }

     private boolean esRojo(VerticeRojinegro vertice) {
	return vertice != null && vertice.color == Color.ROJO;
    }
    
    private boolean esNegro(VerticeRojinegro vertice) {
	return vertice == null || vertice.color == Color.NEGRO;
    }
    
    private VerticeRojinegro vrn(VerticeArbolBinario<T> vertice) {
	return (VerticeRojinegro) vertice;
    }

    private boolean esHijoIzquierdo(VerticeRojinegro vertice) {
	return vertice.padre != null && vertice.padre.izquierdo == vertice;
    }

    private boolean esHijoDerecho(VerticeRojinegro vertice) {
	return vertice.padre != null && vertice.padre.derecho == vertice;
    }

    private VerticeRojinegro padre(VerticeRojinegro vertice) {
	return vrn(vertice.padre);
    }

    private VerticeRojinegro hermano(VerticeRojinegro vertice) {
	if (vertice.padre == null) return null;
	return esHijoIzquierdo(vertice) ? vrn(vertice.padre.derecho) : vrn(vertice.padre.izquierdo);
    }
    /**
     * Agrega un nuevo elemento al árbol. El método invoca al método {@link
     * ArbolBinarioOrdenado#agrega}, y después balancea el árbol recoloreando
     * vértices y girando el árbol como sea necesario.
     * @param elemento el elemento a agregar.
     */
    @Override public void agrega(T elemento) {
        super.agrega(elemento);
        VerticeRojinegro nuevo=vrn(ultimoAgregado);
        nuevo.color=Color.ROJO;
        rebalanceoAgrega(nuevo);
    }
    private void rebalanceoAgrega(VerticeRojinegro vertice){
	if(vertice==null || !esRojo(vertice))
            return;
	VerticeRojinegro p = padre(vertice);
	if (p == null) {
	    vertice.color = Color.NEGRO;
	    return;
	}
	if (esNegro(p)) return;
	
	VerticeRojinegro a = padre(p);
	VerticeRojinegro t = hermano(p);
	
	if (esRojo(t)) {
	    p.color = Color.NEGRO;
	    t.color = Color.NEGRO;
	    a.color = Color.ROJO;
	    rebalanceoAgrega(a);
	    return;
	}
    
	if (esHijoIzquierdo(p) && esHijoDerecho(vertice)) {
	    super.giraIzquierda(p);
	    vertice = p;
	    p = padre(vertice);
	} else if (esHijoDerecho(p) && esHijoIzquierdo(vertice)) {
	    super.giraDerecha(p);
	    vertice = p;
	    p = padre(vertice);
	}
	
	p.color = Color.NEGRO;
	a.color = Color.ROJO;
	if (esHijoIzquierdo(vertice)) {
	    super.giraDerecha(a);
	} else {
	    super.giraIzquierda(a);
	}
    }
    /**
     * Elimina un elemento del árbol. El método elimina el vértice que contiene
     * el elemento, y recolorea y gira el árbol como sea necesario para
     * rebalancearlo.
     * @param elemento el elemento a eliminar del árbol.
     */
    @Override public void elimina(T elemento) {
	if(elemento==null)
            return;
	
        VerticeRojinegro vertice=vrn(super.busca(elemento));
        if(vertice==null)
            return;
	
        if(vertice.hayDerecho() && vertice.hayIzquierdo())
            vertice= vrn(super.intercambiaEliminable(vertice));

	VerticeRojinegro fantasma=(VerticeRojinegro) nuevoVertice(null);
        fantasma.color=Color.ROJO;
	
        if(!vertice.hayIzquierdo() && !vertice.hayDerecho()) {
            fantasma.color=Color.NEGRO;
            vertice.izquierdo=fantasma;
            fantasma.padre=vertice;
        }
	
        VerticeRojinegro hijo;
        if(vertice.hayIzquierdo())
            hijo = vrn(vertice.izquierdo);
        else
            hijo = vrn(vertice.derecho);
	
        super.eliminaVertice(vertice);
        elementos--;

        if(esRojo(hijo) || esRojo(vertice) ) {
            hijo.color=Color.NEGRO;
        }
       
        else
            rebalanceoElimina(hijo);

        if(fantasma==hijo){
            if(raiz==fantasma) {
                super.eliminaVertice(fantasma);
                super.limpia();
            }else if(esHijoIzquierdo(fantasma))
            fantasma.padre.izquierdo=null;
        else
            fantasma.padre.derecho=null;
        }

    }

    private void rebalanceoElimina(VerticeRojinegro vertice){
	 if(vertice==null)
            return;
       
        if(vertice.padre==null)
            return;
        VerticeRojinegro p= vrn(vertice.padre);
        VerticeRojinegro h= hermano(vertice);

       
        if(esRojo(h)) {
            p.color = Color.ROJO;
            h.color=Color.NEGRO;
            if(esHijoDerecho(vertice))
                super.giraDerecha(p);
            else
                super.giraIzquierda(p);
            p = vrn(vertice.padre);
            if(esHijoIzquierdo(vertice))
                h = vrn(p.derecho);
            else
                h = vrn(p.izquierdo);
        }

        VerticeRojinegro hi = vrn(h.izquierdo);
        VerticeRojinegro hd = vrn(h.derecho);
       
        if(esNegro(h) && esNegro(hi) && esNegro(hd)) {
            if(esNegro(p)) {
                h.color = Color.ROJO;
                rebalanceoElimina(p);
                return;
            }
         
            else{
                h.color=Color.ROJO;
                p.color=Color.NEGRO;
                return;
            }
        }

        if((esHijoIzquierdo(vertice) && esRojo(hi) && esNegro(hd)) || (esHijoDerecho(vertice) && esNegro(hi) && esRojo(hd))) {
            h.color = Color.ROJO;
            
         
            if(esHijoIzquierdo(vertice)){
                hi.color=Color.NEGRO;
                super.giraDerecha(h);
            }else{
                hd.color=Color.NEGRO;
                super.giraIzquierda(h);
            }
            h = hermano(vertice);
            hi = vrn(h.izquierdo);
            hd = vrn(h.derecho);
        }

        h.color=p.color;
        p.color=Color.NEGRO;
        if(esHijoDerecho(vertice)) {
            hi.color = Color.NEGRO;
            super.giraDerecha(p);
        }
        else {
            hd.color = Color.NEGRO;
            super.giraIzquierda(p);
        }

    }
    /**
     * Lanza la excepción {@link UnsupportedOperationException}: los árboles
     * rojinegros no pueden ser girados a la izquierda por los usuarios de la
     * clase, porque se desbalancean.
     * @param vertice el vértice sobre el que se quiere girar.
     * @throws UnsupportedOperationException siempre.
     */
    @Override public void giraIzquierda(VerticeArbolBinario<T> vertice) {
        throw new UnsupportedOperationException("Los árboles rojinegros no " +
                                                "pueden girar a la izquierda " +
                                                "por el usuario.");
    }

    /**
     * Lanza la excepción {@link UnsupportedOperationException}: los árboles
     * rojinegros no pueden ser girados a la derecha por los usuarios de la
     * clase, porque se desbalancean.
     * @param vertice el vértice sobre el que se quiere girar.
     * @throws UnsupportedOperationException siempre.
     */
    @Override public void giraDerecha(VerticeArbolBinario<T> vertice) {
        throw new UnsupportedOperationException("Los árboles rojinegros no " +
                                                "pueden girar a la derecha " +
                                                "por el usuario.");
    }
}
