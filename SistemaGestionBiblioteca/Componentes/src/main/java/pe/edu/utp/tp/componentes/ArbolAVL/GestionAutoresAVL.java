package pe.edu.utp.tp.componentes.ArbolAVL;

public class GestionAutoresAVL {
    private NodoAVL raiz;

    public GestionAutoresAVL() {
        this.raiz = null;
    }

    // Obtener altura de un nodo
    private int altura(NodoAVL nodo) {
        if (nodo == null) {
            return 0;
        }
        return nodo.altura;
    }

    // Obtener balance de un nodo
    private int obtenerBalance(NodoAVL nodo) {
        if (nodo == null) {
            return 0;
        }
        return altura(nodo.izquierda) - altura(nodo.derecha);
    }

    // Función auxiliar para obtener el máximo
    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // ROTACIÓN DERECHA
    private NodoAVL rotarDerecha(NodoAVL y) {
        NodoAVL x = y.izquierda;
        NodoAVL T2 = x.derecha;

        // Realizar rotación
        x.derecha = y;
        y.izquierda = T2;

        // Actualizar alturas
        y.altura = max(altura(y.izquierda), altura(y.derecha)) + 1;
        x.altura = max(altura(x.izquierda), altura(x.derecha)) + 1;

        System.out.println("🔄 Rotación Derecha realizada en: " + y.autorNombre);
        return x;
    }

    // ROTACIÓN IZQUIERDA
    private NodoAVL rotarIzquierda(NodoAVL x) {
        NodoAVL y = x.derecha;
        NodoAVL T2 = y.izquierda;

        // Realizar rotación
        y.izquierda = x;
        x.derecha = T2;

        // Actualizar alturas
        x.altura = max(altura(x.izquierda), altura(x.derecha)) + 1;
        y.altura = max(altura(y.izquierda), altura(y.derecha)) + 1;

        System.out.println("🔄 Rotación Izquierda realizada en: " + x.autorNombre);
        return y;
    }

    // INSERCIÓN
    public void insertar(String nombre) {
        raiz = insertarRecursivo(raiz, nombre);
        System.out.println("✅ Autor insertado en AVL: " + nombre);
    }

