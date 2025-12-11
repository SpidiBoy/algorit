package pe.edu.utp.tp.componentes.ArreglosBidimensionales;

public class MatrizTridiagonal {
    private int[] datos;
    private int n;

    public MatrizTridiagonal(int n) {
        this.n = n;
        this.datos = new int[3 * n - 2];
    }

    private int obtenerIndice(int i, int j) {
        if (Math.abs(i - j) > 1) return -1;
        if (i == j) return 2 * i;
        if (i == j - 1) return 2 * i + 1;
        if (i == j + 1) return 2 * j;
        return -1;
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
        System.out.println("\n--- Matriz Tridiagonal ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(obtener(i, j) + "\t");
            }
            System.out.println();
        }
    }
}

