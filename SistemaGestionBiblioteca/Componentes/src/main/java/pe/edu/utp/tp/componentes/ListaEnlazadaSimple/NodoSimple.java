package pe.edu.utp.tp.componentes.ListaEnlazadaSimple;

import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;

public class NodoSimple {
    Libro libro;
    NodoSimple siguiente;

    public NodoSimple(Libro libro) {
        this.libro = libro;
        this.siguiente = null;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public void setSiguiente(NodoSimple siguiente) {
        this.siguiente = siguiente;
    }

    public NodoSimple getSiguiente() {
        return siguiente;
    }
}

