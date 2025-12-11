package pe.edu.utp.tp.componentes.PilaDinamica;

import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;

public class NodoPila {
    Libro libro;
    Actividad actividad;
    NodoPila siguiente;

    // Constructor para Libro
    public NodoPila(Libro libro) {
        this.libro = libro;
        this.actividad = null;
        this.siguiente = null;
    }

    // Constructor para Actividad
    public NodoPila(Actividad actividad) {
        this.actividad = actividad;
        this.libro = null;
        this.siguiente = null;
    }
}
