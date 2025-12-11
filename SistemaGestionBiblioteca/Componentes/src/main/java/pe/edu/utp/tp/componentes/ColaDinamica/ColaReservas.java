package pe.edu.utp.tp.componentes.ColaDinamica;

import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Prestamo;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.GestionPrestamos;

public class ColaReservas {
    private NodoReserva frente;
    private int contador;

    public ColaReservas() {
        this.frente = null;
        this.contador = 0;
    }

    // ENQUEUE (inserción ordenada por prioridad)
    public void agregarReserva(Reserva r) {
        NodoReserva nuevo = new NodoReserva(r);

        if (frente == null || r.prioridad < frente.reserva.prioridad) {
            nuevo.siguiente = frente;
            frente = nuevo;
        } else {
            NodoReserva actual = frente;
            while (actual.siguiente != null && actual.siguiente.reserva.prioridad <= r.prioridad) {
                actual = actual.siguiente;
            }
            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }

        contador++;
        System.out.println("✅ Reserva #" + r.getIdReserva() + " ENQUEUE: " + r.usuario.getNombre() + " - Prioridad " + r.prioridad);
    }

    // DEQUEUE automático cuando el libro esté disponible
    public Reserva notificarLibroDisponible() {
        if (estaVacia()) {
            System.out.println("\n❌ La cola de reservas está vacía. No hay reservas para notificar."); // <-- Mensaje agregado
            return null;
        }

        // Buscar la primera reserva ACTIVA
        NodoReserva actual = frente;
        // La cola está ordenada por prioridad, se busca el primer nodo ACTIVO.
        while (actual != null && actual.reserva.getEstado() != Reserva.EstadoReserva.ACTIVA) {
            actual = actual.siguiente;
        }

        if (actual == null) {
            // Este caso se ejecuta si la cola no está vacía, pero ninguna reserva está en estado ACTIVA.
            System.out.println("\n❌ No se encontró ninguna reserva en estado 'ACTIVA' para notificar. Las reservas ya han sido procesadas o canceladas."); // <-- Mensaje agregado
            return null;
        }

        // Marcar como lista para recoger
        actual.reserva.setEstado(Reserva.EstadoReserva.LISTA_PARA_RECOGER);
        System.out.println("\n📬 NOTIFICACIÓN:");
        System.out.println("   Usuario: " + actual.reserva.usuario.getNombre());
        System.out.println("   Libro disponible: " + actual.reserva.libro.titulo);
        System.out.println("   Por favor, acérquese a recogerlo en 48 horas.");

        return actual.reserva;
    }

