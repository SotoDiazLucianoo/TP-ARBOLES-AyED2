public class Nodo<T> {
    private T dato;
    private Nodo<T> izdo;
    private Nodo<T> dcho;

    public Nodo(T valor) {
        dato = valor;
        izdo = null;
        dcho = null;
    }

    public Nodo(Nodo<T> ramaIzdo, T valor, Nodo<T> ramaDcho) {
        this(valor);
        izdo = ramaIzdo;
        dcho = ramaDcho;
    }

    public T valorNodo() {
        return dato;
    }

    public Nodo<T> subarbolIzdo() {
        return izdo;
    }

    public Nodo<T> subarbolDcho() {
        return dcho;
    }

    public void nuevoValor(T valor) {
        dato = valor;
    }

    public void ramaIzdo(Nodo<T> nodo) {
        izdo = nodo;
    }

    public void ramaDcho(Nodo<T> nodo) {
        dcho = nodo;
    }
}
