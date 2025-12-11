package pe.edu.utp.tp.componentes.ListaDoblementeEnlazada;

import pe.edu.utp.tp.componentes.ListaCircular.Usuario;

public class Prestamo {
    private static int contadorId = 1;

    private int idPrestamo;
    Libro libro;
    Usuario usuario;
    String fechaPrestamo;
    String fechaDevolucionEsperada;
    String fechaDevolucionReal;
    private boolean devuelto;


    public Prestamo(Libro l, Usuario u, String fechaPrestamo, String fechaDevolucionEsperada) {
        this.idPrestamo = contadorId++;
        this.libro = l;
        this.usuario = u;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
        this.fechaDevolucionReal = null;
        this.devuelto = false;
    }

    public int getIdPrestamo() { return this.idPrestamo; }
    public boolean isDevuelto() { return this.devuelto; }

    public void registrarDevolucion(String fechaDevolucion) {
        this.fechaDevolucionReal = fechaDevolucion;
        this.devuelto = true;
    }

    @Override
    public String toString() {
        String estado = devuelto ? "✅ Devuelto" : "⏳ Activo";
        String info = "ID: " + idPrestamo + " | Libro: " + libro.titulo + " | Usuario: " + usuario.getNombre() +
                " | Préstamo: " + fechaPrestamo + " | Devolución esperada: " + fechaDevolucionEsperada;
        if (devuelto && fechaDevolucionReal != null) {
            info += " | Devuelto el: " + fechaDevolucionReal;
        }
        info += " | Estado: " + estado;
        return info;
    }

    public static int getContadorId() {
        return contadorId;
    }

    public static void setContadorId(int contadorId) {
        Prestamo.contadorId = contadorId;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getFechaDevolucionEsperada() {
        return fechaDevolucionEsperada;
    }

    public void setFechaDevolucionEsperada(String fechaDevolucionEsperada) {
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
    }

    public String getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public void setFechaDevolucionReal(String fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    public void setDevuelto(boolean devuelto) {
        this.devuelto = devuelto;
    }
}

