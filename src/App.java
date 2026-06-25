public class App {
    public static void main(String[] args) {
        Nodo<String> nodoD = new Nodo<>("D");
        Nodo<String> nodoE = new Nodo<>("E");
        Nodo<String> nodoF = new Nodo<>("F");
        Nodo<String> nodoB = new Nodo<>(nodoD, "B", nodoE);
        Nodo<String> nodoC = new Nodo<>(null, "C", nodoF);
        Nodo<String> raiz = new Nodo<>(nodoB, "A", nodoC);

        ArbolBinario<String> arbol = new ArbolBinario<>(raiz);

        System.out.println("Recorrido en preorden:");
        arbol.preorden();
        System.out.println();

        System.out.println("Recorrido en inorden:");
        arbol.inorden();
        System.out.println();

        System.out.println("Recorrido en postorden:");
        arbol.postorden();
        System.out.println();

        System.out.println("Altura del árbol: " + arbol.altura());
        System.out.println("Cantidad de nodos: " + arbol.contarNodos());
        System.out.println("Cantidad de hojas: " + arbol.contarHojas());
        System.out.println("Contiene 'E'?: " + arbol.contiene("E"));
        System.out.println("Contiene 'Z'?: " + arbol.contiene("Z"));
    }
}