    // Recoger libro reservado (convierte reserva en préstamo)
    public boolean recogerLibroReservado(int idReserva, GestionPrestamos gestionPrestamos,
                                         String fechaPrestamo, String fechaDevolucion) {
        NodoReserva anterior = null;
        NodoReserva actual = frente;

        // Buscar la reserva
        while (actual != null) {
            if (actual.reserva.getIdReserva() == idReserva) {

                // Validar estado
                if (actual.reserva.getEstado() != Reserva.EstadoReserva.LISTA_PARA_RECOGER) {
                    System.out.println("❌ Esta reserva no está lista para recoger.");
                    System.out.println("   Estado actual: " + actual.reserva.getEstado().getDescripcion());
                    return false;
                }

                // Verificar que el libro esté disponible
                if (!actual.reserva.libro.isDisponible()) {
                    System.out.println("❌ El libro no está disponible en este momento.");
                    return false;
                }

                // Crear préstamo
                Prestamo prestamo = new Prestamo(
                        actual.reserva.libro,
                        actual.reserva.usuario,
                        fechaPrestamo,
                        fechaDevolucion
                );

                gestionPrestamos.prestar(prestamo);

                // Marcar reserva como recogida
                actual.reserva.setEstado(Reserva.EstadoReserva.RECOGIDA);

                // Eliminar de la cola
                if (anterior == null) {
                    frente = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                contador--;

                System.out.println("✅ Libro recogido exitosamente por " + actual.reserva.usuario.getNombre());
                System.out.println("   Se ha generado el préstamo automáticamente.");

                // Notificar al siguiente si hay más reservas para este libro
                notificarSiguienteEnCola(actual.reserva.libro);

                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }

        System.out.println("❌ Reserva no encontrada.");
        return false;
    }

    // Cancelar reserva
    public boolean cancelarReserva(int idReserva) {
        NodoReserva anterior = null;
        NodoReserva actual = frente;

        while (actual != null) {
            if (actual.reserva.getIdReserva() == idReserva) {

                // No se pueden cancelar reservas ya recogidas
                if (actual.reserva.getEstado() == Reserva.EstadoReserva.RECOGIDA) {
                    System.out.println("❌ No se puede cancelar una reserva ya recogida.");
                    return false;
                }

                // Marcar como cancelada
                actual.reserva.setEstado(Reserva.EstadoReserva.CANCELADA);

                System.out.println("✅ Reserva #" + idReserva + " cancelada exitosamente.");
                System.out.println("   Usuario: " + actual.reserva.usuario.getNombre());
                System.out.println("   Libro: " + actual.reserva.libro.titulo);

                // Eliminar de la cola
                if (anterior == null) {
                    frente = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                contador--;

                // Si estaba lista para recoger, notificar al siguiente
                if (actual.reserva.libro.isDisponible()) {
                    notificarSiguienteEnCola(actual.reserva.libro);
                }

                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }

        System.out.println("❌ Reserva no encontrada.");
        return false;
    }

    // Notificar al siguiente en la cola cuando un libro está disponible
    private void notificarSiguienteEnCola(pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro libro) {
        NodoReserva actual = frente;

        while (actual != null) {
            if (actual.reserva.libro.isbn.equals(libro.isbn) &&
                    actual.reserva.getEstado() == Reserva.EstadoReserva.ACTIVA) {

                actual.reserva.setEstado(Reserva.EstadoReserva.LISTA_PARA_RECOGER);
                System.out.println("\n📬 SIGUIENTE EN LA COLA:");
                System.out.println("   Usuario: " + actual.reserva.usuario.getNombre());
                System.out.println("   Libro disponible: " + libro.titulo);
                System.out.println("   Por favor, acérquese a recogerlo en 48 horas.");
                return;
            }
            actual = actual.siguiente;
        }
    }

    // Buscar reserva por ID
    public Reserva buscarReserva(int idReserva) {
        NodoReserva actual = frente;
        while (actual != null) {
            if (actual.reserva.getIdReserva() == idReserva) {
                return actual.reserva;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    // Ver mis reservas (por usuario)
    public void verMisReservas(String idUsuario) {
        boolean encontrado = false;
        NodoReserva actual = frente;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              MIS RESERVAS ACTIVAS                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        while (actual != null) {
            if (actual.reserva.usuario.getId().equals(idUsuario) &&
                    actual.reserva.getEstado() != Reserva.EstadoReserva.CANCELADA &&
                    actual.reserva.getEstado() != Reserva.EstadoReserva.RECOGIDA) {

                System.out.println("\n" + actual.reserva);
                encontrado = true;
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("\n❌ No tienes reservas activas.");
        }
    }

    // Mostrar todas las reservas
    public void mostrarReservas() {
        if (estaVacia()) {
            System.out.println("\n❌ No hay reservas en la cola.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          RESERVAS EN COLA (por prioridad)                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        NodoReserva actual = frente;
        int posicion = 1;

        while (actual != null) {
            if (actual.reserva.getEstado() != Reserva.EstadoReserva.RECOGIDA) {
                System.out.println("\n" + posicion + ". " + actual.reserva);
            }
            actual = actual.siguiente;
            posicion++;
        }
    }

    // Mostrar solo las listas para recoger
    public void mostrarListasParaRecoger() {
        boolean hayListas = false;
        NodoReserva actual = frente;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          LIBROS LISTOS PARA RECOGER                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        while (actual != null) {
            if (actual.reserva.getEstado() == Reserva.EstadoReserva.LISTA_PARA_RECOGER) {
                System.out.println("\n📬 " + actual.reserva);
                hayListas = true;
            }
            actual = actual.siguiente;
        }

        if (!hayListas) {
            System.out.println("\n❌ No hay libros listos para recoger.");
        }
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int contar() {
        return contador;
    }

    public void limpiar() {
        frente = null;
        contador = 0;
        System.out.println("✅ Todas las reservas han sido procesadas. Cola vacía.");
    }
}