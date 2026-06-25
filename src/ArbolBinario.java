public class ArbolBinario<T> {
    private Nodo<T> raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public ArbolBinario(Nodo<T> raiz) {
        this.raiz = raiz;
    }

    public Nodo<T> raiz() {
        return raiz;
    }

    public void setRaiz(Nodo<T> raiz) {
        this.raiz = raiz;
    }

    public boolean esVacio() {
        return raiz == null;
    }

    public static <T> Nodo<T> nuevoArbol(Nodo<T> ramaIzqda, T dato, Nodo<T> ramaDcha) {
        return new Nodo<>(ramaIzqda, dato, ramaDcha);
    }

    public boolean contiene(T valor) {
        return contiene(raiz, valor);
    }

    private boolean contiene(Nodo<T> nodo, T valor) {
        if (nodo == null) {
            return false;
        }
        if (valor == null) {
            if (nodo.valorNodo() == null) {
                return true;
            }
        } else if (valor.equals(nodo.valorNodo())) {
            return true;
        }
        return contiene(nodo.subarbolIzdo(), valor) || contiene(nodo.subarbolDcho(), valor);
    }

    public int contarNodos() {
        return contarNodos(raiz);
    }

    private int contarNodos(Nodo<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodos(nodo.subarbolIzdo()) + contarNodos(nodo.subarbolDcho());
    }

    public int contarHojas() {
        return contarHojas(raiz);
    }

    private int contarHojas(Nodo<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        if (nodo.subarbolIzdo() == null && nodo.subarbolDcho() == null) {
            return 1;
        }
        return contarHojas(nodo.subarbolIzdo()) + contarHojas(nodo.subarbolDcho());
    }

    public int altura() {
        return altura(raiz);
    }

    private int altura(Nodo<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        int alturaIzqda = altura(nodo.subarbolIzdo());
        int alturaDcha = altura(nodo.subarbolDcho());
        return 1 + Math.max(alturaIzqda, alturaDcha);
    }

    public void preorden() {
        preorden(raiz);
    }

    public void inorden() {
        inorden(raiz);
    }

    public void postorden() {
        postorden(raiz);
    }

    private void preorden(Nodo<T> nodo) {
        if (nodo != null) {
            System.out.print(nodo.valorNodo() + " ");
            preorden(nodo.subarbolIzdo());
            preorden(nodo.subarbolDcho());
        }
    }

    private void inorden(Nodo<T> nodo) {
        if (nodo != null) {
            inorden(nodo.subarbolIzdo());
            System.out.print(nodo.valorNodo() + " ");
            inorden(nodo.subarbolDcho());
        }
    }

    private void postorden(Nodo<T> nodo) {
        if (nodo != null) {
            postorden(nodo.subarbolIzdo());
            postorden(nodo.subarbolDcho());
            System.out.print(nodo.valorNodo() + " ");
        }
    }
}
