package pe.edu.utp.tp.componentes.Exportacion;

import pe.edu.utp.tp.componentes.ABB.IndicePorTitulo;
import pe.edu.utp.tp.componentes.ArbolAVL.GestionAutoresAVL;
import pe.edu.utp.tp.componentes.ColaDinamica.ColaReservas;
import pe.edu.utp.tp.componentes.ColaDinamica.NodoReserva;
import pe.edu.utp.tp.componentes.ColaDinamica.Reserva;
import pe.edu.utp.tp.componentes.ListaCircular.GestionUsuarios;
import pe.edu.utp.tp.componentes.ListaCircular.NodoCircular;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.GestionPrestamos;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.NodoDoble;
import pe.edu.utp.tp.componentes.ListaEnlazadaSimple.CatalogoLibros;
import pe.edu.utp.tp.componentes.ListaEnlazadaSimple.NodoSimple;
import pe.edu.utp.tp.componentes.PilaDinamica.PilaActividades;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Sistema de Exportación Completo para la Biblioteca
 * Permite exportar todos los datos del sistema en múltiples formatos
 */
public class GestorExportacion {

    private static final DateTimeFormatter FORMATO_TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    private static final String SEPARADOR_CSV = ",";
    private static final String SEPARADOR_TXT = " | ";

