package implementaciones;

import java.util.EmptyStackException;

public class LinkedListStack<T> {
    private Nodo<T> tope; // Nodo superior de la pila
    private int size;

    // Clase interna para los nodos
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    public LinkedListStack() {
        tope = null;
        size = 0;
    }

    // Inserta un elemento en la pila
    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
        size++;
    }

    // Quita y devuelve el elemento superior
    public T pop() {
        if (empty()) {
            throw new EmptyStackException();
        }
        T dato = tope.dato;
        tope = tope.siguiente;
        size--;
        return dato;
    }

    // Devuelve el elemento superior sin quitarlo
    public T peek() {
        if (empty()) {
            throw new EmptyStackException();
        }
        return tope.dato;
    }

    // Devuelve true si la pila está vacía
    public boolean empty() {
        return tope == null;
    }

    // Devuelve el tamaño actual de la pila
    public int size() {
        return size;
    }
}
