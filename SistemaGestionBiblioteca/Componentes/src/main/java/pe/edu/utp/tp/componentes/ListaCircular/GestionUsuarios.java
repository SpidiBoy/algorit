package pe.edu.utp.tp.componentes.ListaCircular;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class GestionUsuarios {
    private NodoCircular cabeza;
    private int tamaño;

    public GestionUsuarios() {
        this.cabeza = null;
        this.tamaño = 0;
    }

    // OPERACIONES BÁSICAS
    public void registrarUsuario(Usuario u) {
        if (buscarPorId(u.getId()) != null) {
            System.out.println("❌ Error: Ya existe un usuario con ID " + u.getId());
            return;
        }

        NodoCircular nuevo = new NodoCircular(u);
        if (cabeza == null) {
            cabeza = nuevo;
            nuevo.siguiente = cabeza;
        } else {
            NodoCircular actual = cabeza;
            while (actual.siguiente != cabeza) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
            nuevo.siguiente = cabeza;
        }
        tamaño++;
        System.out.println("✅ Usuario registrado: " + u.getNombre() + " (Total: " + tamaño + ")");
    }

    public void recorrido() {
        if (cabeza == null) {
            System.out.println("\n❌ No hay usuarios registrados.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              LISTA DE USUARIOS REGISTRADOS                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        NodoCircular actual = cabeza;
        int contador = 1;

        do {
            System.out.println("\n" + contador + ". " + actual.usuario);
            actual = actual.siguiente;
            contador++;
        } while (actual != cabeza);

        System.out.println("\n📊 Total: " + tamaño + " usuarios");
    }

    public void recorridoCircularNVueltas(int vueltas) {
        if (cabeza == null) {
            System.out.println("\n❌ No hay usuarios registrados.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         RECORRIDO CIRCULAR (" + vueltas + " VUELTAS)                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        NodoCircular actual = cabeza;
        int totalNodos = vueltas * tamaño;

        for (int i = 1; i <= totalNodos; i++) {
            System.out.println(i + ". " + actual.usuario.getNombre() +
                    " (ID: " + actual.usuario.getId() + ")");
            actual = actual.siguiente;

            // Indicar cuando completa una vuelta
            if (i % tamaño == 0 && i != totalNodos) {
                System.out.println("\n--- Vuelta " + (i / tamaño) + " completada ---\n");
            }
        }

        System.out.println("\n✅ Completadas " + vueltas + " vueltas");
    }

    public boolean eliminarPorId(String id) {
        if (cabeza == null) {
            System.out.println("❌ Lista vacía.");
            return false;
        }

        if (cabeza.usuario.getId().equals(id)) {
            if (cabeza.siguiente == cabeza) {
                cabeza = null;
            } else {
                NodoCircular actual = cabeza;
                while (actual.siguiente != cabeza) {
                    actual = actual.siguiente;
                }
                actual.siguiente = cabeza.siguiente;
                cabeza = cabeza.siguiente;
            }
            tamaño--;
            System.out.println("✅ Usuario eliminado.");
            return true;
        }

        NodoCircular actual = cabeza;
        do {
            if (actual.siguiente.usuario.getId().equals(id)) {
                actual.siguiente = actual.siguiente.siguiente;
                tamaño--;
                System.out.println("✅ Usuario eliminado.");
                return true;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);

        System.out.println("❌ Usuario no encontrado.");
        return false;
    }

    // BÚSQUEDAS Y CONSULTAS

    public Usuario buscarPorId(String id) {
        if (cabeza == null) return null;

        NodoCircular actual = cabeza;
        do {
            if (actual.usuario.getId().equalsIgnoreCase(id)) {
                return actual.usuario;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);
        return null;
    }

    public void buscarPorNombre(String nombre) {
        if (cabeza == null) {
            System.out.println("\n❌ No hay usuarios registrados.");
            return;
        }

        boolean encontrado = false;
        NodoCircular actual = cabeza;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         RESULTADOS DE BÚSQUEDA: " + nombre + "                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        do {
            if (actual.usuario.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                System.out.println("\n🔎 " + actual.usuario);
                encontrado = true;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);

        if (!encontrado) {
            System.out.println("\n❌ No se encontraron usuarios con ese nombre.");
        }
    }

    public void buscarPorEmail(String email) {
        if (cabeza == null) {
            System.out.println("\n❌ No hay usuarios registrados.");
            return;
        }

        NodoCircular actual = cabeza;

        do {
            if (actual.usuario.getEmail().equalsIgnoreCase(email)) {
                System.out.println("\n🔎 USUARIO ENCONTRADO:");
                System.out.println("╔════════════════════════════════════════════════════════════╗");
                System.out.println("  " + actual.usuario);
                System.out.println("╚════════════════════════════════════════════════════════════╝");
                return;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);

        System.out.println("❌ No se encontró ningún usuario con ese email.");
    }

    // OPERACIONES AVANZADAS

    public void modificarUsuario(String id, String nuevoNombre, String nuevoEmail) {
        Usuario usuario = buscarPorId(id);

        if (usuario == null) {
            System.out.println("❌ Usuario no encontrado.");
            return;
        }

        // Crear nuevo usuario con los datos actualizados
        NodoCircular actual = cabeza;
        do {
            if (actual.usuario.getId().equals(id)) {
                actual.usuario = new Usuario(id, nuevoNombre, nuevoEmail);
                System.out.println("✅ Usuario actualizado exitosamente.");
                System.out.println("   Nuevos datos: " + actual.usuario);
                return;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);
    }

    public void mostrarEstadisticas() {
        if (cabeza == null) {
            System.out.println("\n❌ No hay usuarios registrados.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              📊 ESTADÍSTICAS DE USUARIOS                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n👥 Total de usuarios registrados: " + tamaño);
        System.out.println("🔗 Estructura: Lista Circular Enlazada Simple");
        System.out.println("♾️  Característica: Última posición apunta al inicio");
        System.out.println("⚡ Complejidad de búsqueda: O(n)");
        System.out.println("➕ Complejidad de inserción: O(n)");
        System.out.println("❌ Complejidad de eliminación: O(n)");

        if (tamaño > 0) {
            System.out.println("\n📋 Primero en la lista: " + cabeza.usuario.getNombre());

            // Encontrar el último
            NodoCircular ultimo = cabeza;
            while (ultimo.siguiente != cabeza) {
                ultimo = ultimo.siguiente;
            }
            System.out.println("📋 Último en la lista: " + ultimo.usuario.getNombre());
        }
    }

    public void sorteoAleatorio() {
        if (cabeza == null) {
            System.out.println("\n❌ No hay usuarios registrados.");
            return;
        }

        if (tamaño == 1) {
            System.out.println("\n🎉 GANADOR DEL SORTEO: " + cabeza.usuario.getNombre());
            return;
        }

        Random random = new Random();
        int posicionGanador = random.nextInt(tamaño);

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              🎲 SORTEO ALEATORIO                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n🎰 Realizando sorteo entre " + tamaño + " usuarios...");
        System.out.println("🎲 Número ganador: " + (posicionGanador + 1));

        NodoCircular actual = cabeza;
        for (int i = 0; i < posicionGanador; i++) {
            actual = actual.siguiente;
        }

        System.out.println("\n🎉 ¡FELICITACIONES! El ganador es:");
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("  " + actual.usuario);
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    public void insertarEnPosicion(Usuario u, int posicion) {
        if (buscarPorId(u.getId()) != null) {
            System.out.println("❌ Ya existe un usuario con ese ID.");
            return;
        }

        if (posicion < 0) {
            System.out.println("❌ Posición inválida.");
            return;
        }

        NodoCircular nuevo = new NodoCircular(u);

        // Insertar al inicio
        if (posicion == 0 || cabeza == null) {
            if (cabeza == null) {
                cabeza = nuevo;
                nuevo.siguiente = cabeza;
            } else {
                NodoCircular ultimo = cabeza;
                while (ultimo.siguiente != cabeza) {
                    ultimo = ultimo.siguiente;
                }
                nuevo.siguiente = cabeza;
                ultimo.siguiente = nuevo;
                cabeza = nuevo;
            }
            tamaño++;
            System.out.println("✅ Usuario insertado en posición " + posicion);
            return;
        }

        // Insertar en posición intermedia o final
        NodoCircular actual = cabeza;
        for (int i = 0; i < posicion - 1 && actual.siguiente != cabeza; i++) {
            actual = actual.siguiente;
        }

        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
        tamaño++;
        System.out.println("✅ Usuario insertado en posición " + posicion);
    }

    /* ***************************************************************
     * LAS OPERACIONES DE EXPORTACIÓN HAN SIDO ELIMINADAS (exportarLista)
     * *************************************************************** */


    // VALIDACIONES Y VISUALIZACIÓN

    public void verificarCircularidad() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         🧪 VERIFICACIÓN DE CIRCULARIDAD                    ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        if (cabeza == null) {
            System.out.println("\n❌ La lista está vacía.");
            return;
        }

        NodoCircular actual = cabeza;
        int contador = 0;

        do {
            contador++;
            actual = actual.siguiente;

            if (contador > tamaño + 1) {
                System.out.println("\n❌ ERROR: La lista NO es circular correctamente.");
                System.out.println("   Se detectó un bucle infinito.");
                return;
            }
        } while (actual != cabeza);

        System.out.println("\n✅ La lista ES correctamente circular.");
        System.out.println("   Se recorrieron " + contador + " nodos.");
        System.out.println("   El último nodo apunta correctamente a la cabeza.");
        System.out.println("   Cabeza: " + cabeza.usuario.getNombre());
    }

    public void visualizarEstructura() {
        if (cabeza == null) {
            System.out.println("\n❌ La lista está vacía.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         🔗 VISUALIZACIÓN DE ESTRUCTURA CIRCULAR            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        NodoCircular actual = cabeza;
        int posicion = 0;

        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  ⭐ CABEZA (inicio del ciclo)           │");
        System.out.println("└─────────────────────────────────────────┘");
        System.out.println("           ↓");

        do {
            System.out.println("    [" + posicion + "] " + actual.usuario.getNombre() +
                    " (ID: " + actual.usuario.getId() + ")");
            System.out.println("           ↓");
            actual = actual.siguiente;
            posicion++;
        } while (actual != cabeza);

        System.out.println("    ↻ REGRESA A LA CABEZA (circular)");
        System.out.println("\n✅ Estructura circular verificada");
    }


    // NUEVAS OPERACIONES APLICADAS

    public void rotarLista() {
        if (cabeza == null) {
            System.out.println("❌ No hay usuarios registrados para rotar.");
            return;
        }

        String nombreAnteriorCabeza = cabeza.usuario.getNombre();
        cabeza = cabeza.siguiente;

        System.out.println("\n🔄 Lista rotada exitosamente.");
        System.out.println("   El usuario '" + nombreAnteriorCabeza + "' ha pasado a la última posición lógica.");
        System.out.println("   Nueva cabeza: " + cabeza.usuario.getNombre());
    }

    public boolean eliminarUltimo() {
        if (cabeza == null) {
            System.out.println("❌ Lista vacía, no se puede eliminar.");
            return false;
        }

        if (tamaño == 1) {
            String nombreEliminado = cabeza.usuario.getNombre();
            cabeza = null;
            tamaño--;
            System.out.println("✅ Último usuario ('" + nombreEliminado + "') eliminado. La lista está ahora vacía.");
            return true;
        }

        NodoCircular actual = cabeza;
        // Buscar el penúltimo nodo
        while (actual.siguiente.siguiente != cabeza) {
            actual = actual.siguiente;
        }

        String nombreEliminado = actual.siguiente.usuario.getNombre();
        actual.siguiente = cabeza; // El penúltimo apunta a la cabeza
        tamaño--;
        System.out.println("✅ Último usuario ('" + nombreEliminado + "') eliminado. Nuevo tamaño: " + tamaño);
        return true;
    }

    public int contarPorDominioEmail(String dominio) {
        if (cabeza == null) {
            System.out.println("\n❌ No hay usuarios registrados.");
            return 0;
        }

        int contador = 0;
        NodoCircular actual = cabeza;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          COUNT USUARIOS POR DOMINIO: @" + dominio + "                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        do {
            if (actual.usuario.getEmail().toLowerCase().endsWith("@" + dominio.toLowerCase())) {
                System.out.println("   - " + actual.usuario.getNombre());
                contador++;
            }
            actual = actual.siguiente;
        } while (actual != cabeza);

        if (contador > 0) {
            System.out.println("\n📊 Total de usuarios con el dominio @" + dominio + ": " + contador);
        } else {
            System.out.println("\n❌ No se encontraron usuarios con el dominio @" + dominio + ".");
        }
        return contador;
    }


    public int getTamaño() {
        return tamaño;
    }

    public NodoCircular getCabeza() {
        return cabeza;
    }
}