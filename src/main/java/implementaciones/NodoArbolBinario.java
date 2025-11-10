package implementaciones;

public class NodoArbolBinario<T> {
    public T dato;
    public NodoArbolBinario<T> hijoIzq;
    public NodoArbolBinario<T> hijoDer;

    public NodoArbolBinario(T dato) {
        this.dato = dato;
        this.hijoIzq = null;
        this.hijoDer = null;
    }
}
