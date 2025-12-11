package pe.edu.utp.tp.componentes.ListaEnlazadaSimple;

import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;

public class CatalogoLibros {

    private NodoSimple cabeza;

    public CatalogoLibros() {
        this.cabeza = null;
    }

    // INSERCIÓN al final
    public void insertar(Libro libro) {
        // Validar ISBN duplicado
        if (buscarPorISBN(libro.isbn) != null) {
            System.out.println("❌ Error: Ya existe un libro con ISBN '" + libro.isbn + "'");
            return;
        }

        // Validar título duplicado
        if (buscarPorTitulo(libro.titulo) != null) {
            System.out.println("⚠️  Advertencia: Ya existe un libro con el título '" + libro.titulo + "'");
            System.out.println("   ¿Desea continuar de todas formas? (Podría ser una edición diferente)");
        }

        NodoSimple nuevo = new NodoSimple(libro);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoSimple actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        System.out.println("✅ Libro insertado: " + libro.titulo + " (ISBN: " + libro.isbn + ")");
    }

    // INSERCIÓN al inicio
    public void insertarInicio(Libro libro) {
        // Validaciones
        if (buscarPorISBN(libro.isbn) != null) {
            System.out.println("❌ Error: Ya existe un libro con ISBN '" + libro.isbn + "'");
            return;
        }
        if (buscarPorTitulo(libro.titulo) != null) {
            System.out.println("⚠️  Advertencia: Ya existe un libro con el título '" + libro.titulo + "'");
        }

        // inserción al inicio
        NodoSimple nuevo = new NodoSimple(libro);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            nuevo.siguiente = cabeza; // El nuevo apunta a la antigua cabeza
            cabeza = nuevo;           // Actualizamos la cabeza
        }
        System.out.println("✅ Libro insertado al INICIO: " + libro.titulo);
    }


    // RECORRIDO
    public void recorrido() {
        if (cabeza == null) {
            System.out.println("\n❌ Catálogo vacío.");
            return;
        }
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              CATÁLOGO DE LIBROS                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        NodoSimple actual = cabeza;
        int contador = 1;
        while (actual != null) {
            System.out.println("\n" + contador + ". " + actual.libro);
            actual = actual.siguiente;
            contador++;
        }
        System.out.println("\n📊 Total de libros: " + (contador - 1));
    }

    public boolean eliminarInicio() {
        if (cabeza == null) {
            System.out.println("❌ Lista vacía. No se puede eliminar al inicio.");
            return false;
        }

        // Se guarda el título del libro que se va a eliminar para el mensaje.
        String tituloEliminado = cabeza.libro.titulo;

        // El nuevo inicio es el siguiente del nodo actual de la cabeza.
        cabeza = cabeza.siguiente;

        System.out.println("✅ Eliminado al inicio: " + tituloEliminado);
        return true;
    }

    public boolean eliminarFinal() {
        if (cabeza == null) {
            System.out.println("❌ Lista vacía. No se puede eliminar al final.");
            return false;
        }

        // Caso 1: Solo hay un nodo en la lista
        if (cabeza.siguiente == null) {
            String tituloEliminado = cabeza.libro.titulo;
            cabeza = null; // La lista queda vacía
            System.out.println("✅ Eliminado al final (Único nodo): " + tituloEliminado);
            return true;
        }

        // Caso 2: Más de un nodo
        NodoSimple actual = cabeza;
        // Recorre hasta que 'actual' sea el penúltimo nodo
        while (actual.siguiente.siguiente != null) {
            actual = actual.siguiente;
        }

        String tituloEliminado = actual.siguiente.libro.titulo;
        actual.siguiente = null; // El penúltimo nodo apunta a null, eliminando el último
        System.out.println("✅ Eliminado al final: " + tituloEliminado);
        return true;
    }

    public boolean eliminarEnPosicion(int posicion) {
        if (posicion < 0) {
            System.out.println("❌ Posición inválida: " + posicion + ". Debe ser no negativa.");
            return false;
        }
        if (cabeza == null) {
            System.out.println("❌ Lista vacía. No se puede eliminar en posición " + posicion);
            return false;
        }

        // Caso 1: Eliminación en la posición 0 (es decir, el inicio)
        if (posicion == 0) {
            String tituloEliminado = cabeza.libro.titulo;
            cabeza = cabeza.siguiente;
            System.out.println("✅ Eliminado en Posición " + posicion + ": " + tituloEliminado);
            return true;
        }

        // Caso 2: Eliminación en otra posición (Buscar el nodo anterior)
        NodoSimple temp = cabeza;
        // Iterar hasta el nodo ANTERIOR a la posición deseada
        for (int i = 0; temp != null && i < posicion - 1; i++) {
            temp = temp.siguiente;
        }

        // Si 'temp' es null, la posición es mayor que la longitud de la lista.
        // Si 'temp.siguiente' es null, la posición es la última y 'temp' es el penúltimo.
        if (temp == null || temp.siguiente == null) {
            System.out.println("❌ Posición fuera de los límites de la lista: " + posicion);
            return false;
        }

        // 'temp' es el nodo anterior al que queremos eliminar.
        String tituloEliminado = temp.siguiente.libro.titulo;
        temp.siguiente = temp.siguiente.siguiente; // Salta el nodo a eliminar

        System.out.println("✅ Eliminado en Posición " + posicion + ": " + tituloEliminado);
        return true;
    }

    // ELIMINACIÓN por ISBN
    public void eliminarPorIsb(String isbn) {
        if (cabeza == null) {
            System.out.println("❌ Lista vacía.");
            return;
        }

        if (cabeza.libro.isbn.equalsIgnoreCase(isbn)) {
            cabeza = cabeza.siguiente;
            System.out.println("✅ Libro eliminado (ISBN: " + isbn + ")");
            return;
        }

        NodoSimple actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.libro.isbn.equalsIgnoreCase(isbn)) {
                System.out.println("✅ Libro eliminado: " + actual.siguiente.libro.titulo);
                actual.siguiente = actual.siguiente.siguiente;
                return;
            }
            actual = actual.siguiente;
        }
        System.out.println("❌ Libro no encontrado con ISBN: " + isbn);
    }

    // BÚSQUEDA por ISBN
    public Libro buscarPorISBN(String isbn) {
        NodoSimple actual = cabeza;
        while (actual != null) {
            if (actual.libro.isbn.equalsIgnoreCase(isbn)) {
                return actual.libro;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    // BÚSQUEDA por Título
    public Libro buscarPorTitulo(String titulo) {
        NodoSimple actual = cabeza;
        while (actual != null) {
            if (actual.libro.titulo.equalsIgnoreCase(titulo)) {
                return actual.libro;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    // BÚSQUEDA por Autor
    public void buscarPorAutor(String autor) {
        boolean encontrado = false;
        NodoSimple actual = cabeza;

        System.out.println("\n--- Libros del autor: " + autor + " ---");
        while (actual != null) {
            if (actual.libro.autor.toLowerCase().contains(autor.toLowerCase())) {
                System.out.println("📖 " + actual.libro);
                encontrado = true;
            }
            actual = actual.siguiente;
        }

        if (!encontrado) {
            System.out.println("❌ No se encontraron libros de ese autor.");
        }
    }

    // ORDENAMIENTO por año (Bubble Sort)
    public void ordenarPorAnio() {
        if (cabeza == null || cabeza.siguiente == null) {
            System.out.println("⚠️  No hay suficientes libros para ordenar.");
            return;
        }

        boolean swapeado;
        NodoSimple actual;
        NodoSimple lptr = null;

        do {
            swapeado = false;
            actual = cabeza;

            while (actual.siguiente != lptr) {
                if (actual.libro.anioPublicacion > actual.siguiente.libro.anioPublicacion) {
                    Libro temp = actual.libro;
                    actual.libro = actual.siguiente.libro;
                    actual.siguiente.libro = temp;
                    swapeado = true;
                }
                actual = actual.siguiente;
            }
            lptr = actual;
        } while (swapeado);

        System.out.println("✅ Lista ordenada por año de publicación.");
    }

    // ORDENAMIENTO por título (Bubble Sort) - nueva
    public void ordenarPorTitulo() {
        if (cabeza == null || cabeza.siguiente == null) {
            System.out.println("⚠️  No hay suficientes libros para ordenar.");
            return;
        }

        boolean swapeado;
        NodoSimple actual;
        NodoSimple lptr = null;

        do {
            swapeado = false;
            actual = cabeza;

            while (actual.siguiente != lptr) {
                if (actual.libro.titulo.compareToIgnoreCase(actual.siguiente.libro.titulo) > 0) {
                    Libro temp = actual.libro;
                    actual.libro = actual.siguiente.libro;
                    actual.siguiente.libro = temp;
                    swapeado = true;
                }
                actual = actual.siguiente;
            }
            lptr = actual;
        } while (swapeado);

        System.out.println("✅ Lista ordenada por título alfabéticamente.");
    }

    // CONTAR LIBROS
    public int contarLibros() {
        int contador = 0;
        NodoSimple actual = cabeza;
        while (actual != null) {
            contador++;
            actual = actual.siguiente;
        }
        return contador;
    }



    // VERIFICAR SI ESTÁ VACÍO
    public boolean estaVacio() {
        return cabeza == null;
    }

    public NodoSimple getCabeza() {
        return cabeza;
    }
}