    // ═══════════════════════════════════════════════════════════════════════════
    // EXPORTACIÓN DE CATÁLOGO DE LIBROS
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Exporta el catálogo completo de libros en formato CSV
     */
    public static boolean exportarCatalogoCSV(CatalogoLibros catalogo, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "catalogo_libros_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".csv";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            // Encabezado CSV
            writer.println("ISBN,Titulo,Autor,AnioPublicacion,Disponible");

            // Recorrer catálogo
            NodoSimple actual = catalogo.getCabeza();
            int contador = 0;

            while (actual != null) {
                Libro libro = actual.getLibro();
                writer.println(
                        escaparCSV(libro.isbn) + SEPARADOR_CSV +
                                escaparCSV(libro.titulo) + SEPARADOR_CSV +
                                escaparCSV(libro.autor) + SEPARADOR_CSV +
                                libro.anioPublicacion + SEPARADOR_CSV +
                                (libro.isDisponible() ? "SI" : "NO")
                );
                contador++;
                actual = actual.getSiguiente();
            }

            System.out.println("\n✅ Catálogo exportado exitosamente");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            System.out.println("   📊 Total de libros: " + contador);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error al exportar catálogo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exporta el catálogo en formato TXT legible
     */
    public static boolean exportarCatalogoTXT(CatalogoLibros catalogo, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "catalogo_libros_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".txt";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            escribirEncabezado(writer, "CATÁLOGO COMPLETO DE LIBROS");

            NodoSimple actual = catalogo.getCabeza();
            int contador = 1;

            writer.println("FORMATO: ISBN | Título | Autor | Año | Estado");
            writer.println("─".repeat(80));

            while (actual != null) {
                Libro libro = actual.getLibro();
                String estado = libro.isDisponible() ? "✅ Disponible" : "❌ Prestado";

                writer.println(contador + ". " +
                        libro.isbn + SEPARADOR_TXT +
                        libro.titulo + SEPARADOR_TXT +
                        libro.autor + SEPARADOR_TXT +
                        libro.anioPublicacion + SEPARADOR_TXT +
                        estado
                );

                contador++;
                actual = actual.getSiguiente();
            }

            writer.println("\n" + "─".repeat(80));
            writer.println("📊 TOTAL DE LIBROS: " + (contador - 1));
            escribirPiePagina(writer);

            System.out.println("\n✅ Catálogo exportado en formato texto");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error al exportar: " + e.getMessage());
            return false;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXPORTACIÓN DE USUARIOS
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Exporta la lista completa de usuarios en CSV
     */
    public static boolean exportarUsuariosCSV(GestionUsuarios gestionUsuarios, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "usuarios_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".csv";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println("ID,Nombre,Email");

            NodoCircular cabeza = gestionUsuarios.getCabeza();
            if (cabeza == null) {
                System.out.println("⚠️ No hay usuarios para exportar");
                return false;
            }

            NodoCircular actual = cabeza;
            int contador = 0;

            do {
                writer.println(
                        escaparCSV(actual.getUsuario().getId()) + SEPARADOR_CSV +
                                escaparCSV(actual.getUsuario().getNombre()) + SEPARADOR_CSV +
                                escaparCSV(actual.getUsuario().getEmail())
                );
                contador++;
                actual = actual.siguiente;
            } while (actual != cabeza);

            System.out.println("\n✅ Usuarios exportados exitosamente");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            System.out.println("   👥 Total de usuarios: " + contador);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error al exportar usuarios: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exporta usuarios en formato TXT
     */
    public static boolean exportarUsuariosTXT(GestionUsuarios gestionUsuarios, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "usuarios_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".txt";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            escribirEncabezado(writer, "LISTADO DE USUARIOS REGISTRADOS");

            NodoCircular cabeza = gestionUsuarios.getCabeza();
            if (cabeza == null) {
                writer.println("⚠️ No hay usuarios registrados");
                return false;
            }

            NodoCircular actual = cabeza;
            int contador = 1;

            writer.println("FORMATO: ID | Nombre Completo | Email");
            writer.println("─".repeat(80));

            do {
                writer.println(contador + ". " +
                        actual.getUsuario().getId() + SEPARADOR_TXT +
                        actual.getUsuario().getNombre() + SEPARADOR_TXT +
                        actual.getUsuario().getEmail()
                );
                contador++;
                actual = actual.siguiente;
            } while (actual != cabeza);

            writer.println("\n" + "─".repeat(80));
            writer.println("👥 TOTAL DE USUARIOS: " + (contador - 1));
            escribirPiePagina(writer);

            System.out.println("\n✅ Usuarios exportados");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error: " + e.getMessage());
            return false;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXPORTACIÓN DE PRÉSTAMOS Y CIRCULACIÓN
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Exporta el historial completo de préstamos en CSV
     */
    public static boolean exportarPrestamosCSV(GestionPrestamos gestionPrestamos, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "prestamos_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".csv";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println("IDPrestamo,ISBN,TituloLibro,IDUsuario,NombreUsuario," +
                    "FechaPrestamo,FechaDevolucionEsperada,FechaDevolucionReal,Estado");

            NodoDoble actual = gestionPrestamos.getCabeza();
            int contador = 0;

            while (actual != null) {
                writer.println(
                        actual.prestamo.getIdPrestamo() + SEPARADOR_CSV +
                                escaparCSV(actual.prestamo.getLibro().isbn) + SEPARADOR_CSV +
                                escaparCSV(actual.prestamo.getLibro().titulo) + SEPARADOR_CSV +
                                escaparCSV(actual.prestamo.getUsuario().getId()) + SEPARADOR_CSV +
                                escaparCSV(actual.prestamo.getUsuario().getNombre()) + SEPARADOR_CSV +
                                actual.prestamo.getFechaPrestamo() + SEPARADOR_CSV +
                                actual.prestamo.getFechaDevolucionEsperada() + SEPARADOR_CSV +
                                (actual.prestamo.getFechaDevolucionReal() != null ?
                                        actual.prestamo.getFechaDevolucionReal() : "N/A") + SEPARADOR_CSV +
                                (actual.prestamo.isDevuelto() ? "DEVUELTO" : "ACTIVO")
                );
                contador++;
                actual = actual.siguiente;
            }

            System.out.println("\n✅ Préstamos exportados exitosamente");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            System.out.println("   📚 Total de préstamos: " + contador);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error al exportar préstamos: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exporta solo préstamos activos (circulación actual)
     */
    public static boolean exportarCirculacionActualCSV(GestionPrestamos gestionPrestamos, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "circulacion_actual_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".csv";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println("IDPrestamo,ISBN,Titulo,Usuario,FechaPrestamo,FechaDevolucionEsperada");

            NodoDoble actual = gestionPrestamos.getCabeza();
            int contador = 0;

            while (actual != null) {
                if (!actual.prestamo.isDevuelto()) {
                    writer.println(
                            actual.prestamo.getIdPrestamo() + SEPARADOR_CSV +
                                    escaparCSV(actual.prestamo.getLibro().isbn) + SEPARADOR_CSV +
                                    escaparCSV(actual.prestamo.getLibro().titulo) + SEPARADOR_CSV +
                                    escaparCSV(actual.prestamo.getUsuario().getNombre()) + SEPARADOR_CSV +
                                    actual.prestamo.getFechaPrestamo() + SEPARADOR_CSV +
                                    actual.prestamo.getFechaDevolucionEsperada()
                    );
                    contador++;
                }
                actual = actual.siguiente;
            }

            System.out.println("\n✅ Circulación actual exportada");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            System.out.println("   📚 Préstamos activos: " + contador);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exporta préstamos en formato TXT con estadísticas
     */
    public static boolean exportarPrestamosTXT(GestionPrestamos gestionPrestamos, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "prestamos_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".txt";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            escribirEncabezado(writer, "REGISTRO COMPLETO DE PRÉSTAMOS");

            NodoDoble actual = gestionPrestamos.getCabeza();
            int totalPrestamos = 0;
            int prestamosActivos = 0;
            int prestamosDevueltos = 0;

            writer.println("PRÉSTAMOS ACTIVOS");
            writer.println("═".repeat(80));

            // Primera pasada: activos
            actual = gestionPrestamos.getCabeza();
            while (actual != null) {
                if (!actual.prestamo.isDevuelto()) {
                    writer.println("\n[ID: " + actual.prestamo.getIdPrestamo() + "]");
                    writer.println("  📖 Libro: " + actual.prestamo.getLibro().titulo);
                    writer.println("  👤 Usuario: " + actual.prestamo.getUsuario().getNombre());
                    writer.println("  📅 Préstamo: " + actual.prestamo.getFechaPrestamo());
                    writer.println("  ⏰ Devolución: " + actual.prestamo.getFechaDevolucionEsperada());
                    prestamosActivos++;
                }
                actual = actual.siguiente;
            }

            writer.println("\n\nPRÉSTAMOS DEVUELTOS");
            writer.println("═".repeat(80));

            // Segunda pasada: devueltos
            actual = gestionPrestamos.getCabeza();
            while (actual != null) {
                if (actual.prestamo.isDevuelto()) {
                    writer.println("\n[ID: " + actual.prestamo.getIdPrestamo() + "] ✅");
                    writer.println("  📖 Libro: " + actual.prestamo.getLibro().titulo);
                    writer.println("  👤 Usuario: " + actual.prestamo.getUsuario().getNombre());
                    writer.println("  📅 Préstamo: " + actual.prestamo.getFechaPrestamo());
                    writer.println("  ✅ Devuelto: " + actual.prestamo.getFechaDevolucionReal());
                    prestamosDevueltos++;
                }
                actual = actual.siguiente;
            }

            totalPrestamos = prestamosActivos + prestamosDevueltos;

            writer.println("\n\n" + "═".repeat(80));
            writer.println("ESTADÍSTICAS");
            writer.println("═".repeat(80));
            writer.println("📊 Total de préstamos: " + totalPrestamos);
            writer.println("⏳ Préstamos activos: " + prestamosActivos);
            writer.println("✅ Préstamos devueltos: " + prestamosDevueltos);
            if (totalPrestamos > 0) {
                double tasa = (prestamosDevueltos * 100.0) / totalPrestamos;
                writer.println("📈 Tasa de devolución: " + String.format("%.2f%%", tasa));
            }

            escribirPiePagina(writer);

            System.out.println("\n✅ Reporte de préstamos exportado");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error: " + e.getMessage());
            return false;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXPORTACIÓN DE RESERVAS
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Exporta las reservas activas
     */
    public static boolean exportarReservasCSV(ColaReservas colaReservas, String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "reservas_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".csv";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println("IDReserva,ISBN,TituloLibro,IDUsuario,NombreUsuario," +
                    "Prioridad,FechaReserva,Estado");

            // Acceder mediante reflexión o método público (aquí asumimos acceso a frente)
            // NOTA: Podrías necesitar agregar un método público en ColaReservas para acceder

            System.out.println("\n⚠️ Para exportar reservas, necesitas agregar un método público");
            System.out.println("   en ColaReservas que permita acceder al frente de la cola");
            return false;

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            return false;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // EXPORTACIÓN DE INVENTARIO COMPLETO
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Exporta un reporte completo de inventario con estadísticas
     */
    public static boolean exportarInventarioCompleto(
            CatalogoLibros catalogo,
            GestionPrestamos gestionPrestamos,
            String nombreArchivo) {

        if (nombreArchivo == null || nombreArchivo.isEmpty()) {
            nombreArchivo = "inventario_completo_" + FORMATO_TIMESTAMP.format(LocalDateTime.now()) + ".txt";
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            escribirEncabezado(writer, "INVENTARIO COMPLETO DE LA BIBLIOTECA");

            // Sección 1: Resumen general
            writer.println("\n📊 RESUMEN GENERAL");
            writer.println("═".repeat(80));

            int totalLibros = catalogo.contarLibros();
            int librosDisponibles = 0;
            int librosPrestados = 0;

            NodoSimple actual = catalogo.getCabeza();
            while (actual != null) {
                if (actual.getLibro().isDisponible()) {
                    librosDisponibles++;
                } else {
                    librosPrestados++;
                }
                actual = actual.getSiguiente();
            }

            writer.println("📚 Total de títulos en catálogo: " + totalLibros);
            writer.println("✅ Libros disponibles: " + librosDisponibles);
            writer.println("❌ Libros en préstamo: " + librosPrestados);
            if (totalLibros > 0) {
                double tasaDisponibilidad = (librosDisponibles * 100.0) / totalLibros;
                writer.println("📈 Tasa de disponibilidad: " + String.format("%.2f%%", tasaDisponibilidad));
            }

            // Sección 2: Detalle por libro
            writer.println("\n\n📖 DETALLE POR LIBRO");
            writer.println("═".repeat(80));
            writer.println("ISBN | Título | Autor | Año | Estado");
            writer.println("─".repeat(80));

            actual = catalogo.getCabeza();
            int contador = 1;

            while (actual != null) {
                Libro libro = actual.getLibro();
                String estado = libro.isDisponible() ? "✅ DISPONIBLE" : "❌ PRESTADO";

                writer.println(contador + ". " +
                        libro.isbn + SEPARADOR_TXT +
                        libro.titulo + SEPARADOR_TXT +
                        libro.autor + SEPARADOR_TXT +
                        libro.anioPublicacion + SEPARADOR_TXT +
                        estado
                );

                contador++;
                actual = actual.getSiguiente();
            }

            escribirPiePagina(writer);

            System.out.println("\n✅ Inventario completo exportado");
            System.out.println("   📁 Archivo: " + nombreArchivo);
            System.out.println("   📊 Total de libros: " + totalLibros);
            return true;

        } catch (IOException e) {
            System.out.println("❌ Error al exportar inventario: " + e.getMessage());
            return false;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // MÉTODOS AUXILIARES
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Escapa caracteres especiales en CSV
     */
    private static String escaparCSV(String texto) {
        if (texto == null) return "";

        // Si contiene coma, comillas o salto de línea, encerrar entre comillas
        if (texto.contains(",") || texto.contains("\"") || texto.contains("\n")) {
            // Duplicar comillas internas
            texto = texto.replace("\"", "\"\"");
            return "\"" + texto + "\"";
        }
        return texto;
    }

    /**
     * Escribe un encabezado formateado
     */
    private static void escribirEncabezado(PrintWriter writer, String titulo) {
        writer.println("═".repeat(80));
        writer.println("  " + titulo);
        writer.println("═".repeat(80));
        writer.println("  Fecha de exportación: " +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        writer.println("  Sistema de Gestión de Biblioteca");
        writer.println("═".repeat(80));
    }

    /**
     * Escribe pie de página
     */
    private static void escribirPiePagina(PrintWriter writer) {
        writer.println("\n" + "═".repeat(80));
        writer.println("  Fin del reporte - Generado automáticamente");
        writer.println("  " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        writer.println("═".repeat(80));
    }
}