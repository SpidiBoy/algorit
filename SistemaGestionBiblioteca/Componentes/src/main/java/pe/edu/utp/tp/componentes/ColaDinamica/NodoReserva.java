package pe.edu.utp.tp.componentes.ColaDinamica;

public class NodoReserva {
    Reserva reserva;
    NodoReserva siguiente;

    public NodoReserva(Reserva r) {
        this.reserva = r;
        this.siguiente = null;
    }
}


