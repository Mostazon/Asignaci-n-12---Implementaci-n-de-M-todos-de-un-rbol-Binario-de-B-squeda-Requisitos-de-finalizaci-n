package implementaciones;

import interfaces.ITreeIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BinaryTree<T> extends BinaryTreeComun<T> implements  ITreeIterator<T> {
    class InorderIterator implements Iterator<T>{
        private LinkedListStack<NodoArbolBinario<T>> pilaNodos;
        private NodoArbolBinario<T> nodoActual;

        public InorderIterator() {
            pilaNodos = new LinkedListStack<>();
            nodoActual = raiz;

            pushSubArbolIzquierdo(nodoActual);
        }

        private void pushSubArbolIzquierdo(NodoArbolBinario<T> nodoActual) {
            while(nodoActual != null) {
                pilaNodos.push(nodoActual);
                nodoActual = nodoActual.hijoIzq;
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaNodos.empty();
        }

        @Override
        public T next() {
            NodoArbolBinario<T> nodoSig = null;

            if(!pilaNodos.empty()) {
                nodoSig = pilaNodos.pop();
                pushSubArbolIzquierdo(nodoSig.hijoDer);
            }

            else throw new NoSuchElementException();
            return nodoSig.dato;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public BinaryTree(T datoRaiz) {
        raiz = new NodoArbolBinario(datoRaiz);
    }

    public BinaryTree(T datoRaiz, BinaryTree<T> arbolIzq,
                      BinaryTree<T> arbolDer) {
        setTree(datoRaiz, arbolIzq, arbolDer);
    }

    private void setTree(T datoRaiz, BinaryTree<T> arbolIzq,
                         BinaryTree<T> arbolDer) {
        raiz = new NodoArbolBinario(datoRaiz);
        if ((arbolIzq != null) && !arbolIzq.empty()) {
            raiz.hijoIzq = copy(arbolIzq.raiz);
        }
        if ((arbolDer != null) && !arbolDer.empty()) {
            raiz.hijoDer = copy(arbolDer.raiz);
        }
    }

    private NodoArbolBinario<T> copy(NodoArbolBinario<T> nodo) {
        NodoArbolBinario<T> nuevoNodo = new NodoArbolBinario<>(nodo.dato);
        if (nodo.hijoIzq != null) {
            nuevoNodo.hijoIzq = copy(nodo.hijoIzq);
        }
        if (nodo.hijoDer != null) {
            nuevoNodo.hijoDer = copy(nodo.hijoDer);
        }
        return nuevoNodo;
    }

    @Override
    public Iterator<T> getInorderIterator() {
        return new InorderIterator();
    }

    @Override
    public Iterator<T> getPreorderIterator() {
        return new PreorderIterator();
    }

    @Override
    public Iterator<T> getPostorderIterator() {
        return new PostorderIterator();
    }

    class PreorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> stack = new Stack<>();

        public PreorderIterator() {
            if (raiz != null) stack.push(raiz);
        }

        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public T next() {
            NodoArbolBinario<T> nodo = stack.pop();
            if (nodo.hijoDer != null) stack.push(nodo.hijoDer);
            if (nodo.hijoIzq != null) stack.push(nodo.hijoIzq);
            return nodo.dato;
        }
    }

    class PostorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> stack1 = new Stack<>();
        private Stack<NodoArbolBinario<T>> stack2 = new Stack<>();

        public PostorderIterator() {
            if (raiz != null) stack1.push(raiz);
            while (!stack1.isEmpty()) {
                NodoArbolBinario<T> nodo = stack1.pop();
                stack2.push(nodo);
                if (nodo.hijoIzq != null) stack1.push(nodo.hijoIzq);
                if (nodo.hijoDer != null) stack1.push(nodo.hijoDer);
            }
        }

        @Override
        public boolean hasNext() {
            return !stack2.isEmpty();
        }

        @Override
        public T next() {
            return stack2.pop().dato;
        }
    }

    public String toStringInOrder() {
        Iterator<T> iter = getInorderIterator();
        String s = "[";
        if(iter.hasNext()) {
            s += iter.next();
            while(iter.hasNext())
                s += ", " +iter.next();
        }
        s += "]";
        return s;
    }
}