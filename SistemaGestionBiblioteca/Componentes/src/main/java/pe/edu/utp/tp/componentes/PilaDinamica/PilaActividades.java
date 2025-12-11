package pe.edu.utp.tp.componentes.PilaDinamica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PilaActividades {
    private NodoPila tope;
    private int tamaño;
    private List<Actividad> historialCompletadas;

    public PilaActividades() {
        this.tope = null;
        this.tamaño = 0;
        this.historialCompletadas = new ArrayList<>();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // OPERACIONES BÁSICAS DE PILA (LIFO)
    // ══════════════════════════════════════════════════════════════════════════

    // PUSH - Agregar actividad al tope
    public void push(Actividad actividad) {
        NodoPila nuevo = new NodoPila(actividad);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamaño++;
        System.out.println("✅ Actividad agregada (PUSH): " + actividad.toStringCorto());
        System.out.println("   Total de actividades pendientes: " + tamaño);
    }

    // POP - Eliminar y retornar actividad del tope
    public Actividad pop() {
        if (estaVacia()) {
            System.out.println("❌ Pila vacía. No hay actividades pendientes.");
            return null;
        }

        Actividad actividad = tope.actividad;
        tope = tope.siguiente;
        tamaño--;

        System.out.println("🗑️ Actividad eliminada (POP):");
        System.out.println(actividad);

        return actividad;
    }

    // PEEK - Ver actividad del tope sin eliminar
    public Actividad peek() {
        if (estaVacia()) {
            System.out.println("❌ Pila vacía. No hay actividades pendientes.");
            return null;
        }
        return tope.actividad;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int getTamaño() {
        return tamaño;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // OPERACIONES DE GESTIÓN DE ACTIVIDADES
    // ══════════════════════════════════════════════════════════════════════════

    // Completar la actividad del tope
    public void completarActividad() {
        if (estaVacia()) {
            System.out.println("❌ No hay actividades pendientes para completar.");
            return;
        }

        Actividad actividad = tope.actividad;
        actividad.marcarCompletada();
        historialCompletadas.add(actividad);

        System.out.println("\n✅ ACTIVIDAD COMPLETADA:");
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println(actividad);
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        // Eliminar de la pila
        tope = tope.siguiente;
        tamaño--;

        System.out.println("\n📊 Actividades restantes: " + tamaño);
    }

    // Descartar la actividad del tope sin completar
    public void descartarActividad() {
        if (estaVacia()) {
            System.out.println("❌ No hay actividades para descartar.");
            return;
        }

        Actividad actividad = tope.actividad;

        System.out.println("\n🗑️ ACTIVIDAD DESCARTADA (no completada):");
        System.out.println(actividad.toStringCorto());

        tope = tope.siguiente;
        tamaño--;

        System.out.println("✅ Actividad eliminada sin registrar en historial.");
    }

    // Ver todas las actividades pendientes
    public void verTodasLasActividades() {
        if (estaVacia()) {
            System.out.println("\n❌ No hay actividades pendientes.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         📚 PILA DE ACTIVIDADES PENDIENTES (LIFO)          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n⬆️  TOPE (última agregada - próxima a ejecutar)\n");

        NodoPila actual = tope;
        int posicion = 1;

        while (actual != null) {
            System.out.println(posicion + ". " + actual.actividad);
            System.out.println("   ─────────────────────────────────────────────────────");
            actual = actual.siguiente;
            posicion++;
        }

        System.out.println("\n⬇️  BASE (primera agregada - última a ejecutar)");
        System.out.println("\n📊 Total: " + tamaño + " actividades pendientes");
    }

    // Ver solo el tope con detalles
    public void verTopeDePila() {
        if (estaVacia()) {
            System.out.println("\n❌ Pila vacía.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         ⬆️  ACTIVIDAD EN EL TOPE DE LA PILA                ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n" + tope.actividad);
        System.out.println("\n💡 Esta es la próxima actividad a ejecutar (LIFO)");
    }

    // ══════════════════════════════════════════════════════════════════════════
    // BÚSQUEDAS Y FILTROS
    // ══════════════════════════════════════════════════════════════════════════

    public void buscarPorId(int id) {
        if (estaVacia()) {
            System.out.println("❌ Pila vacía.");
            return;
        }

        NodoPila actual = tope;
        int posicion = 1;

        while (actual != null) {
            if (actual.actividad.getId() == id) {
                System.out.println("\n🔎 ACTIVIDAD ENCONTRADA:");
                System.out.println("╔════════════════════════════════════════════════════════════╗");
                System.out.println(actual.actividad);
                System.out.println("╚════════════════════════════════════════════════════════════╝");
                System.out.println("📍 Posición en la pila: " + posicion + " (desde el tope)");
                return;
            }
            actual = actual.siguiente;
            posicion++;
        }

        System.out.println("❌ No se encontró ninguna actividad con ID: " + id);
    }

    public void filtrarPorPrioridad(Actividad.Prioridad prioridad) {
        if (estaVacia()) {
            System.out.println("❌ Pila vacía.");
            return;
        }

        boolean encontrado = false;
        NodoPila actual = tope;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   ACTIVIDADES CON PRIORIDAD: " + prioridad.getDescripcion() + "            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        while (actual != null) {
            if (actual.actividad.getPrioridad() == prioridad) {
                System.out.println(actual.actividad);
                System.out.println("─────────────────────────────────────────────────────");
                encontrado = true;
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("❌ No hay actividades con esa prioridad.");
        }
    }

    public void filtrarPorCategoria(String categoria) {
        if (estaVacia()) {
            System.out.println("❌ Pila vacía.");
            return;
        }

        boolean encontrado = false;
        NodoPila actual = tope;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   ACTIVIDADES DE CATEGORÍA: " + categoria + "                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        while (actual != null) {
            if (actual.actividad.getCategoria().equals(categoria)) {
                System.out.println(actual.actividad);
                System.out.println("─────────────────────────────────────────────────────");
                encontrado = true;
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("❌ No hay actividades de esa categoría.");
        }
    }

    public void filtrarPorResponsable(String responsable) {
        if (estaVacia()) {
            System.out.println("❌ Pila vacía.");
            return;
        }

        boolean encontrado = false;
        NodoPila actual = tope;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   ACTIVIDADES DE: " + responsable + "                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        while (actual != null) {
            if (actual.actividad.getResponsable().equalsIgnoreCase(responsable)) {
                System.out.println(actual.actividad);
                System.out.println("─────────────────────────────────────────────────────");
                encontrado = true;
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("❌ No hay actividades asignadas a ese responsable.");
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // HISTORIAL Y ESTADÍSTICAS
    // ══════════════════════════════════════════════════════════════════════════

    public void verHistorialCompletadas() {
        if (historialCompletadas.isEmpty()) {
            System.out.println("\n❌ No hay actividades completadas en el historial.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         ✅ HISTORIAL DE ACTIVIDADES COMPLETADAS            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        for (int i = 0; i < historialCompletadas.size(); i++) {
            System.out.println((i + 1) + ". " + historialCompletadas.get(i));
            System.out.println("─────────────────────────────────────────────────────");
        }

        System.out.println("\n📊 Total completadas: " + historialCompletadas.size());
    }

    public void mostrarEstadisticas() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         📊 ESTADÍSTICAS DEL SISTEMA DE ACTIVIDADES        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.println("\n📚 Actividades pendientes: " + tamaño);
        System.out.println("✅ Actividades completadas: " + historialCompletadas.size());
        System.out.println("📈 Total procesadas: " + (tamaño + historialCompletadas.size()));

        if (tamaño + historialCompletadas.size() > 0) {
            double porcentaje = (historialCompletadas.size() * 100.0) / (tamaño + historialCompletadas.size());
            System.out.println("📊 Tasa de completitud: " + String.format("%.2f", porcentaje) + "%");
        }

        // Contar por prioridad
        Map<Actividad.Prioridad, Integer> porPrioridad = new HashMap<>();
        NodoPila actual = tope;

        while (actual != null) {
            Actividad.Prioridad p = actual.actividad.getPrioridad();
            porPrioridad.put(p, porPrioridad.getOrDefault(p, 0) + 1);
            actual = actual.siguiente;
        }

        if (!porPrioridad.isEmpty()) {
            System.out.println("\n📋 Distribución por prioridad (pendientes):");
            for (Map.Entry<Actividad.Prioridad, Integer> entry : porPrioridad.entrySet()) {
                System.out.println("   " + entry.getKey().getDescripcion() + ": " + entry.getValue());
            }
        }

        // Contar por categoría
        Map<String, Integer> porCategoria = new HashMap<>();
        actual = tope;

        while (actual != null) {
            String cat = actual.actividad.getCategoria();
            porCategoria.put(cat, porCategoria.getOrDefault(cat, 0) + 1);
            actual = actual.siguiente;
        }

        if (!porCategoria.isEmpty()) {
            System.out.println("\n📂 Distribución por categoría (pendientes):");
            for (Map.Entry<String, Integer> entry : porCategoria.entrySet()) {
                System.out.println("   " + entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // OPERACIONES AVANZADAS
    // ══════════════════════════════════════════════════════════════════════════

    public void vaciarPila() {
        if (estaVacia()) {
            System.out.println("❌ La pila ya está vacía.");
            return;
        }

        int eliminadas = tamaño;
        tope = null;
        tamaño = 0;

        System.out.println("✅ Pila vaciada. Se eliminaron " + eliminadas + " actividades pendientes.");
        System.out.println("⚠️  Las actividades NO se guardaron en el historial.");
    }

    public void invertirPila() {
        if (estaVacia() || tamaño == 1) {
            System.out.println("⚠️  No hay suficientes elementos para invertir.");
            return;
        }

        // Usar pila auxiliar
        PilaActividades pilaAux = new PilaActividades();

        while (!estaVacia()) {
            pilaAux.push(pop());
        }

        while (!pilaAux.estaVacia()) {
            push(pilaAux.pop());
        }

        System.out.println("🔄 Pila invertida. El tope ahora es la base y viceversa.");
    }

    public void duplicarTope() {
        if (estaVacia()) {
            System.out.println("❌ No hay actividad en el tope para duplicar.");
            return;
        }

        Actividad original = tope.actividad;
        Actividad duplicada = new Actividad(
                "[COPIA] " + original.getDescripcion(),
                original.getCategoria(),
                original.getPrioridad(),
                original.getResponsable()
        );

        push(duplicada);
        System.out.println("✅ Actividad del tope duplicada.");
    }

    public int contarElementos() {
        return tamaño;
    }

    public void limpiarHistorial() {
        int eliminadas = historialCompletadas.size();
        historialCompletadas.clear();
        System.out.println("✅ Historial limpiado. Se eliminaron " + eliminadas + " registros.");
    }

    // Copiar pila sin modificar original
    public PilaActividades copiar() {
        PilaActividades copia = new PilaActividades();
        PilaActividades temp = new PilaActividades();

        // Pasar a temporal invirtiendo
        NodoPila actual = tope;
        while (actual != null) {
            temp.push(actual.actividad);
            actual = actual.siguiente;
        }

        // Pasar de temporal a copia (restaura orden)
        while (!temp.estaVacia()) {
            Actividad act = temp.tope.actividad;
            copia.push(act);
            temp.tope = temp.tope.siguiente;
            temp.tamaño--;
        }

        System.out.println("✅ Pila copiada. Total de elementos: " + copia.getTamaño());
        return copia;
    }
}