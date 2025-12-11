package pe.edu.utp.tp.componentes.PilaDinamica;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Actividad {
    private static int contadorId = 1;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private int id;
    private String descripcion;
    private String categoria;
    private Prioridad prioridad;
    private String fechaCreacion;
    private String responsable;
    private boolean completada;
    private String fechaCompletado;

    public enum Prioridad {
        URGENTE("🔴 Urgente", 1),
        ALTA("🟠 Alta", 2),
        MEDIA("🟡 Media", 3),
        BAJA("🟢 Baja", 4);

        private final String descripcion;
        private final int nivel;

        Prioridad(String desc, int nivel) {
            this.descripcion = desc;
            this.nivel = nivel;
        }

        public String getDescripcion() { return descripcion; }
        public int getNivel() { return nivel; }
    }

    public enum Categoria {
        ADMINISTRATIVO("📋 Administrativo"),
        ATENCION_CLIENTE("👥 Atención al Cliente"),
        MANTENIMIENTO("🔧 Mantenimiento"),
        CATALOGACION("📚 Catalogación"),
        INVENTARIO("📦 Inventario"),
        SISTEMA("💻 Sistema"),
        EVENTO("🎉 Evento"),
        OTROS("📌 Otros");

        private final String descripcion;

        Categoria(String desc) {
            this.descripcion = desc;
        }

        public String getDescripcion() { return descripcion; }
    }

    public Actividad(String descripcion, String categoria, Prioridad prioridad, String responsable) {
        this.id = contadorId++;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.prioridad = prioridad;
        this.fechaCreacion = LocalDateTime.now().format(FORMATO);
        this.responsable = responsable;
        this.completada = false;
        this.fechaCompletado = null;
    }

    public void marcarCompletada() {
        this.completada = true;
        this.fechaCompletado = LocalDateTime.now().format(FORMATO);
    }

    public int getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public Prioridad getPrioridad() { return prioridad; }
    public String getFechaCreacion() { return fechaCreacion; }
    public String getResponsable() { return responsable; }
    public boolean isCompletada() { return completada; }
    public String getFechaCompletado() { return fechaCompletado; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }

    @Override
    public String toString() {
        String estado = completada ? "✅ Completada" : "⏳ Pendiente";
        String info = "ID: " + id + " | " + prioridad.getDescripcion() +
                " | " + categoria +
                "\n   📝 " + descripcion +
                "\n   👤 Responsable: " + responsable +
                "\n   📅 Creada: " + fechaCreacion +
                "\n   " + estado;

        if (completada && fechaCompletado != null) {
            info += " el " + fechaCompletado;
        }

        return info;
    }

    public String toStringCorto() {
        return "[ID:" + id + "] " + prioridad.getDescripcion() + " - " + descripcion.substring(0, Math.min(40, descripcion.length())) + (descripcion.length() > 40 ? "..." : "");
    }
}