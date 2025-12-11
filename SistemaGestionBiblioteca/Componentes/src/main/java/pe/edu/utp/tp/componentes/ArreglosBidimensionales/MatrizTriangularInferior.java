package pe.edu.utp.tp.componentes.ArreglosBidimensionales;

public class MatrizTriangularInferior {
    private int[] datos;
    private int n; // tamaño de la matriz nxn

    public MatrizTriangularInferior(int n) {
        this.n = n;
        this.datos = new int[(n * (n + 1)) / 2];
    }

    private int obtenerIndice(int i, int j) {
        if (i < j) return -1; // Elemento fuera de la triangular inferior
        return (i * (i + 1)) / 2 + j;
    }

    public void establecer(int i, int j, int valor) {
        int indice = obtenerIndice(i, j);
        if (indice != -1) {
            datos[indice] = valor;
        }
    }

    public int obtener(int i, int j) {
        int indice = obtenerIndice(i, j);
        return (indice != -1) ? datos[indice] : 0;
    }

    public void mostrar() {
        System.out.println("\n--- Matriz Triangular Inferior ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(obtener(i, j) + "\t");
            }
            System.out.println();
        }
    }
}

