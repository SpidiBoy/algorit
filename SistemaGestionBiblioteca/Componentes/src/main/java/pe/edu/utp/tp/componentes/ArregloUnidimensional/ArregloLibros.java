package pe.edu.utp.tp.componentes.ArregloUnidimensional;

import pe.edu.utp.tp.componentes.ListaDoblementeEnlazada.Libro;

public class ArregloLibros {
    private Libro[] libros;
    private int tamaño;
    private int capacidad;

    public ArregloLibros(int capacidad) {
        this.capacidad = capacidad;
        this.libros = new Libro[capacidad];
        this.tamaño = 0;
    }

    // INSERCIÓN
    public boolean insertar(Libro libro) {
        if (tamaño >= capacidad) {
            System.out.println("❌ Arreglo lleno. No se puede insertar.");
            return false;
        }

        // Verificar ISBN duplicado
        for (int i = 0; i < tamaño; i++) {
            if (libros[i].isbn.equals(libro.isbn)) {
                System.out.println("❌ Error: Ya existe un libro con ISBN " + libro.isbn);
                return false;
            }
        }
        libros[tamaño] = libro;
        tamaño++;
        System.out.println("✅ Libro insertado en posición " + (tamaño - 1));
        return true;
    }

    // ACTUALIZACIÓN
    public boolean actualizar(int indice, Libro nuevoLibro) {
        if (indice < 0 || indice >= tamaño) {
            System.out.println("❌ Índice inválido.");
            return false;
        }
        libros[indice] = nuevoLibro;
        System.out.println("✅ Libro actualizado en posición " + indice);
        return true;
    }

    // ELIMINACIÓN
    public boolean eliminar(int indice) {
        if (indice < 0 || indice >= tamaño) {
            System.out.println("❌ Índice inválido.");
            return false;
        }
        for (int i = indice; i < tamaño - 1; i++) {
            libros[i] = libros[i + 1];
        }
        libros[tamaño - 1] = null;
        tamaño--;
        System.out.println("✅ Libro eliminado de posición " + indice);
        return true;
    }

    // RECORRIDO
    public void recorrido() {
        if (tamaño == 0) {
            System.out.println("Arreglo vacío.");
            return;
        }
        System.out.println("\n--- Recorrido del Arreglo ---");
        for (int i = 0; i < tamaño; i++) {
            System.out.println("[" + i + "] " + libros[i]);
        }
    }

    // COPIA
    public ArregloLibros copia() {
        ArregloLibros nuevo = new ArregloLibros(capacidad);
        for (int i = 0; i < tamaño; i++) {
            nuevo.insertar(libros[i]);
        }
        System.out.println("✅ Arreglo copiado.");
        return nuevo;
    }

    // COMPARACIÓN
    public boolean comparar(ArregloLibros otro) {
        if (this.tamaño != otro.tamaño) {
            return false;
        }
        for (int i = 0; i < tamaño; i++) {
            if (!this.libros[i].isbn.equals(otro.libros[i].isbn)) {
                return false;
            }
        }
        return true;
    }

    // CLONACIÓN
    public ArregloLibros clonar() {
        ArregloLibros clonado = new ArregloLibros(capacidad);
        for (int i = 0; i < tamaño; i++) {
            Libro libroOriginal = libros[i];
            Libro libroClonado = new Libro(
                    libroOriginal.isbn,
                    libroOriginal.titulo,
                    libroOriginal.autor,
                    libroOriginal.anioPublicacion
            );
            clonado.insertar(libroClonado);
        }
        System.out.println("✅ Arreglo clonado.");
        return clonado;
    }

    // FUSIÓN
    public static ArregloLibros fusion(ArregloLibros arr1, ArregloLibros arr2) {
        ArregloLibros fusionado = new ArregloLibros(arr1.capacidad + arr2.capacidad);
        for (int i = 0; i < arr1.tamaño; i++) {
            fusionado.insertar(arr1.libros[i]);
        }
        for (int i = 0; i < arr2.tamaño; i++) {
            fusionado.insertar(arr2.libros[i]);
        }
        System.out.println("✅ Arreglos fusionados.");
        return fusionado;
    }

    public int getTamaño() { return tamaño; }
}


