package pe.edu.utp.tp.componentes.ColaDinamica;

import pe.edu.utp.tp.componentes.ListaCircular.Usuario;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;

public class Reserva {
    private static int contadorId = 1;

    private int idReserva;
    Libro libro;
    Usuario usuario;
    int prioridad; // 1 (Alta) > 2 (Media) > 3 (Baja)
    String fechaReserva;
    EstadoReserva estado;

    public enum EstadoReserva {
        ACTIVA("⏳ En espera"),
        LISTA_PARA_RECOGER("📬 Lista para recoger"),
        RECOGIDA("✅ Recogida"),
        CANCELADA("❌ Cancelada");

        private final String descripcion;

        EstadoReserva(String desc) {
            this.descripcion = desc;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public Reserva(Libro l, Usuario u, int p, String fecha) {
        this.idReserva = contadorId++;
        this.libro = l;
        this.usuario = u;
        this.prioridad = p;
        this.fechaReserva = fecha;
        this.estado = EstadoReserva.ACTIVA;
    }

    public int getIdReserva() { return idReserva; }
    public int getPrioridad() { return prioridad; }
    public EstadoReserva getEstado() { return estado; }
    public void setEstado(EstadoReserva estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "ID: " + idReserva +
                " | Libro: " + libro.titulo +
                " | Usuario: " + usuario.getNombre() +
                " | Prioridad: " + prioridad +
                " | Estado: " + estado.getDescripcion() +
                " | Fecha: " + fechaReserva;
    }
}