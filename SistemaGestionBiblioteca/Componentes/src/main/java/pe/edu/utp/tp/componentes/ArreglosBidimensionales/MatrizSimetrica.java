package pe.edu.utp.tp.componentes.ArreglosBidimensionales;

public class MatrizSimetrica {
    private int[] datos;
    private int n;

    public MatrizSimetrica(int n) {
        this.n = n;
        this.datos = new int[(n * (n + 1)) / 2];
    }

    private int obtenerIndice(int i, int j) {
        if (i >= j) {
            return (i * (i + 1)) / 2 + j;
        } else {
            return (j * (j + 1)) / 2 + i;
        }
    }

    public void establecer(int i, int j, int valor) {
        datos[obtenerIndice(i, j)] = valor;
    }

    public int obtener(int i, int j) {
        return datos[obtenerIndice(i, j)];
    }

    public void mostrar() {
        System.out.println("\n--- Matriz Simétrica ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(obtener(i, j) + "\t");
            }
            System.out.println();
        }
    }
}
