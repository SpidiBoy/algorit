package pe.edu.utp.tp.componentes.ListaDoblementeEnlazada;

public class Libro {
    public String isbn;
    public String titulo;
    public String autor;
    public int anioPublicacion;
    public boolean disponible;

    public Libro(String isbn, String t, String a, int anio) {
        // Validaciones
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("❌ El ISBN no puede estar vacío");
        }
        if (t == null || t.trim().isEmpty()) {
            throw new IllegalArgumentException("❌ El título no puede estar vacío");
        }
        if (a == null || a.trim().isEmpty()) {
            throw new IllegalArgumentException("❌ El autor no puede estar vacío");
        }
        if (anio < -3000 || anio > 2100) {
            throw new IllegalArgumentException("❌ Año de publicación inválido");
        }

        this.isbn = isbn.trim();
        this.titulo = t.trim();
        this.autor = a.trim();
        this.anioPublicacion = anio;
        this.disponible = true;
    }

    @Override
    public String toString() {
        String estado = disponible ? "✅ Disponible" : "❌ Prestado";
        return "ISBN: " + isbn + " | Título: " + titulo + " | Autor: " + autor + " | Año: " + anioPublicacion + " | Estado: " + estado;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}