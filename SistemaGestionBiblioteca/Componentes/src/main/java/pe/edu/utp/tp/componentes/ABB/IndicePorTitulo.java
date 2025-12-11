package pe.edu.utp.tp.componentes.ABB;

import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;

public class IndicePorTitulo {
    private NodoArbol raiz;

    public IndicePorTitulo() {
        this.raiz = null;
    }

    // INSERCIÓN con validación de ISBN duplicado
    public void insertar(Libro libro) {
        // Verificar si ya existe un libro con el mismo título
        if (buscar(libro.titulo) != null) {
            System.out.println("❌ Error: Ya existe un libro con el título '" + libro.titulo + "'");
            return;
        }

        // Verificar si ya existe un libro con el mismo ISBN
        if (buscarPorISBN(libro.isbn) != null) {
            System.out.println("❌ Error: Ya existe un libro con el ISBN '" + libro.isbn + "'");
            return;
        }

        raiz = insertarRecursivo(raiz, libro);
        System.out.println("✅ Libro insertado en ABB: " + libro.titulo);
    }

    private NodoArbol insertarRecursivo(NodoArbol nodo, Libro libro) {
        if (nodo == null) {
            return new NodoArbol(libro);
        }

        if (libro.titulo.compareTo(nodo.libro.titulo) < 0) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, libro);
        } else if (libro.titulo.compareTo(nodo.libro.titulo) > 0) {
            nodo.derecha = insertarRecursivo(nodo.derecha, libro);
        }

        return nodo;
    }

    // BÚSQUEDA por título
    public Libro buscar(String titulo) {
        return buscarRecursivo(raiz, titulo);
    }

    private Libro buscarRecursivo(NodoArbol nodo, String titulo) {
        if (nodo == null) {
            return null;
        }

        if (titulo.equalsIgnoreCase(nodo.libro.titulo)) {
            return nodo.libro;
        }

        if (titulo.compareTo(nodo.libro.titulo) < 0) {
            return buscarRecursivo(nodo.izquierda, titulo);
        } else {
            return buscarRecursivo(nodo.derecha, titulo);
        }
    }

    // BÚSQUEDA por ISBN (recorre todo el árbol)
    public Libro buscarPorISBN(String isbn) {
        return buscarPorISBNRecursivo(raiz, isbn);
    }

    private Libro buscarPorISBNRecursivo(NodoArbol nodo, String isbn) {
        if (nodo == null) {
            return null;
        }

        // Verificar el nodo actual
        if (nodo.libro.isbn.equalsIgnoreCase(isbn)) {
            return nodo.libro;
        }

        // Buscar en subárbol izquierdo
        Libro encontradoIzq = buscarPorISBNRecursivo(nodo.izquierda, isbn);
        if (encontradoIzq != null) {
            return encontradoIzq;
        }

        // Buscar en subárbol derecho
        return buscarPorISBNRecursivo(nodo.derecha, isbn);
    }

    // ELIMINACIÓN
    public void eliminar(String titulo) {
        raiz = eliminarRecursivo(raiz, titulo);
        System.out.println("✅ Libro eliminado del ABB.");
    }

    private NodoArbol eliminarRecursivo(NodoArbol nodo, String titulo) {
        if (nodo == null) {
            return null;
        }

        if (titulo.compareTo(nodo.libro.titulo) < 0) {
            nodo.izquierda = eliminarRecursivo(nodo.izquierda, titulo);
        } else if (titulo.compareTo(nodo.libro.titulo) > 0) {
            nodo.derecha = eliminarRecursivo(nodo.derecha, titulo);
        } else {
            // Nodo encontrado
            if (nodo.izquierda == null) {
                return nodo.derecha;
            } else if (nodo.derecha == null) {
                return nodo.izquierda;
            }

            // Nodo con dos hijos
            NodoArbol sucesor = encontrarMinimo(nodo.derecha);
            nodo.libro = sucesor.libro;
            nodo.derecha = eliminarRecursivo(nodo.derecha, sucesor.libro.titulo);
        }

        return nodo;
    }

    private NodoArbol encontrarMinimo(NodoArbol nodo) {
        while (nodo.izquierda != null) {
            nodo = nodo.izquierda;
        }
        return nodo;
    }

    // RECORRIDO PREORDEN
    public void recorridoPreorden() {
        System.out.println("\n--- Recorrido Preorden (ABB) ---");
        preordenRecursivo(raiz);
    }

    private void preordenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            System.out.println(nodo.libro);
            preordenRecursivo(nodo.izquierda);
            preordenRecursivo(nodo.derecha);
        }
    }

    // RECORRIDO INORDEN
    public void recorridoInorden() {
        System.out.println("\n--- Recorrido Inorden (ABB) - Orden Alfabético ---");
        inordenRecursivo(raiz);
    }

    private void inordenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            inordenRecursivo(nodo.izquierda);
            System.out.println(nodo.libro);
            inordenRecursivo(nodo.derecha);
        }
    }

    // RECORRIDO POSTORDEN
    public void recorridoPostorden() {
        System.out.println("\n--- Recorrido Postorden (ABB) ---");
        postordenRecursivo(raiz);
    }

    private void postordenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            postordenRecursivo(nodo.izquierda);
            postordenRecursivo(nodo.derecha);
            System.out.println(nodo.libro);
        }
    }

    // CONTAR LIBROS
    public int contarLibros() {
        return contarLibrosRecursivo(raiz);
    }

    private int contarLibrosRecursivo(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarLibrosRecursivo(nodo.izquierda) + contarLibrosRecursivo(nodo.derecha);
    }

    // VERIFICAR SI EXISTE ISBN
    public boolean existeISBN(String isbn) {
        return buscarPorISBN(isbn) != null;
    }
}