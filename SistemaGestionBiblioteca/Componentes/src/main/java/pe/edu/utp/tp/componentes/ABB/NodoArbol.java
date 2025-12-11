package pe.edu.utp.tp.componentes.ABB;

import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;

public class NodoArbol {
    Libro libro;
    NodoArbol izquierda;
    NodoArbol derecha;

    public NodoArbol(Libro libro) {
        this.libro = libro;
        this.izquierda = null;
        this.derecha = null;
    }
}

