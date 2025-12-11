package pe.edu.utp.tp.componentes.ListaDoblementeEnlazada;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class GestionPrestamos {
    private NodoDoble cabeza;
    private NodoDoble cola;
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public GestionPrestamos() {
        this.cabeza = null;
        this.cola = null;
    }

    // OPERACIONES BÁSICAS

    public void prestar(Prestamo p) {
        if (!p.libro.isDisponible()) {
            System.out.println("❌ El libro '" + p.libro.titulo + "' no está disponible.");
            return;
        }

        NodoDoble nuevo = new NodoDoble(p);
        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }

        p.libro.setDisponible(false);
        System.out.println("✅ Préstamo registrado: " + p);
    }

    public void devolver(NodoDoble nodoADevolver, String fechaDevolucion) {
        if (nodoADevolver == null) return;

        nodoADevolver.prestamo.libro.setDisponible(true);
        nodoADevolver.prestamo.registrarDevolucion(fechaDevolucion);

        System.out.println("✅ Préstamo devuelto: " + nodoADevolver.prestamo);
    }

    public NodoDoble buscarPorId(int idPrestamo) {
        NodoDoble actual = cabeza;
        while (actual != null) {
            if (actual.prestamo.getIdPrestamo() == idPrestamo) {
                return actual;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public void recorrido() {
        if (cabeza == null) {
            System.out.println("\n❌ No hay préstamos registrados.");
            return;
        }
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              LISTA DE PRÉSTAMOS                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        NodoDoble actual = cabeza;
        while (actual != null) {
            System.out.println("\n" + actual.prestamo);
            actual = actual.siguiente;
        }
    }

    public void recorridoInverso() {
        if (cola == null) {
            System.out.println("\n❌ No hay préstamos registrados.");
            return;
        }
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         LISTA DE PRÉSTAMOS (ORDEN INVERSO)                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        NodoDoble actual = cola;
        while (actual != null) {
            System.out.println("\n" + actual.prestamo);
            actual = actual.anterior;
        }
    }

    // BÚSQUEDAS Y FILTROS

    public void verPrestamosPorUsuario(String idUsuario) {
        boolean encontrado = false;
        NodoDoble actual = cabeza;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         PRÉSTAMOS DEL USUARIO: " + idUsuario + "                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        while (actual != null) {
            if (actual.prestamo.getUsuario().getId().equals(idUsuario)) {
                System.out.println("\n" + actual.prestamo);
                encontrado = true;
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\n❌ Este usuario no tiene préstamos registrados.");
        }
    }

    public void verPrestamosPorLibro(String isbn) {
        boolean encontrado = false;
        NodoDoble actual = cabeza;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         HISTORIAL DEL LIBRO (ISBN: " + isbn + ")              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        while (actual != null) {
            if (actual.prestamo.getLibro().isbn.equals(isbn)) {
                System.out.println("\n" + actual.prestamo);
                encontrado = true;
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\n❌ Este libro no tiene préstamos registrados.");
        }
    }

    public void verPrestamosAtrasados(String fechaActual) {
        boolean hayAtrasados = false;
        NodoDoble actual = cabeza;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              ⚠️  PRÉSTAMOS ATRASADOS                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        try {
            LocalDate hoy = LocalDate.parse(fechaActual, FORMATO_FECHA);

            while (actual != null) {
                if (!actual.prestamo.isDevuelto()) {
                    LocalDate fechaEsperada = LocalDate.parse(
                            actual.prestamo.getFechaDevolucionEsperada(),
                            FORMATO_FECHA
                    );

                    if (hoy.isAfter(fechaEsperada)) {
                        long diasAtraso = ChronoUnit.DAYS.between(fechaEsperada, hoy);
                        System.out.println("\n⚠️  " + actual.prestamo);
                        System.out.println("   Días de atraso: " + diasAtraso);
                        hayAtrasados = true;
                    }
                }
                actual = actual.siguiente;
            }

            if (!hayAtrasados) {
                System.out.println("\n✅ No hay préstamos atrasados.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error al procesar fechas: " + e.getMessage());
        }
    }

    public void verPrestamosActivos() {
        boolean hayActivos = false;
        NodoDoble actual = cabeza;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              ⏳ PRÉSTAMOS ACTIVOS                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        while (actual != null) {
            if (!actual.prestamo.isDevuelto()) {
                System.out.println("\n" + actual.prestamo);
                hayActivos = true;
            }
            actual = actual.siguiente;
        }

        if (!hayActivos) {
            System.out.println("\n❌ No hay préstamos activos.");
        }
    }

    public void verPrestamosDevueltos() {
        boolean hayDevueltos = false;
        NodoDoble actual = cabeza;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              ✅ PRÉSTAMOS DEVUELTOS                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        while (actual != null) {
            if (actual.prestamo.isDevuelto()) {
                System.out.println("\n" + actual.prestamo);
                hayDevueltos = true;
            }
            actual = actual.siguiente;
        }

        if (!hayDevueltos) {
            System.out.println("\n❌ No hay préstamos devueltos.");
        }
    }

    // ESTADÍSTICAS Y REPORTES

    public void mostrarEstadisticas() {
        int total = 0;
        int activos = 0;
        int devueltos = 0;

        NodoDoble actual = cabeza;
        while (actual != null) {
            total++;
            if (actual.prestamo.isDevuelto()) {
                devueltos++;
            } else {
                activos++;
            }
            actual = actual.siguiente;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              📊 ESTADÍSTICAS DE PRÉSTAMOS                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n📚 Total de préstamos: " + total);
        System.out.println("⏳ Préstamos activos: " + activos);
        System.out.println("✅ Préstamos devueltos: " + devueltos);

        if (total > 0) {
            double porcentajeDevueltos = (devueltos * 100.0) / total;
            System.out.println("📈 Tasa de devolución: " + String.format("%.2f", porcentajeDevueltos) + "%");
        }
    }

    public void usuarioConMasPrestamos() {
        if (cabeza == null) {
            System.out.println("\n❌ No hay préstamos registrados.");
            return;
        }

        Map<String, Integer> contadorUsuarios = new HashMap<>();
        NodoDoble actual = cabeza;

        while (actual != null) {
            String idUsuario = actual.prestamo.getUsuario().getId();
            contadorUsuarios.put(idUsuario, contadorUsuarios.getOrDefault(idUsuario, 0) + 1);
            actual = actual.siguiente;
        }

        String usuarioTop = null;
        int maxPrestamos = 0;

        for (Map.Entry<String, Integer> entry : contadorUsuarios.entrySet()) {
            if (entry.getValue() > maxPrestamos) {
                maxPrestamos = entry.getValue();
                usuarioTop = entry.getKey();
            }
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              🏆 USUARIO CON MÁS PRÉSTAMOS                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n👤 Usuario ID: " + usuarioTop);
        System.out.println("📚 Total de préstamos: " + maxPrestamos);
    }

    public void libroMasPrestado() {
        if (cabeza == null) {
            System.out.println("\n❌ No hay préstamos registrados.");
            return;
        }

        Map<String, Integer> contadorLibros = new HashMap<>();
        Map<String, String> titulosLibros = new HashMap<>();
        NodoDoble actual = cabeza;

        while (actual != null) {
            String isbn = actual.prestamo.getLibro().isbn;
            String titulo = actual.prestamo.getLibro().titulo;
            contadorLibros.put(isbn, contadorLibros.getOrDefault(isbn, 0) + 1);
            titulosLibros.put(isbn, titulo);
            actual = actual.siguiente;
        }

        String libroTop = null;
        int maxPrestamos = 0;

        for (Map.Entry<String, Integer> entry : contadorLibros.entrySet()) {
            if (entry.getValue() > maxPrestamos) {
                maxPrestamos = entry.getValue();
                libroTop = entry.getKey();
            }
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              📖 LIBRO MÁS PRESTADO                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n📚 Título: " + titulosLibros.get(libroTop));
        System.out.println("📋 ISBN: " + libroTop);
        System.out.println("🔢 Total de préstamos: " + maxPrestamos);
    }

    // GESTIÓN AVANZADA

    public void renovarPrestamo(int idPrestamo, String nuevaFechaDevolucion) {
        NodoDoble nodo = buscarPorId(idPrestamo);

        if (nodo == null) {
            System.out.println("❌ Préstamo no encontrado.");
            return;
        }

        if (nodo.prestamo.isDevuelto()) {
            System.out.println("❌ No se puede renovar un préstamo ya devuelto.");
            return;
        }

        String fechaAnterior = nodo.prestamo.getFechaDevolucionEsperada();
        nodo.prestamo.setFechaDevolucionEsperada(nuevaFechaDevolucion);

        System.out.println("✅ Préstamo renovado exitosamente.");
        System.out.println("   Fecha anterior: " + fechaAnterior);
        System.out.println("   Nueva fecha: " + nuevaFechaDevolucion);
    }

    public void calcularMultas(String fechaActual) {
        boolean hayMultas = false;
        double multaPorDia = 2.0; // S/ 2.00 por día

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              💰 CÁLCULO DE MULTAS                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("Tarifa: S/ " + multaPorDia + " por día de atraso\n");

        try {
            LocalDate hoy = LocalDate.parse(fechaActual, FORMATO_FECHA);
            NodoDoble actual = cabeza;

            while (actual != null) {
                if (!actual.prestamo.isDevuelto()) {
                    LocalDate fechaEsperada = LocalDate.parse(
                            actual.prestamo.getFechaDevolucionEsperada(),
                            FORMATO_FECHA
                    );

                    if (hoy.isAfter(fechaEsperada)) {
                        long diasAtraso = ChronoUnit.DAYS.between(fechaEsperada, hoy);
                        double multa = diasAtraso * multaPorDia;

                        System.out.println("⚠️  Usuario: " + actual.prestamo.getUsuario().getNombre());
                        System.out.println("   Libro: " + actual.prestamo.getLibro().titulo);
                        System.out.println("   Días de atraso: " + diasAtraso);
                        System.out.println("   Multa: S/ " + String.format("%.2f", multa));
                        System.out.println();
                        hayMultas = true;
                    }
                }
                actual = actual.siguiente;
            }

            if (!hayMultas) {
                System.out.println("✅ No hay multas pendientes.");
            }
        } catch (Exception e) {
            System.out.println("❌ Error al calcular multas: " + e.getMessage());
        }
    }

    public void limpiarPrestamosDevueltos() {
        if (cabeza == null) {
            System.out.println("❌ No hay préstamos registrados.");
            return;
        }

        int eliminados = 0;
        NodoDoble actual = cabeza;

        while (actual != null) {
            NodoDoble siguiente = actual.siguiente;

            if (actual.prestamo.isDevuelto()) {
                // Lógica para eliminar el nodo 'actual'
                if (actual == cabeza) {
                    cabeza = cabeza.siguiente;
                    if (cabeza != null) {
                        cabeza.anterior = null;
                    } else {
                        cola = null;
                    }
                } else if (actual == cola) {
                    cola = cola.anterior;
                    if (cola != null) {
                        cola.siguiente = null;
                    }
                } else {
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                }
                eliminados++;
            }

            actual = siguiente;
        }

        System.out.println("✅ Se eliminaron " + eliminados + " préstamos devueltos del historial.");
    }

    public NodoDoble getCabeza() {
        return cabeza;
    }
}