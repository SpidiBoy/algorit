package pe.edu.utp.tp.componentes.ListaDoblementeEnlazada;

public class NodoDoble {
    public Prestamo prestamo;
    public NodoDoble siguiente;
    public NodoDoble anterior;

    public NodoDoble(Prestamo p) {
        this.prestamo = p;
        this.siguiente = null;
        this.anterior = null;
    }

}
