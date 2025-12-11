package pe.edu.utp.tp.componentes.ListaCircular;

public class NodoCircular {
    Usuario usuario;
    public NodoCircular siguiente;

    public NodoCircular(Usuario u) {
        this.usuario = u;
        this.siguiente = null;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}

