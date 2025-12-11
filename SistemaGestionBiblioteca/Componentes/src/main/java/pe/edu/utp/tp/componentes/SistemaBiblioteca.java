package pe.edu.utp.tp.componentes;
import pe.edu.utp.tp.componentes.ABB.IndicePorTitulo;
import pe.edu.utp.tp.componentes.ArbolAVL.GestionAutoresAVL;
import pe.edu.utp.tp.componentes.ArregloUnidimensional.ArregloLibros;
import pe.edu.utp.tp.componentes.ArreglosBidimensionales.MatrizSimetrica;
import pe.edu.utp.tp.componentes.ArreglosBidimensionales.MatrizTriangularInferior;
import pe.edu.utp.tp.componentes.ArreglosBidimensionales.MatrizTriangularSuperior;
import pe.edu.utp.tp.componentes.ArreglosBidimensionales.MatrizTridiagonal;
import pe.edu.utp.tp.componentes.ColaDinamica.ColaReservas;
import pe.edu.utp.tp.componentes.ListaCircular.GestionUsuarios;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.NodoDoble;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Prestamo;
import pe.edu.utp.tp.componentes.ColaDinamica.Reserva;
import pe.edu.utp.tp.componentes.ListaCircular.Usuario;
import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.GestionPrestamos;
import pe.edu.utp.tp.componentes.ListaEnlazadaSimple.CatalogoLibros;
import pe.edu.utp.tp.componentes.PilaDinamica.Actividad;
import pe.edu.utp.tp.componentes.PilaDinamica.PilaActividades;
import pe.edu.utp.tp.componentes.Exportacion.GestorExportacion;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SistemaBiblioteca {
    private static Scanner scanner;
    private static final String MENU_PRINCIPAL= """
            -------------------------------------------------
            SISTEMA DE GESTIÓN DE BIBLIOTECA - COMPLETO
            -------------------------------------------------
            ESTRUCTURAS ESTÁTICAS
            1. 📊 Arreglos Unidimensionales
            2. 🔢 Matrices (Triangular, Tridiagonal, Simétrica)
            
            -------------------------------------------------
            ESTRUCTURAS DINÁMICAS LINEALES
             3. 🔗 Lista Enlazada Simple (TAD)
             4. ⬌  Lista Doblemente Enlazada (TAD)
             5. 🔄 Lista Circular (TAD)
             6. 📚 Pila Dinámica - LIFO (TAD)
             7. 🎫 Cola con Prioridad - FIFO (TAD)
            
            -------------------------------------------------
             ESTRUCTURAS DINÁMICAS NO LINEALES
             8. 🌲 Árbol Binario de Búsqueda - ABB (TAD)
             9. ⚖️  Árbol AVL - Balanceado (TAD)
            
            -------------------------------------------------
             10. 📤 Sistema de Exportación de Datos
            -------------------------------------------------
             0. ❌ Salir del sistema
            """;

    // Instancias globales de estructuras
    private static ArregloLibros arregloLibros = new ArregloLibros(10);
    private static CatalogoLibros catalogoLibros = new CatalogoLibros();
    private static GestionPrestamos gestionPrestamos = new GestionPrestamos();
    private static GestionUsuarios gestionUsuarios = new GestionUsuarios();
    private static PilaActividades pilaActividades = new PilaActividades();
    private static ColaReservas colaReservas = new ColaReservas();
    private static IndicePorTitulo indiceABB = new IndicePorTitulo();
    private static GestionAutoresAVL autoresAVL = new GestionAutoresAVL();

    // Datos de demostración
    private static Usuario ana = new Usuario("A100", "Ana García", "ana@lib.com");
    private static Usuario ben = new Usuario("B200", "Ben López", "ben@lib.com");
    private static Usuario carl = new Usuario("C300", "Carl Pérez", "carl@lib.com");
    private static Libro libroAgotado = new Libro("104", "Ficciones", "Jorge Luis Borges", 1944);
    public SistemaBiblioteca(){
        scanner = new Scanner(System.in);
        inicializarDatos();

    }


    private static void inicializarDatos() {
        System.out.println("🔄 Inicializando datos del sistema...\n");

        // Libros para arreglo estático
        arregloLibros.insertar(new Libro("001", "Don Quijote", "Cervantes", 1605));
        arregloLibros.insertar(new Libro("002", "Cien Años de Soledad", "García Márquez", 1967));
        arregloLibros.insertar(new Libro("003", "La Odisea", "Homero", -800));

        // Libros para lista simple
        catalogoLibros.insertar(new Libro("101", "Rayuela", "Cortázar", 1963));
        catalogoLibros.insertar(new Libro("102", "El Aleph", "Borges", 1949));
        catalogoLibros.insertar(new Libro("103", "Pedro Páramo", "Rulfo", 1955));
        catalogoLibros.insertar(libroAgotado);

        // Usuarios
        gestionUsuarios.registrarUsuario(ana);
        gestionUsuarios.registrarUsuario(ben);
        gestionUsuarios.registrarUsuario(carl);

        // Libros para ABB
        indiceABB.insertar(new Libro("201", "Ficciones", "Borges", 1944));
        indiceABB.insertar(new Libro("202", "Crónica de una muerte anunciada", "García Márquez", 1981));
        indiceABB.insertar(new Libro("203", "El túnel", "Sábato", 1948));

        // Autores para AVL
        autoresAVL.insertar("García Márquez");
        autoresAVL.insertar("Borges");
        autoresAVL.insertar("Cortázar");

        System.out.println("✅ Datos inicializados correctamente.\n");
    }




    public static void mostrarMenuPrincipal() {
        int opcion;

        System.out.println(MENU_PRINCIPAL); // Muestra el menú principal

        opcion = scanner.nextInt(); // Lee la opción del usuario

        procesarOpcion(opcion);
    }

    private static int leerOpcion() {
        while (!scanner.hasNextInt()) {
            System.out.println("❌ Entrada inválida. Por favor ingrese un número.");
            scanner.next();
            System.out.print("➤ Seleccione una opción: ");
        }
        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }



    private static void procesarOpcion( int  opcion) {
            switch (opcion) {
                case 1: menuEstructurasEstaticas(); break;
                case 2: menuMatrices(); break;
                case 3: menuListaSimple(); break;
                case 4: menuListaDoble(); break;
                case 5: menuListaCircular(); break;
                case 6: menuPila(); break;
                case 7: menuCola(); break;
                case 8: menuABB(); break;
                case 9: menuAVL(); break;
                case 10: menuExportacion(); break;
                case 0:
                    System.out.println("\n¡Gracias por usar el Sistema de Gestión de Biblioteca!");
                    System.out.println("Hasta pronto. 👋");
                    return;

                default:
                    System.out.println("❌ Opción no válida. Intente nuevamente.");
                    mostrarMenuPrincipal();
            }

    }

    // =========================================================================
    // MENÚS DE ESTRUCTURAS ESTÁTICAS
    // =========================================================================

    private static void menuEstructurasEstaticas() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│  📊 ARREGLOS UNIDIMENSIONALES           │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  1. Insertar libro                      │");
            System.out.println("│  2. Actualizar libro                    │");
            System.out.println("│  3. Eliminar libro                      │");
            System.out.println("│  4. Recorrido (ver todos)               │");
            System.out.println("│  5. Copiar arreglo                      │");
            System.out.println("│  6. Comparar con otro arreglo           │");
            System.out.println("│  7. Clonar arreglo                      │");
            System.out.println("│  8. Fusionar dos arreglos               │");
            System.out.println("│  0. Volver al menú principal            │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Insertar Nuevo Libro ---");
                    Libro nuevoLibro = crearLibroConValidaciones();
                    if (nuevoLibro != null) {
                        arregloLibros.insertar(nuevoLibro);
                    } else {
                        System.out.println("❌ No se pudo crear el libro. Operación cancelada.");
                    }
                    break;
                case 2:
                    System.out.print("Índice a actualizar: ");
                    int indice = leerOpcion();
                    System.out.println("\n--- Datos del Nuevo Libro ---");
                    Libro libroActualizado = crearLibroConValidaciones();
                    if (libroActualizado != null) {
                        arregloLibros.actualizar(indice, libroActualizado);
                    } else {
                        System.out.println("❌ Actualización cancelada.");
                    }
                    break;
                case 3:
                    System.out.print("Índice a eliminar: ");
                    arregloLibros.eliminar(leerOpcion());
                    break;
                case 4:
                    arregloLibros.recorrido();
                    break;
                case 5:
                    System.out.println("\n--- Ejecutando Copia (Superficial) ---");
                    ArregloLibros copia = arregloLibros.copia(); // 1. Capturamos el resultado
                    System.out.println("Mostrando el contenido de la copia:");
                    copia.recorrido(); // 2. Mostramos la copia para verificar
                    break;
                case 6:
                    ArregloLibros otroArreglo = new ArregloLibros(5);
                    otroArreglo.insertar(new Libro("001", "Don Quijote", "Cervantes", 1605));
                    System.out.println("\nInventario Actual (Local): " + arregloLibros.getTamaño() + " libros");
                    System.out.println("Inventario Externo: " + otroArreglo.getTamaño() + " libros");
                    boolean iguales = arregloLibros.comparar(otroArreglo);
                    System.out.println("¿Son iguales al arreglo de prueba? " + (iguales ? "Sí ✅" : "No ❌"));
                    break;
                case 7:
                    System.out.println("\n--- Ejecutando Clonación (Profunda) ---");
                    ArregloLibros clon = arregloLibros.clonar(); // 1. Capturamos el resultado
                    System.out.println("Mostrando el contenido del clon:");
                    clon.recorrido(); // 2. Mostramos el clon para verificar
                    break;
                case 8:
                    System.out.println("Simulando fusión de datos de Sucursal Norte y Sucursal Sur...");

                    // Datos Sucursal 1
                    ArregloLibros sucursalNorte = new ArregloLibros(5);
                    sucursalNorte.insertar(new Libro("N-01", "Historia del Norte", "Autor N", 2020));
                    sucursalNorte.insertar(new Libro("N-02", "Cocina Norteña", "Chef N", 2021));

                    // Datos Sucursal 2
                    ArregloLibros sucursalSur = new ArregloLibros(5);
                    sucursalSur.insertar(new Libro("S-01", "Geografía del Sur", "Autor S", 2019));

                    System.out.println("\n📦 Lote Sucursal Norte: " + sucursalNorte.getTamaño() + " libros");
                    System.out.println("📦 Lote Sucursal Sur:   " + sucursalSur.getTamaño() + " libros");
                    System.out.println("----------------------------------------");

                    // Ejecutar fusión
                    ArregloLibros consolidado = ArregloLibros.fusion(sucursalNorte, sucursalSur);

                    System.out.println("✅ Fusión completada. Nuevo inventario consolidado:");
                    consolidado.recorrido();
                    break;
                case 0:
                    mostrarMenuPrincipal();

                    break;
                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void menuMatrices() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│  🔢 MATRICES ESPECIALES                │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  1. Matriz Triangular Inferior          │");
            System.out.println("│  2. Matriz Triangular Superior          │");
            System.out.println("│  3. Matriz Tridiagonal                  │");
            System.out.println("│  4. Matriz Simétrica                    │");
            System.out.println("│  0. Volver al menú principal            │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    MatrizTriangularInferior mti = new MatrizTriangularInferior(4);
                    mti.establecer(0, 0, 1);
                    mti.establecer(1, 0, 2);
                    mti.establecer(1, 1, 3);
                    mti.establecer(2, 0, 4);
                    mti.establecer(2, 1, 5);
                    mti.establecer(2, 2, 6);
                    mti.establecer(3, 0, 7);
                    mti.establecer(3, 1, 8);
                    mti.establecer(3, 2, 9);
                    mti.establecer(3, 3, 10);
                    mti.mostrar();
                    break;
                case 2:
                    MatrizTriangularSuperior mts = new MatrizTriangularSuperior(4);
                    mts.establecer(0, 0, 1);
                    mts.establecer(0, 1, 2);
                    mts.establecer(0, 2, 3);
                    mts.establecer(0, 3, 4);
                    mts.establecer(1, 1, 5);
                    mts.establecer(1, 2, 6);
                    mts.establecer(1, 3, 7);
                    mts.establecer(2, 2, 8);
                    mts.establecer(2, 3, 9);
                    mts.establecer(3, 3, 10);
                    mts.mostrar();
                    break;
                case 3:
                    MatrizTridiagonal mtd = new MatrizTridiagonal(4);
                    mtd.establecer(0, 0, 1);
                    mtd.establecer(0, 1, 2);
                    mtd.establecer(1, 0, 3);
                    mtd.establecer(1, 1, 4);
                    mtd.establecer(1, 2, 5);
                    mtd.establecer(2, 1, 6);
                    mtd.establecer(2, 2, 7);
                    mtd.establecer(2, 3, 8);
                    mtd.establecer(3, 2, 9);
                    mtd.establecer(3, 3, 10);
                    mtd.mostrar();
                    break;
                case 4:
                    MatrizSimetrica ms = new MatrizSimetrica(4);
                    ms.establecer(0, 0, 1);
                    ms.establecer(0, 1, 2);
                    ms.establecer(0, 2, 3);
                    ms.establecer(1, 1, 4);
                    ms.establecer(1, 2, 5);
                    ms.establecer(2, 2, 6);
                    ms.mostrar();
                    break;
                case 0:
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }

    // =========================================================================
    // MENÚS DE ESTRUCTURAS DINÁMICAS LINEALES
    // =========================================================================

    private static void menuListaSimple() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│  🔗 LISTA ENLAZADA SIMPLE (TAD)         │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  INSERCIÓN                              │");
            System.out.println("│  1. Insertar al Final (Cola)            │");
            System.out.println("│  2. Insertar al Inicio (Cabeza)         │");
            System.out.println("│  ────────────────────────────────────   │");
            System.out.println("│  ELIMINACIÓN                            │");
            System.out.println("│  3. Eliminar al Inicio                  │");
            System.out.println("│  4. Eliminar al Final                   │");
            System.out.println("│  5. Eliminar en Posición N              │");
            System.out.println("│  6. Eliminar por ISBN                   │");
            System.out.println("│  ────────────────────────────────────   │");
            System.out.println("│  CONSULTAS Y REPORTES                   │");
            System.out.println("│  7. Ver catálogo completo               │");
            System.out.println("│  8. Menú de Búsquedas                   │");
            System.out.println("│  9. Menú de Ordenamiento                │");
            System.out.println("│  10. Estadísticas                       │");
            System.out.println("│  0. Volver al menú principal            │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1: // Insertar Final
                    System.out.println("\n--- Insertar Nuevo Libro (Al Final) ---");
                    Libro libroNuevo = crearLibroConValidaciones();
                    if (libroNuevo != null) {
                        catalogoLibros.insertar(libroNuevo);
                    }
                    break;

                case 2: // Insertar Inicio
                    System.out.println("\n--- Insertar Nuevo Libro (Al Inicio) ---");
                    Libro libroInicio = crearLibroConValidaciones();
                    if (libroInicio != null) {
                        catalogoLibros.insertarInicio(libroInicio);
                    }
                    break;

                case 3: // Eliminar Inicio
                    if (catalogoLibros.estaVacio()) {
                        System.out.println("❌ La lista está vacía.");
                    } else {
                        System.out.println("⚠️ Se eliminará el primer libro: " + catalogoLibros.getCabeza().getLibro().getTitulo());
                        System.out.print("¿Confirmar? (S/N): ");
                        if (scanner.nextLine().trim().toUpperCase().equals("S")) {
                            catalogoLibros.eliminarInicio();
                        }
                    }
                    break;

                case 4: // Eliminar Final
                    if (catalogoLibros.estaVacio()) {
                        System.out.println("❌ La lista está vacía.");
                    } else {
                        System.out.print("¿Está seguro de eliminar el último libro? (S/N): ");
                        if (scanner.nextLine().trim().toUpperCase().equals("S")) {
                            catalogoLibros.eliminarFinal();
                        }
                    }
                    break;

                case 5: // Eliminar en Posición
                    catalogoLibros.recorrido(); // Mostrar lista para ver índices
                    if (!catalogoLibros.estaVacio()) {
                        System.out.print("\nIngrese la posición a eliminar (1, 2...): ");
                        int pos = leerOpcion();
                        // Restamos 1 porque el usuario ve 1, 2, 3... pero el sistema usa 0, 1, 2...
                        catalogoLibros.eliminarEnPosicion(pos - 1);
                    }
                    break;

                case 6: // Eliminar por ISBN
                    String isbnEliminar = leerStringNoVacio("ISBN del libro a eliminar: ");
                    catalogoLibros.eliminarPorIsb(isbnEliminar);
                    break;

                case 7: // Ver catálogo
                    catalogoLibros.recorrido();
                    break;

                case 8: // Submenú Búsquedas (Lógica integrada aquí)
                    System.out.println("\n🔍 CRITERIO DE BÚSQUEDA:");
                    System.out.println("   1. Por ISBN");
                    System.out.println("   2. Por Título");
                    System.out.println("   3. Por Autor");
                    System.out.print("   ➤ Seleccione: ");
                    int opBusqueda = leerOpcion();

                    if (opBusqueda == 1) {
                        String isbn = leerStringNoVacio("ISBN a buscar: ");
                        Libro l = catalogoLibros.buscarPorISBN(isbn);
                        if(l!=null) System.out.println("✅ ENCONTRADO:\n" + l);
                        else System.out.println("❌ No encontrado.");
                    } else if (opBusqueda == 2) {
                        String titulo = leerStringNoVacio("Título a buscar: ");
                        Libro l = catalogoLibros.buscarPorTitulo(titulo);
                        if(l!=null) System.out.println("✅ ENCONTRADO:\n" + l);
                        else System.out.println("❌ No encontrado.");
                    } else if (opBusqueda == 3) {
                        String autor = leerStringNoVacio("Autor a buscar: ");
                        catalogoLibros.buscarPorAutor(autor);
                    } else {
                        System.out.println("❌ Opción de búsqueda inválida.");
                    }
                    break;

                case 9: // Submenú Ordenamiento (Lógica integrada aquí)
                    System.out.println("\n🔃 CRITERIO DE ORDENAMIENTO:");
                    System.out.println("   1. Por Año (Bubble Sort)");
                    System.out.println("   2. Por Título (Bubble Sort)");
                    System.out.print("   ➤ Seleccione: ");
                    int opOrden = leerOpcion();

                    if (opOrden == 1) {
                        System.out.println("⏳ Ordenando por año...");
                        catalogoLibros.ordenarPorAnio();
                        catalogoLibros.recorrido();
                    } else if (opOrden == 2) {
                        System.out.println("⏳ Ordenando por título...");
                        catalogoLibros.ordenarPorTitulo();
                        catalogoLibros.recorrido();
                    } else {
                        System.out.println("❌ Opción de ordenamiento inválida.");
                    }
                    break;

                case 10: // Estadísticas (Lógica integrada aquí)
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║          ESTADÍSTICAS DEL CATÁLOGO                         ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.println("📊 Total de libros: " + catalogoLibros.contarLibros());
                    if (!catalogoLibros.estaVacio()) {
                        System.out.println("📖 Primer libro: " + catalogoLibros.getCabeza().getLibro().getTitulo());
                    }
                    System.out.println("📚 Estructura: Lista Enlazada Simple");
                    System.out.println("⚡ Inserción Inicio: O(1) - Muy rápida");
                    System.out.println("🐢 Inserción Final: O(n) - Requiere recorrido");
                    break;

                case 0:
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }


    private static void menuListaDoble() {
        int opcion;
        do {
            System.out.println("\n┌───────────────────────────────────────────┐");
            System.out.println("│  ⬌  LISTA DOBLEMENTE ENLAZADAS (TAD)     │");
            System.out.println("├───────────────────────────────────────────┤");
            System.out.println("│  OPERACIONES BÁSICAS                      │");
            System.out.println("│  1. Registrar préstamo                    │");
            System.out.println("│  2. Devolver libro                        │");
            System.out.println("│  3. Ver todos los préstamos               │");
            System.out.println("│  4. Ver préstamos (inverso)               │");
            System.out.println("│  ──────────────────────────────────────   │");
            System.out.println("│  BÚSQUEDAS Y FILTROS                      │");
            System.out.println("│  5.  Buscar préstamo por ID               │");
            System.out.println("│  6.  Ver préstamos de un usuario          │");
            System.out.println("│  7.  Ver préstamos de un libro            │");
            System.out.println("│  8.  Ver préstamos atrasados              │");
            System.out.println("│  9.  Ver préstamos activos                │");
            System.out.println("│  10. Ver préstamos devueltos              │");
            System.out.println("│  ──────────────────────────────────────   │");
            System.out.println("│  ESTADÍSTICAS Y REPORTES                  │");
            System.out.println("│  11. Estadísticas generales               │");
            System.out.println("│  12. Usuario con más préstamos            │");
            System.out.println("│  13. Libro más prestado                   │");
            System.out.println("│  ──────────────────────────────────────   │");
            System.out.println("│  GESTIÓN AVANZADA                         │");
            System.out.println("│  14. Renovar préstamo                     │");
            System.out.println("│  15. Calcular multas                      │");
            System.out.println("│  16. Limpiar préstamos devueltos          │");
            System.out.println("│  0.  Volver al menú principal             │");
            System.out.println("└───────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1: // Registrar préstamo
                    String isbn = leerStringNoVacio("ISBN del libro a prestar: ");
                    Libro libroPrestar = catalogoLibros.buscarPorISBN(isbn);

                    if (libroPrestar == null) {
                        System.out.println("❌ Libro no encontrado.");
                        break;
                    }

                    String idUsuario = leerStringNoVacio("ID del usuario: ");
                    Usuario usuarioPrestar = gestionUsuarios.buscarPorId(idUsuario);

                    if (usuarioPrestar == null) {
                        System.out.println("❌ Usuario no encontrado.");
                        break;
                    }

                    String fechaPrestamo = leerFechaValida("Fecha de préstamo");
                    String fechaDevolucion = leerFechaValida("Fecha de devolución esperada");

                    gestionPrestamos.prestar(new Prestamo(libroPrestar, usuarioPrestar,
                            fechaPrestamo, fechaDevolucion));
                    break;

                case 2: // Devolver
                    System.out.print("ID del préstamo a devolver: ");
                    int idPrestamo = leerOpcion();
                    NodoDoble nodoDevolver = gestionPrestamos.buscarPorId(idPrestamo);

                    if (nodoDevolver != null) {
                        if (nodoDevolver.prestamo.isDevuelto()) {
                            System.out.println("⚠️  Este préstamo ya fue devuelto anteriormente.");
                            break;
                        }

                        System.out.println("\n📖 Información del préstamo:");
                        System.out.println(nodoDevolver.prestamo);

                        String fechaDevReal = leerFechaValida("Fecha de devolución real");
                        gestionPrestamos.devolver(nodoDevolver, fechaDevReal);
                    } else {
                        System.out.println("❌ Préstamo no encontrado.");
                    }
                    break;

                case 3: // Ver todos
                    gestionPrestamos.recorrido();
                    break;

                case 4: // Ver inverso
                    gestionPrestamos.recorridoInverso();
                    break;

                case 5: // Buscar por ID
                    System.out.print("ID del préstamo a buscar: ");
                    int idBuscar = leerOpcion();
                    NodoDoble encontrado = gestionPrestamos.buscarPorId(idBuscar);

                    if (encontrado != null) {
                        System.out.println("\n🔎 PRÉSTAMO ENCONTRADO:");
                        System.out.println("  " + encontrado.prestamo);
                    } else {
                        System.out.println("❌ Préstamo no encontrado.");
                    }
                    break;

                case 6: // Préstamos de un usuario
                    String idUser = leerStringNoVacio("ID del usuario: ");
                    Usuario user = gestionUsuarios.buscarPorId(idUser);

                    if (user == null) {
                        System.out.println("❌ Usuario no encontrado.");
                        break;
                    }

                    gestionPrestamos.verPrestamosPorUsuario(idUser);
                    break;

                case 7: // Préstamos de un libro
                    String isbnLibro = leerStringNoVacio("ISBN del libro: ");
                    Libro libro = catalogoLibros.buscarPorISBN(isbnLibro);

                    if (libro == null) {
                        System.out.println("❌ Libro no encontrado.");
                        break;
                    }

                    gestionPrestamos.verPrestamosPorLibro(isbnLibro);
                    break;

                case 8: // Préstamos atrasados
                    String fechaActual = leerFechaValida("Fecha actual (para verificar atrasos)");
                    gestionPrestamos.verPrestamosAtrasados(fechaActual);
                    break;

                case 9: // Préstamos activos
                    gestionPrestamos.verPrestamosActivos();
                    break;

                case 10: // Préstamos devueltos
                    gestionPrestamos.verPrestamosDevueltos();
                    break;

                case 11: // Estadísticas
                    gestionPrestamos.mostrarEstadisticas();
                    break;

                case 12: // Usuario con más préstamos
                    gestionPrestamos.usuarioConMasPrestamos();
                    break;

                case 13: // Libro más prestado
                    gestionPrestamos.libroMasPrestado();
                    break;

                case 14: // Renovar préstamo
                    System.out.print("ID del préstamo a renovar: ");
                    int idRenovar = leerOpcion();
                    NodoDoble nodoRenovar = gestionPrestamos.buscarPorId(idRenovar);

                    if (nodoRenovar != null) {
                        if (nodoRenovar.prestamo.isDevuelto()) {
                            System.out.println("❌ No se puede renovar un préstamo ya devuelto.");
                            break;
                        }

                        System.out.println("\n📖 Préstamo actual:");
                        System.out.println(nodoRenovar.prestamo);

                        String nuevaFecha = leerFechaValida("Nueva fecha de devolución");
                        gestionPrestamos.renovarPrestamo(idRenovar, nuevaFecha);
                    } else {
                        System.out.println("❌ Préstamo no encontrado.");
                    }
                    break;

                case 15: // Calcular multas
                    String fechaHoy = leerFechaValida("Fecha actual");
                    gestionPrestamos.calcularMultas(fechaHoy);
                    break;

                case 16: // Limpiar devueltos
                    System.out.print("¿Está seguro de eliminar todos los préstamos devueltos? (S/N): ");
                    String confirmar = scanner.nextLine().trim().toUpperCase();
                    if (confirmar.equals("S")) {
                        gestionPrestamos.limpiarPrestamosDevueltos();
                    } else {
                        System.out.println("❌ Operación cancelada.");
                    }
                    break;

                case 0:
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }


    private static void menuListaCircular() {
        int opcion;
        do {
            System.out.println("\n┌──────────────────────────────────────────┐");
            System.out.println("│  🔄 LISTA CIRCULAR (TAD)                 │");
            System.out.println("├──────────────────────────────────────────┤");
            System.out.println("│  GESTOR USUARIOS - OPERACIONES:          │");
            System.out.println("│  1. Registrar usuario                    │");
            System.out.println("│  2. Ver todos los usuarios               │");
            System.out.println("│  3. Recorrido circular (N vueltas)       │");
            System.out.println("│  4. Eliminar usuario por ID              │");
            System.out.println("│  ──────────────────────────────────────  │");
            System.out.println("│  BÚSQUEDAS Y CONSULTAS                   │");
            System.out.println("│  5. Buscar usuario por ID                │");
            System.out.println("│  6. Buscar usuario por nombre            │");
            System.out.println("│  7. Buscar usuario por email             │");
            System.out.println("│  ──────────────────────────────────────  │");
            System.out.println("│  OPERACIONES AVANZADAS                   │");
            System.out.println("│  8.  Modificar datos de usuario          │");
            System.out.println("│  9.  Estadísticas de usuarios            │");
            System.out.println("│  10. Sorteo aleatorio de usuario         │");
            System.out.println("│  11. Insertar en posición específica     │");
            System.out.println("│  12. Rotar la lista (Cambiar cabeza)     │");
            System.out.println("│  13. Eliminar el último usuario          │");
            System.out.println("│  14. Contar por dominio de email         │");
            System.out.println("│  ──────────────────────────────────────  │");
            System.out.println("│  VALIDACIONES                            │");
            System.out.println("│  15. Verificar circularidad              │");
            System.out.println("│  16. Visualizar estructura circular      │");
            System.out.println("│  0.  Volver al menú principal            │");
            System.out.println("└──────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1: // Registrar usuario
                    System.out.println("\n--- Registrar Nuevo Usuario ---");
                    String id = leerStringNoVacio("ID: ");

                    // Verificar si ya existe
                    if (gestionUsuarios.buscarPorId(id) != null) {
                        System.out.println("❌ Ya existe un usuario con ese ID.");
                        break;
                    }

                    String nombre = leerStringNoVacio("Nombre completo: ");
                    String email = leerStringNoVacio("Email: ");

                    gestionUsuarios.registrarUsuario(new Usuario(id, nombre, email));
                    break;

                case 2: // Ver todos
                    gestionUsuarios.recorrido();
                    break;

                case 3: // Recorrido circular con N vueltas
                    System.out.print("¿Cuántas vueltas completas desea dar? ");
                    int vueltas = leerOpcion();
                    gestionUsuarios.recorridoCircularNVueltas(vueltas);
                    break;

                case 4: // Eliminar por ID
                    String idEliminar = leerStringNoVacio("ID del usuario a eliminar: ");
                    Usuario usuarioEliminar = gestionUsuarios.buscarPorId(idEliminar);

                    if (usuarioEliminar != null) {
                        System.out.println("\n👤 Usuario a eliminar:");
                        System.out.println("  " + usuarioEliminar);
                        System.out.print("\n¿Está seguro? (S/N): ");
                        String confirmar = scanner.nextLine().trim().toUpperCase();

                        if (confirmar.equals("S")) {
                            gestionUsuarios.eliminarPorId(idEliminar);
                        } else {
                            System.out.println("❌ Eliminación cancelada.");
                        }
                    } else {
                        System.out.println("❌ Usuario no encontrado.");
                    }
                    break;

                case 5: // Buscar por ID
                    String idBuscar = leerStringNoVacio("ID a buscar: ");
                    Usuario encontradoId = gestionUsuarios.buscarPorId(idBuscar);

                    if (encontradoId != null) {
                        System.out.println("\n🔎 USUARIO ENCONTRADO:");
                        System.out.println("  " + encontradoId);
                    } else {
                        System.out.println("❌ Usuario no encontrado.");
                    }
                    break;

                case 6: // Buscar por nombre
                    String nombreBuscar = leerStringNoVacio("Nombre a buscar: ");
                    gestionUsuarios.buscarPorNombre(nombreBuscar);
                    break;

                case 7: // Buscar por email
                    String emailBuscar = leerStringNoVacio("Email a buscar: ");
                    gestionUsuarios.buscarPorEmail(emailBuscar);
                    break;

                case 8: // Modificar usuario
                    String idModificar = leerStringNoVacio("ID del usuario a modificar: ");
                    Usuario usuarioModificar = gestionUsuarios.buscarPorId(idModificar);

                    if (usuarioModificar != null) {
                        System.out.println("\n📝 Datos actuales:");
                        System.out.println("  " + usuarioModificar);

                        System.out.println("\n--- Ingrese los nuevos datos ---");
                        String nuevoNombre = leerStringNoVacio("Nuevo nombre: ");
                        String nuevoEmail = leerStringNoVacio("Nuevo email: ");

                        gestionUsuarios.modificarUsuario(idModificar, nuevoNombre, nuevoEmail);
                    } else {
                        System.out.println("❌ Usuario no encontrado.");
                    }
                    break;

                case 9: // Estadísticas
                    gestionUsuarios.mostrarEstadisticas();
                    break;

                case 10: // Sorteo aleatorio
                    gestionUsuarios.sorteoAleatorio();
                    break;

                case 11: // Insertar en posición
                    System.out.print("Posición donde insertar (0 = inicio): ");
                    int posicion = leerOpcion();

                    System.out.println("\n--- Datos del nuevo usuario ---");
                    String idNuevo = leerStringNoVacio("ID: ");

                    if (gestionUsuarios.buscarPorId(idNuevo) != null) {
                        System.out.println("❌ Ya existe un usuario con ese ID.");
                        break;
                    }

                    String nombreNuevo = leerStringNoVacio("Nombre: ");
                    String emailNuevo = leerStringNoVacio("Email: ");

                    gestionUsuarios.insertarEnPosicion(
                            new Usuario(idNuevo, nombreNuevo, emailNuevo),
                            posicion
                    );
                    break;

                case 12: // Rotar la lista
                    gestionUsuarios.rotarLista();
                    break;

                case 13: // Eliminar el último
                    gestionUsuarios.eliminarUltimo();
                    break;

                case 14: // Contar por dominio de email
                    String dominio = leerStringNoVacio("Dominio de email a buscar (ej: utp.edu.pe): ");
                    gestionUsuarios.contarPorDominioEmail(dominio);
                    break;

                case 15:
                    gestionUsuarios.verificarCircularidad();
                    break;

                case 16:
                    gestionUsuarios.visualizarEstructura();
                    break;

                case 0:
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void menuPila() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│  📚 SISTEMA DE ACTIVIDADES - PILA LIFO  │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  OPERACIONES BÁSICAS (LIFO)             │");
            System.out.println("│  1. PUSH - Agregar actividad            │");
            System.out.println("│  2. POP - Eliminar del tope             │");
            System.out.println("│  3. PEEK - Ver tope sin eliminar        │");
            System.out.println("│  4. Ver todas las actividades           │");
            System.out.println("│  5. Ver detalles del tope               │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  GESTIÓN DE ACTIVIDADES                 │");
            System.out.println("│  6. Completar actividad del tope        │");
            System.out.println("│  7. Descartar actividad del tope        │");
            System.out.println("│  8. Buscar actividad por ID             │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  FILTROS                                │");
            System.out.println("│  9.  Filtrar por prioridad              │");
            System.out.println("│  10. Filtrar por categoría              │");
            System.out.println("│  11. Filtrar por responsable            │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  HISTORIAL Y ESTADÍSTICAS               │");
            System.out.println("│  12. Ver historial completadas          │");
            System.out.println("│  13. Estadísticas generales             │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  OPERACIONES AVANZADAS                  │");
            System.out.println("│  14. Invertir pila                      │");
            System.out.println("│  15. Duplicar tope                      │");
            System.out.println("│  16. Copiar pila                        │");
            System.out.println("│  17. Vaciar pila                        │");
            System.out.println("│  18. Limpiar historial                  │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  19. Demostración completa              │");
            System.out.println("│  20. Verificar si está vacía            │");
            System.out.println("│  0.  Volver al menú principal           │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1: // PUSH - Agregar actividad
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         📥 AGREGAR NUEVA ACTIVIDAD (PUSH)                  ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");

                    String descripcion = leerStringNoVacio("\n📝 Descripción de la actividad: ");

                    // Mostrar categorías
                    System.out.println("\n📂 Categorías disponibles:");
                    Actividad.Categoria[] categorias = Actividad.Categoria.values();
                    for (int i = 0; i < categorias.length; i++) {
                        System.out.println("   " + (i + 1) + ". " + categorias[i].getDescripcion());
                    }
                    System.out.print("Seleccione categoría (1-" + categorias.length + "): ");
                    int catIndex = leerOpcion() - 1;

                    if (catIndex < 0 || catIndex >= categorias.length) {
                        System.out.println("❌ Categoría inválida.");
                        break;
                    }
                    String categoria = categorias[catIndex].getDescripcion();

                    // Mostrar prioridades
                    System.out.println("\n🔴 Prioridades disponibles:");
                    Actividad.Prioridad[] prioridades = Actividad.Prioridad.values();
                    for (int i = 0; i < prioridades.length; i++) {
                        System.out.println("   " + (i + 1) + ". " + prioridades[i].getDescripcion());
                    }
                    System.out.print("Seleccione prioridad (1-" + prioridades.length + "): ");
                    int priIndex = leerOpcion() - 1;

                    if (priIndex < 0 || priIndex >= prioridades.length) {
                        System.out.println("❌ Prioridad inválida.");
                        break;
                    }
                    Actividad.Prioridad prioridad = prioridades[priIndex];

                    String responsable = leerStringNoVacio("👤 Responsable: ");

                    Actividad nuevaActividad = new Actividad(descripcion, categoria, prioridad, responsable);
                    pilaActividades.push(nuevaActividad);
                    break;

                case 2: // POP
                    pilaActividades.pop();
                    break;

                case 3: // PEEK
                    Actividad tope = pilaActividades.peek();
                    if (tope != null) {
                        System.out.println("\n👁️  ACTIVIDAD EN EL TOPE:");
                        System.out.println("╔════════════════════════════════════════════════════════════╗");
                        System.out.println(tope);
                        System.out.println("╚════════════════════════════════════════════════════════════╝");
                    }
                    break;

                case 4: // Ver todas
                    pilaActividades.verTodasLasActividades();
                    break;

                case 5: // Ver tope detallado
                    pilaActividades.verTopeDePila();
                    break;

                case 6: // Completar
                    pilaActividades.completarActividad();
                    break;

                case 7: // Descartar
                    pilaActividades.descartarActividad();
                    break;

                case 8: // Buscar por ID
                    System.out.print("ID de la actividad: ");
                    int idBuscar = leerOpcion();
                    pilaActividades.buscarPorId(idBuscar);
                    break;

                case 9: // Filtrar por prioridad
                    System.out.println("\n🔴 Prioridades:");
                    Actividad.Prioridad[] pris = Actividad.Prioridad.values();
                    for (int i = 0; i < pris.length; i++) {
                        System.out.println("   " + (i + 1) + ". " + pris[i].getDescripcion());
                    }
                    System.out.print("Seleccione (1-" + pris.length + "): ");
                    int priIdx = leerOpcion() - 1;

                    if (priIdx >= 0 && priIdx < pris.length) {
                        pilaActividades.filtrarPorPrioridad(pris[priIdx]);
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                    break;

                case 10: // Filtrar por categoría
                    System.out.println("\n📂 Categorías:");
                    Actividad.Categoria[] cats = Actividad.Categoria.values();
                    for (int i = 0; i < cats.length; i++) {
                        System.out.println("   " + (i + 1) + ". " + cats[i].getDescripcion());
                    }
                    System.out.print("Seleccione (1-" + cats.length + "): ");
                    int catIdx = leerOpcion() - 1;

                    if (catIdx >= 0 && catIdx < cats.length) {
                        pilaActividades.filtrarPorCategoria(cats[catIdx].getDescripcion());
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                    break;

                case 11: // Filtrar por responsable
                    String resp = leerStringNoVacio("Nombre del responsable: ");
                    pilaActividades.filtrarPorResponsable(resp);
                    break;

                case 12: // Historial
                    pilaActividades.verHistorialCompletadas();
                    break;

                case 13: // Estadísticas
                    pilaActividades.mostrarEstadisticas();
                    break;

                case 14: // Invertir
                    pilaActividades.invertirPila();
                    break;

                case 15: // Duplicar tope
                    pilaActividades.duplicarTope();
                    break;

                case 16: // Copiar pila
                    PilaActividades copia = pilaActividades.copiar();
                    System.out.println("\n🔍 Verificando copia:");
                    copia.verTodasLasActividades();
                    break;

                case 17: // Vaciar
                    System.out.print("¿Está seguro de vaciar la pila? (S/N): ");
                    String confirmarVaciar = scanner.nextLine().trim().toUpperCase();
                    if (confirmarVaciar.equals("S")) {
                        pilaActividades.vaciarPila();
                    } else {
                        System.out.println("❌ Operación cancelada.");
                    }
                    break;

                case 18: // Limpiar historial
                    System.out.print("¿Está seguro de limpiar el historial? (S/N): ");
                    String confirmarLimpiar = scanner.nextLine().trim().toUpperCase();
                    if (confirmarLimpiar.equals("S")) {
                        pilaActividades.limpiarHistorial();
                    } else {
                        System.out.println("❌ Operación cancelada.");
                    }
                    break;

                case 19: // Demostración
                    System.out.println("\n═══════════════════════════════════════════════════════════");
                    System.out.println("       🧪 DEMOSTRACIÓN DEL SISTEMA DE PILA (LIFO)");
                    System.out.println("═══════════════════════════════════════════════════════════");

                    System.out.println("\n1️⃣ Creando 5 actividades con diferentes prioridades...");
                    pilaActividades.push(new Actividad(
                            "Catalogar nuevos libros de ficción",
                            "📚 Catalogación",
                            Actividad.Prioridad.BAJA,
                            "María"
                    ));

                    pilaActividades.push(new Actividad(
                            "Atender solicitud de préstamo urgente",
                            "👥 Atención al Cliente",
                            Actividad.Prioridad.URGENTE,
                            "Carlos"
                    ));

                    pilaActividades.push(new Actividad(
                            "Revisar inventario mensual",
                            "📦 Inventario",
                            Actividad.Prioridad.MEDIA,
                            "Ana"
                    ));

                    pilaActividades.push(new Actividad(
                            "Reparar estantería dañada en sala 3",
                            "🔧 Mantenimiento",
                            Actividad.Prioridad.ALTA,
                            "Pedro"
                    ));

                    pilaActividades.push(new Actividad(
                            "Organizar evento de lectura infantil",
                            "🎉 Evento",
                            Actividad.Prioridad.MEDIA,
                            "Laura"
                    ));

                    System.out.println("\n2️⃣ Estado actual de la pila:");
                    pilaActividades.verTodasLasActividades();

                    System.out.println("\n3️⃣ Completando la actividad del tope (LIFO):");
                    pilaActividades.completarActividad();

                    System.out.println("\n4️⃣ Filtrando actividades urgentes:");
                    pilaActividades.filtrarPorPrioridad(Actividad.Prioridad.URGENTE);

                    System.out.println("\n5️⃣ Estadísticas del sistema:");
                    pilaActividades.mostrarEstadisticas();

                    System.out.println("\n✅ Demostración completada.");
                    break;

                case 20: // Verificar vacía
                    if (pilaActividades.estaVacia()) {
                        System.out.println("✅ La pila está vacía.");
                    } else {
                        System.out.println("❌ La pila tiene " + pilaActividades.getTamaño() + " actividades.");
                    }
                    break;

                case 0:
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void menuCola() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│🎫 COLA DE RESERVAS CON PRIORIDAD - FIFO │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  1. Agregar reserva (ENQUEUE )          │");
            System.out.println("│  2. Ver libros listos para recoger      │");
            System.out.println("│  3. Recoger libro reservado (DEQUEUE )  │");
            System.out.println("│  4. Cancelar mi reserva                 │");
            System.out.println("│  5. Ver mis reservas                    │");
            System.out.println("│  6. Ver todas las reservas              │");
            System.out.println("│  7. Notificar libro disponible          │");
            System.out.println("│  8. Demostración completa               │");
            System.out.println("│  0. Volver al menú principal            │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1: // Agregar reserva
                    System.out.print("ISBN del libro a reservar: ");
                    String isbn = scanner.nextLine().trim();

                    if (isbn.isEmpty()) {
                        System.out.println("❌ ISBN no puede estar vacío.");
                        break;
                    }

                    Libro libroReserva = catalogoLibros.buscarPorISBN(isbn);
                    if (libroReserva == null) {
                        System.out.println("❌ Libro no encontrado.");
                        break;
                    }

                    System.out.print("ID del usuario: ");
                    String idUsuario = scanner.nextLine().trim();

                    if (idUsuario.isEmpty()) {
                        System.out.println("❌ ID no puede estar vacío.");
                        break;
                    }

                    Usuario usuarioReserva = gestionUsuarios.buscarPorId(idUsuario);
                    if (usuarioReserva == null) {
                        System.out.println("❌ Usuario no encontrado.");
                        break;
                    }

                    System.out.println("\n📊 Prioridades disponibles:");
                    System.out.println("  1 = Alta (Profesores, investigadores)");
                    System.out.println("  2 = Media (Estudiantes regulares)");
                    System.out.println("  3 = Baja (Usuarios externos)");
                    System.out.print("Seleccione prioridad (1-3): ");
                    int prioridad = leerOpcion();

                    if (prioridad < 1 || prioridad > 3) {
                        System.out.println("❌ Prioridad inválida. Debe ser 1, 2 o 3.");
                        break;
                    }

                    System.out.print("Fecha de reserva (dd/mm/yyyy): ");
                    String fechaReserva = scanner.nextLine().trim();

                    if (fechaReserva.isEmpty()) {
                        System.out.println("❌ Fecha no puede estar vacía.");
                        break;
                    }

                    Reserva nuevaReserva = new Reserva(libroReserva, usuarioReserva, prioridad, fechaReserva);
                    colaReservas.agregarReserva(nuevaReserva);

                    // Si el libro está disponible, notificar inmediatamente
                    if (libroReserva.isDisponible()) {
                        System.out.println("\n📬 ¡Buenas noticias! El libro está disponible ahora mismo.");
                        colaReservas.notificarLibroDisponible();
                    } else {
                        System.out.println("⏳ El libro está prestado. Se le notificará cuando esté disponible.");
                    }
                    break;

                case 2: // Ver listos para recoger
                    colaReservas.mostrarListasParaRecoger();
                    break;

                case 3: // Recoger libro
                    System.out.print("ID de su reserva: ");
                    int idReservaRecoger = leerOpcion();

                    Reserva reservaARecoger = colaReservas.buscarReserva(idReservaRecoger);
                    if (reservaARecoger == null) {
                        System.out.println("❌ Reserva no encontrada.");
                        break;
                    }

                    System.out.println("\n📖 Información de la reserva:");
                    System.out.println(reservaARecoger);

                    System.out.print("\n¿Confirma que desea recoger este libro? (S/N): ");
                    String confirmar = scanner.nextLine().trim().toUpperCase();

                    if (!confirmar.equals("S")) {
                        System.out.println("❌ Recogida cancelada.");
                        break;
                    }

                    System.out.print("Fecha de préstamo (dd/mm/yyyy): ");
                    String fechaPrestamo = scanner.nextLine().trim();

                    System.out.print("Fecha de devolución esperada (dd/mm/yyyy): ");
                    String fechaDevolucion = scanner.nextLine().trim();

                    if (fechaPrestamo.isEmpty() || fechaDevolucion.isEmpty()) {
                        System.out.println("❌ Las fechas no pueden estar vacías.");
                        break;
                    }

                    colaReservas.recogerLibroReservado(idReservaRecoger, gestionPrestamos,
                            fechaPrestamo, fechaDevolucion);
                    break;

                case 4: // Cancelar reserva
                    System.out.print("ID de su reserva a cancelar: ");
                    int idReservaCancelar = leerOpcion();

                    Reserva reservaACancelar = colaReservas.buscarReserva(idReservaCancelar);
                    if (reservaACancelar == null) {
                        System.out.println("❌ Reserva no encontrada.");
                        break;
                    }

                    System.out.println("\n📖 Información de la reserva:");
                    System.out.println(reservaACancelar);

                    System.out.print("\n¿Está seguro de cancelar esta reserva? (S/N): ");
                    String confirmarCancelar = scanner.nextLine().trim().toUpperCase();

                    if (confirmarCancelar.equals("S")) {
                        colaReservas.cancelarReserva(idReservaCancelar);
                    } else {
                        System.out.println("❌ Cancelación abortada.");
                    }
                    break;

                case 5: // Ver mis reservas
                    System.out.print("Ingrese su ID de usuario: ");
                    String idUser = scanner.nextLine().trim();

                    if (idUser.isEmpty()) {
                        System.out.println("❌ ID no puede estar vacío.");
                        break;
                    }

                    Usuario user = gestionUsuarios.buscarPorId(idUser);
                    if (user == null) {
                        System.out.println("❌ Usuario no encontrado.");
                        break;
                    }

                    colaReservas.verMisReservas(idUser);
                    break;

                case 6: // Ver todas las reservas
                    colaReservas.mostrarReservas();
                    break;

                case 7: // Notificar libro disponible
                    colaReservas.notificarLibroDisponible();
                    break;

                case 8: // Demostración completa
                    System.out.println("\n═══════════════════════════════════════════════════════════");
                    System.out.println("       🧪 DEMOSTRACIÓN COMPLETA DEL SISTEMA DE RESERVAS");
                    System.out.println("═══════════════════════════════════════════════════════════");

                    // Marcar libro como no disponible
                    libroAgotado.setDisponible(false);
                    System.out.println("\n1️⃣ Libro '" + libroAgotado.titulo + "' marcado como NO disponible");

                    // 3 usuarios hacen reserva
                    System.out.println("\n2️⃣ Tres usuarios solicitan reserva:");
                    Reserva r1 = new Reserva(libroAgotado, ben, 3, "01/12/2025");
                    Reserva r2 = new Reserva(libroAgotado, ana, 1, "01/12/2025");
                    Reserva r3 = new Reserva(libroAgotado, carl, 2, "01/12/2025");

                    colaReservas.agregarReserva(r1);
                    colaReservas.agregarReserva(r2);
                    colaReservas.agregarReserva(r3);

                    colaReservas.mostrarReservas();

                    // Libro se devuelve
                    System.out.println("\n3️⃣ El libro fue devuelto y ahora está disponible:");
                    libroAgotado.setDisponible(true);
                    colaReservas.notificarLibroDisponible();

                    colaReservas.mostrarListasParaRecoger();

                    System.out.println("\n4️⃣ Ana recoge su libro:");
                    colaReservas.recogerLibroReservado(r2.getIdReserva(), gestionPrestamos,
                            "02/12/2025", "16/12/2025");

                    System.out.println("\n5️⃣ Carl cancela su reserva:");
                    colaReservas.cancelarReserva(r3.getIdReserva());

                    System.out.println("\n6️⃣ El libro es devuelto nuevamente:");
                    libroAgotado.setDisponible(true);
                    colaReservas.notificarLibroDisponible();

                    System.out.println("\n✅ Demostración completa finalizada.");
                    break;

                case 0:
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }

    // =========================================================================
    // MENÚS DE ESTRUCTURAS DINÁMICAS NO LINEALES
    // =========================================================================

    private static void menuABB() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│  🌲 ÁRBOL BINARIO DE BÚSQUEDA (TAD)     │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  1. Insertar libro                      │");
            System.out.println("│  2. Buscar libro por título             │");
            System.out.println("│  3. Buscar libro por ISBN               │");
            System.out.println("│  4. Eliminar libro por título           │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  5. Recorrido PREORDEN                  │");
            System.out.println("│  6. Recorrido INORDEN (ordenado)        │");
            System.out.println("│  7. Recorrido POSTORDEN                 │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  8. Estadísticas del árbol              │");
            System.out.println("│  9. Demostración de duplicados          │");
            System.out.println("│  0. Volver al menú principal            │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1: // Insertar con validaciones
                    System.out.println("\n--- Insertar Libro en ABB ---");
                    Libro libroABB = crearLibroConValidaciones();
                    if (libroABB != null) {
                        indiceABB.insertar(libroABB);
                    } else {
                        System.out.println("❌ Operación cancelada.");
                    }
                    break;

                case 2: // Buscar por título
                    String tituloBuscar = leerStringNoVacio("Título a buscar: ");
                    Libro encontradoTitulo = indiceABB.buscar(tituloBuscar);
                    if (encontradoTitulo != null) {
                        System.out.println("\n🔎 LIBRO ENCONTRADO:");
                        System.out.println("  " + encontradoTitulo);
                    } else {
                        System.out.println("❌ No se encontró ningún libro con ese título.");
                    }
                    break;

                case 3: // Buscar por ISBN (NUEVO)
                    String isbnBuscar = leerStringNoVacio("ISBN a buscar: ");
                    Libro encontradoISBN = indiceABB.buscarPorISBN(isbnBuscar);
                    if (encontradoISBN != null) {
                        System.out.println("\n🔎 LIBRO ENCONTRADO:");
                        System.out.println("  " + encontradoISBN);
                    } else {
                        System.out.println("❌ No se encontró ningún libro con ese ISBN.");
                    }
                    break;

                case 4: // Eliminar
                    String tituloEliminar = leerStringNoVacio("Título a eliminar: ");
                    Libro libroAEliminar = indiceABB.buscar(tituloEliminar);
                    if (libroAEliminar != null) {
                        System.out.println("\n📖 Libro a eliminar:");
                        System.out.println("  " + libroAEliminar);
                        System.out.print("\n¿Está seguro de eliminar este libro? (S/N): ");
                        String confirmar = scanner.nextLine().trim().toUpperCase();
                        if (confirmar.equals("S")) {
                            indiceABB.eliminar(tituloEliminar);
                        } else {
                            System.out.println("❌ Eliminación cancelada.");
                        }
                    } else {
                        System.out.println("❌ Libro no encontrado.");
                    }
                    break;

                case 5: // Preorden
                    indiceABB.recorridoPreorden();
                    break;

                case 6: // Inorden
                    indiceABB.recorridoInorden();
                    break;

                case 7: // Postorden
                    indiceABB.recorridoPostorden();
                    break;

                case 8: // Estadísticas (NUEVO)
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║          ESTADÍSTICAS DEL ÁRBOL ABB                        ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.println("\n📊 Total de libros en el árbol: " + indiceABB.contarLibros());
                    System.out.println("📚 El árbol está organizado alfabéticamente por título.");
                    System.out.println("🔍 Búsquedas por título: O(log n) en promedio");
                    System.out.println("🔍 Búsquedas por ISBN: O(n) - recorre todo el árbol");
                    break;

                case 9: // Demostración de duplicados (NUEVO)
                    System.out.println("\n═══════════════════════════════════════════════════════════");
                    System.out.println("       🧪 DEMOSTRACIÓN: VALIDACIÓN DE DUPLICADOS");
                    System.out.println("═══════════════════════════════════════════════════════════");

                    System.out.println("\n1️⃣ Insertando libro original:");
                    Libro libro1 = new Libro("TEST-001", "El Principito", "Saint-Exupéry", 1943);
                    indiceABB.insertar(libro1);

                    System.out.println("\n2️⃣ Intentando insertar libro con mismo TÍTULO:");
                    Libro libro2 = new Libro("TEST-002", "El Principito", "Otro Autor", 2000);
                    indiceABB.insertar(libro2);

                    System.out.println("\n3️⃣ Intentando insertar libro con mismo ISBN:");
                    Libro libro3 = new Libro("TEST-001", "Otro Título", "Otro Autor", 2001);
                    indiceABB.insertar(libro3);

                    System.out.println("\n4️⃣ Insertando libro diferente (debe funcionar):");
                    Libro libro4 = new Libro("TEST-003", "Cien Años de Soledad", "García Márquez", 1967);
                    indiceABB.insertar(libro4);

                    System.out.println("\n5️⃣ Contenido actual del árbol:");
                    indiceABB.recorridoInorden();

                    System.out.println("\n✅ Demostración completada.");
                    break;

                case 0:
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void menuAVL() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│  ⚖️  ÁRBOL AVL - BALANCEADO (TAD)       │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  1. Insertar autor (con rotaciones)     │");
            System.out.println("│  2. Buscar autor                        │");
            System.out.println("│  3. Eliminar autor (con balanceo)       │");
            System.out.println("│  4. Buscar autores por prefijo          │");
            System.out.println("│  5. Listar todos los autores            │");
            System.out.println("│  6. Mostrar estadísticas del árbol      │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  7. 🌳 Visualizar árbol (gráfico)       │");
            System.out.println("│  8. 📊 Visualizar árbol (horizontal)    │");
            System.out.println("│  9. 🔍 Info detallada de un nodo        │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  10. Recorrido INORDEN                  │");
            System.out.println("│  11. Recorrido PREORDEN                 │");
            System.out.println("│  12. Recorrido POSTORDEN                │");
            System.out.println("│  13. Demostración de rotaciones         │");
            System.out.println("│  0. Volver al menú principal            │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    String nombreAutor = leerStringNoVacio("Nombre del autor: ");
                    autoresAVL.insertar(nombreAutor);
                    break;
                case 2:
                    String nombreBuscar = leerStringNoVacio("Nombre del autor a buscar: ");
                    boolean encontrado = autoresAVL.buscar(nombreBuscar);
                    System.out.println(encontrado ? "✅ Autor encontrado: " + nombreBuscar : "❌ Autor no encontrado");
                    break;
                case 3:
                    String nombreEliminar = leerStringNoVacio("Nombre del autor a eliminar: ");
                    autoresAVL.eliminar(nombreEliminar);
                    break;
                case 4:
                    String prefijo = leerStringNoVacio("Prefijo a buscar (ej: 'Gar'): ");
                    autoresAVL.buscarPorPrefijo(prefijo);
                    break;
                case 5:
                    autoresAVL.listarAutoresOrdenados();
                    break;
                case 6:
                    autoresAVL.mostrarEstadisticas();
                    break;
                case 7:
                    autoresAVL.visualizarArbol();
                    break;
                case 8:
                    autoresAVL.visualizarHorizontal();
                    break;
                case 9:
                    String nombreInfo = leerStringNoVacio("Nombre del autor para ver detalles: ");
                    autoresAVL.mostrarInfoNodo(nombreInfo);
                    break;
                case 10:
                    autoresAVL.recorridoInorden();
                    break;
                case 11:
                    autoresAVL.recorridoPreorden();
                    break;
                case 12:
                    autoresAVL.recorridoPostorden();
                    break;
                case 13:
                    System.out.println("\n🔄 DEMOSTRACIÓN DE ROTACIONES AVL");
                    System.out.println("════════════════════════════════════");
                    GestionAutoresAVL demoAVL = new GestionAutoresAVL();
                    System.out.println("\n1️⃣ Insertando 'Carlos'...");
                    demoAVL.insertar("Carlos");
                    System.out.println("\n2️⃣ Insertando 'Ana' (causa rotación derecha)...");
                    demoAVL.insertar("Ana");
                    System.out.println("\n3️⃣ Insertando 'Luis' (causa rotación izquierda)...");
                    demoAVL.insertar("Luis");
                    System.out.println("\n4️⃣ Insertando 'Elena' (causa rotación doble)...");
                    demoAVL.insertar("Elena");
                    System.out.println("\n📊 Resultado final del árbol balanceado:");
                    demoAVL.visualizarArbol();
                    break;
                case 0:
                    mostrarMenuPrincipal();
                    break;
                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }


    private static void menuExportacion() {
        int opcion;
        do {
            System.out.println("\n┌─────────────────────────────────────────┐");
            System.out.println("│ EXPORTACIÓN DE REGISTROS BIBLIOGRÁFICOS │");
            System.out.println("├─────────────────────────────────────────┤");
            System.out.println("│  1. Exportar catálogo completo (CSV)    │");
            System.out.println("│  2. Exportar catálogo completo (TXT)    │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  EXPORTACIÓN DE USUARIOS                │");
            System.out.println("│  3. Exportar usuarios (CSV)             │");
            System.out.println("│  4. Exportar usuarios (TXT)             │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  EXPORTACIÓN DE CIRCULACIÓN             │");
            System.out.println("│  5. Exportar préstamos completos (CSV)  │");
            System.out.println("│  6. Exportar préstamos completos (TXT)  │");
            System.out.println("│  7. Exportar circulación actual (CSV)   │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  EXPORTACIÓN DE INVENTARIO              │");
            System.out.println("│  8. Exportar inventario completo        │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  EXPORTACIÓN MASIVA                     │");
            System.out.println("│  9. Exportar TODO (backup completo)     │");
            System.out.println("│  ─────────────────────────────────────  │");
            System.out.println("│  10. Ver ayuda sobre formatos           │");
            System.out.println("│  0.  Volver al menú principal           │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("➤ Opción: ");
            opcion = leerOpcion();

            switch (opcion) {
                case 1: // Catálogo CSV
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         📊 EXPORTAR CATÁLOGO EN FORMATO CSV                ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta1 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo1 = null;

                    if (respuesta1.equals("S")) {
                        nombreArchivo1 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".csv";
                    }

                    System.out.println("\n🔄 Exportando catálogo...");
                    GestorExportacion.exportarCatalogoCSV(catalogoLibros, nombreArchivo1);
                    System.out.println("\n💡 Tip: Los archivos CSV pueden abrirse en Excel o Google Sheets");
                    break;

                case 2: // Catálogo TXT
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         📄 EXPORTAR CATÁLOGO EN FORMATO TXT                ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta2 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo2 = null;

                    if (respuesta2.equals("S")) {
                        nombreArchivo2 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".txt";
                    }

                    System.out.println("\n🔄 Exportando catálogo...");
                    GestorExportacion.exportarCatalogoTXT(catalogoLibros, nombreArchivo2);
                    System.out.println("\n💡 Tip: Los archivos TXT son legibles en cualquier editor de texto");
                    break;

                case 3: // Usuarios CSV
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         👥 EXPORTAR USUARIOS EN FORMATO CSV                ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta3 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo3 = null;

                    if (respuesta3.equals("S")) {
                        nombreArchivo3 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".csv";
                    }

                    System.out.println("\n🔄 Exportando usuarios...");
                    GestorExportacion.exportarUsuariosCSV(gestionUsuarios, nombreArchivo3);
                    break;

                case 4: // Usuarios TXT
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         👥 EXPORTAR USUARIOS EN FORMATO TXT                ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta4 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo4 = null;

                    if (respuesta4.equals("S")) {
                        nombreArchivo4 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".txt";
                    }

                    System.out.println("\n🔄 Exportando usuarios...");
                    GestorExportacion.exportarUsuariosTXT(gestionUsuarios, nombreArchivo4);
                    break;

                case 5: // Préstamos CSV
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         📚 EXPORTAR PRÉSTAMOS EN FORMATO CSV               ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta5 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo5 = null;

                    if (respuesta5.equals("S")) {
                        nombreArchivo5 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".csv";
                    }

                    System.out.println("\n🔄 Exportando préstamos...");
                    GestorExportacion.exportarPrestamosCSV(gestionPrestamos, nombreArchivo5);
                    System.out.println("\n💡 Incluye préstamos activos y devueltos");
                    break;

                case 6: // Préstamos TXT
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         📚 EXPORTAR PRÉSTAMOS EN FORMATO TXT               ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta6 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo6 = null;

                    if (respuesta6.equals("S")) {
                        nombreArchivo6 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".txt";
                    }

                    System.out.println("\n🔄 Exportando préstamos con estadísticas...");
                    GestorExportacion.exportarPrestamosTXT(gestionPrestamos, nombreArchivo6);
                    System.out.println("\n💡 Incluye estadísticas detalladas de circulación");
                    break;

                case 7: // Circulación actual CSV
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         ⏳ EXPORTAR CIRCULACIÓN ACTUAL (CSV)               ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta7 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo7 = null;

                    if (respuesta7.equals("S")) {
                        nombreArchivo7 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".csv";
                    }

                    System.out.println("\n🔄 Exportando préstamos activos...");
                    GestorExportacion.exportarCirculacionActualCSV(gestionPrestamos, nombreArchivo7);
                    System.out.println("\n💡 Solo incluye préstamos que no han sido devueltos");
                    break;

                case 8: // Inventario completo
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         📦 EXPORTAR INVENTARIO COMPLETO                    ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.print("\n¿Desea usar un nombre personalizado? (S/N): ");
                    String respuesta8 = scanner.nextLine().trim().toUpperCase();
                    String nombreArchivo8 = null;

                    if (respuesta8.equals("S")) {
                        nombreArchivo8 = leerStringNoVacio("Nombre del archivo (sin extensión): ") + ".txt";
                    }

                    System.out.println("\n🔄 Generando inventario completo...");
                    GestorExportacion.exportarInventarioCompleto(catalogoLibros, gestionPrestamos, nombreArchivo8);
                    System.out.println("\n💡 Incluye resumen general y detalle por libro");
                    break;

                case 9: // Backup completo
                    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║         💾 BACKUP COMPLETO DEL SISTEMA                     ║");
                    System.out.println("╚════════════════════════════════════════════════════════════╝");
                    System.out.println("\nEsto exportará TODOS los datos del sistema:");
                    System.out.println("  • Catálogo completo de libros");
                    System.out.println("  • Todos los usuarios registrados");
                    System.out.println("  • Historial completo de préstamos");
                    System.out.println("  • Inventario con estadísticas");
                    System.out.print("\n¿Desea continuar? (S/N): ");

                    String confirmarBackup = scanner.nextLine().trim().toUpperCase();

                    if (confirmarBackup.equals("S")) {
                        String timestamp = LocalDateTime.now().format(
                                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
                        );

                        System.out.println("\n🔄 Iniciando backup completo...\n");

                        // Exportar todo
                        boolean exito = true;

                        System.out.println("1/4 Exportando catálogo...");
                        exito &= GestorExportacion.exportarCatalogoCSV(
                                catalogoLibros,
                                "backup_catalogo_" + timestamp + ".csv"
                        );

                        System.out.println("\n2/4 Exportando usuarios...");
                        exito &= GestorExportacion.exportarUsuariosCSV(
                                gestionUsuarios,
                                "backup_usuarios_" + timestamp + ".csv"
                        );

                        System.out.println("\n3/4 Exportando préstamos...");
                        exito &= GestorExportacion.exportarPrestamosCSV(
                                gestionPrestamos,
                                "backup_prestamos_" + timestamp + ".csv"
                        );

                        System.out.println("\n4/4 Generando inventario...");
                        exito &= GestorExportacion.exportarInventarioCompleto(
                                catalogoLibros,
                                gestionPrestamos,
                                "backup_inventario_" + timestamp + ".txt"
                        );

                        if (exito) {
                            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                            System.out.println("║         ✅ BACKUP COMPLETADO EXITOSAMENTE                  ║");
                            System.out.println("╚════════════════════════════════════════════════════════════╝");
                            System.out.println("\n📁 Archivos generados:");
                            System.out.println("   • backup_catalogo_" + timestamp + ".csv");
                            System.out.println("   • backup_usuarios_" + timestamp + ".csv");
                            System.out.println("   • backup_prestamos_" + timestamp + ".csv");
                            System.out.println("   • backup_inventario_" + timestamp + ".txt");
                        } else {
                            System.out.println("\n⚠️ El backup se completó con algunos errores");
                        }
                    } else {
                        System.out.println("❌ Backup cancelado.");
                    }
                    break;

                case 10: // Ayuda
                    mostrarAyudaExportacion();
                    break;

                case 0:
                    System.out.println("\n↩️ Volviendo al menú principal...");
                    mostrarMenuPrincipal();
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 0);
    }
    /**
     * Muestra ayuda sobre los formatos de exportación
     */
    private static void mostrarAyudaExportacion() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         📚 AYUDA: FORMATOS DE EXPORTACIÓN                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.println("\n📄 FORMATO CSV (Comma-Separated Values)");
        System.out.println("─".repeat(60));
        System.out.println("  • Archivos delimitados por comas");
        System.out.println("  • Se pueden abrir en Excel, Google Sheets, LibreOffice");
        System.out.println("  • Ideales para análisis de datos y estadísticas");
        System.out.println("  • Fácil de importar a otras bases de datos");
        System.out.println("  • Formato estándar para intercambio de datos");

        System.out.println("\n📝 FORMATO TXT (Texto plano)");
        System.out.println("─".repeat(60));
        System.out.println("  • Archivos de texto legibles por humanos");
        System.out.println("  • Se pueden abrir en cualquier editor de texto");
        System.out.println("  • Incluyen formato y encabezados decorativos");
        System.out.println("  • Ideales para reportes y documentación");
        System.out.println("  • Incluyen estadísticas y resúmenes");

        System.out.println("\n🎯 USOS RECOMENDADOS");
        System.out.println("─".repeat(60));
        System.out.println("  CSV → Para análisis en Excel y reportes estadísticos");
        System.out.println("  TXT → Para lectura directa y documentación");
        System.out.println("  Backup → Para respaldo completo del sistema");

        System.out.println("\n📂 UBICACIÓN DE ARCHIVOS");
        System.out.println("─".repeat(60));
        System.out.println("  Los archivos se guardan en la carpeta del proyecto");
        System.out.println("  Cada archivo incluye fecha y hora en el nombre");
        System.out.println("  Formato: tipo_YYYYMMDD_HHMMSS.extensión");

        System.out.println("\n💡 CONSEJOS");
        System.out.println("─".repeat(60));
        System.out.println("  • Haga backups regulares (opción 9)");
        System.out.println("  • Use CSV para compartir datos con otros sistemas");
        System.out.println("  • Use TXT para reportes legibles");
        System.out.println("  • Los archivos incluyen validación de caracteres especiales");

        System.out.println("\n" + "═".repeat(60));
        System.out.print("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }




    /**
     * Lee un String no vacío del usuario
     */
    private static String leerStringNoVacio(String mensaje) {
        String input;
        do {
            System.out.print(mensaje);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("❌ Este campo no puede estar vacío. Intente nuevamente.");
            }
        } while (input.isEmpty());
        return input;
    }

    /**
     * Lee un año válido
     */
    private static int leerAnioValido() {
        int anio;
        do {
            System.out.print("Año de publicación (entre -3000 y 2100): ");
            while (!scanner.hasNextInt()) {
                System.out.println("❌ Debe ingresar un número válido.");
                scanner.next();
                System.out.print("Año de publicación: ");
            }
            anio = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            if (anio < -3000 || anio > 2100) {
                System.out.println("❌ Año inválido. Debe estar entre -3000 y 2100.");
            }
        } while (anio < -3000 || anio > 2100);
        return anio;
    }

    /**
     * Crea un libro con validaciones
     */
    private static Libro crearLibroConValidaciones() {
        try {
            String isbn = leerStringNoVacio("ISBN: ");
            String titulo = leerStringNoVacio("Título: ");
            String autor = leerStringNoVacio("Autor: ");
            int anio = leerAnioValido();

            return new Libro(isbn, titulo, autor, anio);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    /**
     * Lee una fecha en formato dd/mm/yyyy y valida que no esté vacía
     */
    private static String leerFechaValida(String mensaje) {
        return leerStringNoVacio(mensaje + " (dd/mm/yyyy): ");
    }
}