    private NodoAVL insertarRecursivo(NodoAVL nodo, String nombre) {
        // Inserción normal de BST
        if (nodo == null) {
            return new NodoAVL(nombre);
        }

        if (nombre.compareTo(nodo.autorNombre) < 0) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, nombre);
        } else if (nombre.compareTo(nodo.autorNombre) > 0) {
            nodo.derecha = insertarRecursivo(nodo.derecha, nombre);
        } else {
            return nodo; // No se permiten duplicados
        }

        // Actualizar altura del nodo actual
        nodo.altura = 1 + max(altura(nodo.izquierda), altura(nodo.derecha));

        // Obtener balance
        int balance = obtenerBalance(nodo);

        // Casos de desbalanceo

        // Caso Izquierda-Izquierda
        if (balance > 1 && nombre.compareTo(nodo.izquierda.autorNombre) < 0) {
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Derecha
        if (balance < -1 && nombre.compareTo(nodo.derecha.autorNombre) > 0) {
            return rotarIzquierda(nodo);
        }

        // Caso Izquierda-Derecha
        if (balance > 1 && nombre.compareTo(nodo.izquierda.autorNombre) > 0) {
            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Izquierda
        if (balance < -1 && nombre.compareTo(nodo.derecha.autorNombre) < 0) {
            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    // ELIMINACIÓN
    public void eliminar(String nombre) {
        raiz = eliminarRecursivo(raiz, nombre);
        System.out.println("✅ Autor eliminado del AVL.");
    }

    private NodoAVL eliminarRecursivo(NodoAVL nodo, String nombre) {
        // Eliminación normal de BST
        if (nodo == null) {
            return null;
        }

        if (nombre.compareTo(nodo.autorNombre) < 0) {
            nodo.izquierda = eliminarRecursivo(nodo.izquierda, nombre);
        } else if (nombre.compareTo(nodo.autorNombre) > 0) {
            nodo.derecha = eliminarRecursivo(nodo.derecha, nombre);
        } else {
            // Nodo encontrado
            if (nodo.izquierda == null || nodo.derecha == null) {
                NodoAVL temp = null;
                if (temp == nodo.izquierda) {
                    temp = nodo.derecha;
                } else {
                    temp = nodo.izquierda;
                }

                if (temp == null) {
                    temp = nodo;
                    nodo = null;
                } else {
                    nodo = temp;
                }
            } else {
                NodoAVL temp = encontrarMinimo(nodo.derecha);
                nodo.autorNombre = temp.autorNombre;
                nodo.derecha = eliminarRecursivo(nodo.derecha, temp.autorNombre);
            }
        }

        if (nodo == null) {
            return null;
        }

        // Actualizar altura
        nodo.altura = max(altura(nodo.izquierda), altura(nodo.derecha)) + 1;

        // Obtener balance
        int balance = obtenerBalance(nodo);

        // Casos de desbalanceo

        // Caso Izquierda-Izquierda
        if (balance > 1 && obtenerBalance(nodo.izquierda) >= 0) {
            return rotarDerecha(nodo);
        }

        // Caso Izquierda-Derecha
        if (balance > 1 && obtenerBalance(nodo.izquierda) < 0) {
            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Derecha
        if (balance < -1 && obtenerBalance(nodo.derecha) <= 0) {
            return rotarIzquierda(nodo);
        }

        // Caso Derecha-Izquierda
        if (balance < -1 && obtenerBalance(nodo.derecha) > 0) {
            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    private NodoAVL encontrarMinimo(NodoAVL nodo) {
        while (nodo.izquierda != null) {
            nodo = nodo.izquierda;
        }
        return nodo;
    }

    // RECORRIDO INORDEN
    public void recorridoInorden() {
        System.out.println("\n--- Recorrido Inorden (AVL) ---");
        inordenRecursivo(raiz);
    }

    private void inordenRecursivo(NodoAVL nodo) {
        if (nodo != null) {
            inordenRecursivo(nodo.izquierda);
            int balance = obtenerBalance(nodo);
            String balanceStr = balance > 0 ? "+" + balance : "" + balance;
            System.out.println("Autor: " + nodo.autorNombre +
                    " | Altura: " + nodo.altura +
                    " | Balance: " + balanceStr +
                    " " + obtenerEstadoBalance(balance));
            inordenRecursivo(nodo.derecha);
        }
    }

    private String obtenerEstadoBalance(int balance) {
        if (balance > 1)
            return "⚠️ Desbalanceado Izq";
        if (balance < -1)
            return "⚠️ Desbalanceado Der";
        if (balance == 0)
            return "✅ Perfectamente balanceado";
        return "✅ Balanceado";
    }

    // RECORRIDO PREORDEN
    public void recorridoPreorden() {
        System.out.println("\n--- Recorrido Preorden (AVL) ---");
        preordenRecursivo(raiz);
    }

    private void preordenRecursivo(NodoAVL nodo) {
        if (nodo != null) {
            System.out.println("Autor: " + nodo.autorNombre + " (Altura: " + nodo.altura + ")");
            preordenRecursivo(nodo.izquierda);
            preordenRecursivo(nodo.derecha);
        }
    }

    // RECORRIDO POSTORDEN
    public void recorridoPostorden() {
        System.out.println("\n--- Recorrido Postorden (AVL) ---");
        postordenRecursivo(raiz);
    }

    private void postordenRecursivo(NodoAVL nodo) {
        if (nodo != null) {
            postordenRecursivo(nodo.izquierda);
            postordenRecursivo(nodo.derecha);
            System.out.println("Autor: " + nodo.autorNombre + " (Altura: " + nodo.altura + ")");
        }
    }

    // BÚSQUEDA DE AUTOR
    public boolean buscar(String nombre) {
        return buscarRecursivo(raiz, nombre) != null;
    }

    private NodoAVL buscarRecursivo(NodoAVL nodo, String nombre) {
        if (nodo == null) {
            return null;
        }

        if (nombre.equalsIgnoreCase(nodo.autorNombre)) {
            return nodo;
        }

        if (nombre.compareToIgnoreCase(nodo.autorNombre) < 0) {
            return buscarRecursivo(nodo.izquierda, nombre);
        } else {
            return buscarRecursivo(nodo.derecha, nombre);
        }
    }

    // ESTADÍSTICAS DEL ÁRBOL
    public void mostrarEstadisticas() {
        System.out.println("\n--- Estadísticas del Árbol AVL ---");
        System.out.println("📊 Total de autores: " + contarAutores());
        System.out.println("📏 Altura del árbol: " + altura(raiz));
        System.out.println("⚖️  Factor de balance de la raíz: " + obtenerBalance(raiz));
    }

    public int contarAutores() {
        return contarNodos(raiz);
    }

    private int contarNodos(NodoAVL nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodos(nodo.izquierda) + contarNodos(nodo.derecha);
    }

    // BÚSQUEDA POR PREFIJO
    public void buscarPorPrefijo(String prefijo) {
        System.out.println("\n--- Autores que empiezan con '" + prefijo + "' ---");
        buscarPorPrefijoRecursivo(raiz, prefijo.toLowerCase());
    }

    private void buscarPorPrefijoRecursivo(NodoAVL nodo, String prefijo) {
        if (nodo != null) {
            buscarPorPrefijoRecursivo(nodo.izquierda, prefijo);
            if (nodo.autorNombre.toLowerCase().startsWith(prefijo)) {
                System.out.println("✅ " + nodo.autorNombre);
            }
            buscarPorPrefijoRecursivo(nodo.derecha, prefijo);
        }
    }

    // LISTAR TODOS LOS AUTORES ORDENADOS
    public void listarAutoresOrdenados() {
        System.out.println("\n--- Lista Completa de Autores (Ordenado Alfabéticamente) ---");
        listarRecursivo(raiz, 1);
    }

    private int listarRecursivo(NodoAVL nodo, int contador) {
        if (nodo != null) {
            contador = listarRecursivo(nodo.izquierda, contador);
            System.out.println(contador + ". " + nodo.autorNombre);
            contador++;
            contador = listarRecursivo(nodo.derecha, contador);
        }
        return contador;
    }

    // VISUALIZACIÓN GRÁFICA DEL ÁRBOL
    public void visualizarArbol() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          VISUALIZACIÓN DEL ÁRBOL AVL BALANCEADO            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        if (raiz == null) {
            System.out.println("\n❌ El árbol está vacío");
            return;
        }

        System.out.println("\n📊 Leyenda:");
        System.out.println("   [Nombre] (H:altura, B:balance)");
        System.out.println("   ├── Hijo izquierdo");
        System.out.println("   └── Hijo derecho");
        System.out.println();

        visualizarNodo(raiz, "", true);

        System.out.println("\n📈 Información del árbol:");
        System.out.println("   • Altura total: " + altura(raiz));
        System.out.println("   • Total de nodos: " + contarAutores());
        System.out.println("   • Balance de raíz: " + obtenerBalance(raiz));
    }

    private void visualizarNodo(NodoAVL nodo, String prefijo, boolean esUltimo) {
        if (nodo == null)
            return;

        // Imprimir el nodo actual
        System.out.print(prefijo);
        System.out.print(esUltimo ? "└── " : "├── ");

        int balance = obtenerBalance(nodo);
        String balanceIndicador = obtenerIndicadorBalance(balance);

        System.out.println("[" + nodo.autorNombre + "] " +
                balanceIndicador +
                " (H:" + nodo.altura + ", B:" + balance + ")");

        // Preparar prefijo para hijos
        String nuevoPrefijo = prefijo + (esUltimo ? "    " : "│   ");

        // Verificar si hay hijos
        boolean tieneIzq = nodo.izquierda != null;
        boolean tieneDer = nodo.derecha != null;

        // Imprimir hijo izquierdo
        if (tieneIzq) {
            visualizarNodo(nodo.izquierda, nuevoPrefijo, !tieneDer);
        }

        // Imprimir hijo derecho
        if (tieneDer) {
            visualizarNodo(nodo.derecha, nuevoPrefijo, true);
        }
    }

    private String obtenerIndicadorBalance(int balance) {
        if (balance > 1)
            return "⚠️"; // Desbalanceado a la izquierda
        if (balance < -1)
            return "⚠️"; // Desbalanceado a la derecha
        if (balance == 0)
            return "⚖️"; // Perfectamente balanceado
        if (balance > 0)
            return "◀️"; // Inclinado a la izquierda
        return "▶️"; // Inclinado a la derecha
    }

    // VISUALIZACIÓN HORIZONTAL SIMPLIFICADA
    public void visualizarHorizontal() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("        VISTA HORIZONTAL DEL ÁRBOL AVL");
        System.out.println("═══════════════════════════════════════════════════════════");

        if (raiz == null) {
            System.out.println("\n❌ El árbol está vacío");
            return;
        }

        System.out.println("\n(Los niveles más altos están a la derecha)\n");
        visualizarHorizontalRecursivo(raiz, 0);
    }

    private void visualizarHorizontalRecursivo(NodoAVL nodo, int nivel) {
        if (nodo == null)
            return;

        // Primero el subárbol derecho (arriba en la visualización)
        visualizarHorizontalRecursivo(nodo.derecha, nivel + 1);

        // Imprimir el nodo actual con indentación
        for (int i = 0; i < nivel; i++) {
            System.out.print("        ");
        }

        int balance = obtenerBalance(nodo);
        String balanceColor = obtenerColorBalance(balance);

        System.out.println(balanceColor + nodo.autorNombre +
                " [H:" + nodo.altura + " B:" + balance + "]");

        // Luego el subárbol izquierdo (abajo en la visualización)
        visualizarHorizontalRecursivo(nodo.izquierda, nivel + 1);
    }

    private String obtenerColorBalance(int balance) {
        if (Math.abs(balance) > 1)
            return "⚠️ ";
        if (balance == 0)
            return "✅ ";
        return "🔵 ";
    }

    // MOSTRAR INFORMACIÓN DETALLADA DE UN NODO
    public void mostrarInfoNodo(String nombre) {
        NodoAVL nodo = buscarRecursivo(raiz, nombre);

        if (nodo == null) {
            System.out.println("\n❌ Autor no encontrado: " + nombre);
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              INFORMACIÓN DETALLADA DEL NODO                ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n📝 Autor: " + nodo.autorNombre);
        System.out.println("📏 Altura: " + nodo.altura);

        int balance = obtenerBalance(nodo);
        System.out.println("⚖️  Balance: " + balance + " " + obtenerEstadoBalance(balance));

        System.out.println("\n🌳 Subárboles:");
        System.out.println("   • Izquierdo: "
                + (nodo.izquierda != null ? nodo.izquierda.autorNombre + " (H:" + nodo.izquierda.altura + ")"
                        : "null"));
        System.out.println("   • Derecho: "
                + (nodo.derecha != null ? nodo.derecha.autorNombre + " (H:" + nodo.derecha.altura + ")" : "null"));

        System.out.println("\n📊 Alturas de subárboles:");
        System.out.println("   • Altura izquierda: " + altura(nodo.izquierda));
        System.out.println("   • Altura derecha: " + altura(nodo.derecha));
        System.out.println("   • Diferencia (balance): " + balance);
    }
}
