package PilaManual;

public class Pila<T> {
    private Nodo<T> cima;
    private int tamano;

    // Constructor
    public Pila() {
        this.cima = null;
        this.tamano = 0;
    }

    // Metodo para agregar elementos
    public void push(T elemento) {
        Nodo<T> nuevoNodo = new Nodo<>(elemento);

        if (cima != null) {
            nuevoNodo.setSiguiente(cima);
        }

        cima = nuevoNodo;
        tamano++;
    }

    // Metodo para sacar elementos
    public T pop() {
        if (isEmpty()) {
            return null;
        }

        T elementoEliminado = cima.getDato();
        cima = cima.getSiguiente();
        tamano--;

        return elementoEliminado;
    }

    // Ver el elemento de arriba sin sacarlo
    public T peek() {
        if (cima == null) {
            return null;
        }
        return cima.getDato();
    }

    // Verificar si esta vacia
    public boolean isEmpty() {
        if (cima == null) {
            return true;
        } else {
            return false;
        }
    }

    // Obtener el tamaño
    public int size() {
        return tamano;
    }
}