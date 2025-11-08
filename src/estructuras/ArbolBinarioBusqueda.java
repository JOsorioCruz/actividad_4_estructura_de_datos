package estructuras;

/**
 * Clase que representa un nodo del árbol binario de búsqueda
 */
class NodoArbol {
    int dato;
    NodoArbol izquierdo;
    NodoArbol derecho;

    public NodoArbol(int dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}

/**
 * Implementación de Árbol Binario de Búsqueda
 */
public class ArbolBinarioBusqueda {
    private NodoArbol raiz;

    public ArbolBinarioBusqueda() {
        this.raiz = null;
    }

    /**
     * Método público para insertar un elemento
     */
    public void insertar(int dato) {
        raiz = insertarRecursivo(raiz, dato);
    }

    /**
     * Método recursivo privado para insertar
     */
    private NodoArbol insertarRecursivo(NodoArbol nodo, int dato) {
        // Caso base: posición encontrada
        if (nodo == null) {
            return new NodoArbol(dato);
        }

        // Insertar en subárbol izquierdo o derecho según comparación
        if (dato < nodo.dato) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato);
        } else if (dato > nodo.dato) {
            nodo.derecho = insertarRecursivo(nodo.derecho, dato);
        }

        return nodo;
    }

    /**
     * Método público para buscar un elemento
     */
    public boolean buscar(int dato) {
        return buscarRecursivo(raiz, dato);
    }

    /**
     * Método recursivo privado para buscar
     */
    private boolean buscarRecursivo(NodoArbol nodo, int dato) {
        // Caso base: nodo no existe
        if (nodo == null) {
            return false;
        }

        // Caso base: elemento encontrado
        if (nodo.dato == dato) {
            return true;
        }

        // Buscar en subárbol correspondiente
        return dato < nodo.dato
                ? buscarRecursivo(nodo.izquierdo, dato)
                : buscarRecursivo(nodo.derecho, dato);
    }

    /**
     * Recorrido InOrden (Izquierda-Raíz-Derecha)
     */
    public void recorridoInOrden() {
        System.out.print("InOrden: ");
        inOrdenRecursivo(raiz);
        System.out.println();
    }

    private void inOrdenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            inOrdenRecursivo(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inOrdenRecursivo(nodo.derecho);
        }
    }

    /**
     * Recorrido PreOrden (Raíz-Izquierda-Derecha)
     */
    public void recorridoPreOrden() {
        System.out.print("PreOrden: ");
        preOrdenRecursivo(raiz);
        System.out.println();
    }

    private void preOrdenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preOrdenRecursivo(nodo.izquierdo);
            preOrdenRecursivo(nodo.derecho);
        }
    }

    /**
     * Recorrido PostOrden (Izquierda-Derecha-Raíz)
     */
    public void recorridoPostOrden() {
        System.out.print("PostOrden: ");
        postOrdenRecursivo(raiz);
        System.out.println();
    }

    private void postOrdenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            postOrdenRecursivo(nodo.izquierdo);
            postOrdenRecursivo(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }

    /**
     * Método main para pruebas
     */
    public static void main(String[] args) {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        // Insertar elementos
        System.out.println("=== ÁRBOL BINARIO DE BÚSQUEDA ===\n");
        System.out.println("Insertando elementos: 50, 30, 70, 20, 40, 60, 80");
        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(60);
        arbol.insertar(80);

        // Recorridos
        System.out.println("\n--- Recorridos del árbol ---");
        arbol.recorridoInOrden();
        arbol.recorridoPreOrden();
        arbol.recorridoPostOrden();

        // Búsquedas
        System.out.println("\n--- Búsquedas ---");
        int[] busquedas = {40, 90, 20, 100};
        for (int valor : busquedas) {
            System.out.println("Buscar " + valor + ": " +
                    (arbol.buscar(valor) ? "Encontrado" : "No encontrado"));
        }
    }
}