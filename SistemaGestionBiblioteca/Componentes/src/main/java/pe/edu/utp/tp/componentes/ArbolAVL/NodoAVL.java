package pe.edu.utp.tp.componentes.ArbolAVL;

public class NodoAVL {

        String autorNombre; // Usaremos el nombre del autor como clave
        int altura;
        NodoAVL izquierda;
        NodoAVL derecha;

        public NodoAVL(String nombre) {
            this.autorNombre = nombre;
            this.altura = 1; // Un nodo nuevo tiene altura 1
            this.izquierda = null;
            this.derecha = null;
        }
    }

