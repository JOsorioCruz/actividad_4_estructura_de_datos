package estructuras;

/**
 * Nodo para Árbol AVL
 */
class NodoAVL {
    int dato;
    int altura;
    NodoAVL izquierdo;
    NodoAVL derecho;

    public NodoAVL(int dato) {
        this.dato = dato;
        this.altura = 1;
        this.izquierdo = null;
        this.derecho = null;
    }
}

/**
 * Implementación de Árbol AVL (Balanceado automáticamente)
 */
public class ArbolAVL {
    private NodoAVL raiz;

    public ArbolAVL() {
        this.raiz = null;
    }

    /**
     * Obtiene la altura de un nodo
     */
    private int altura(NodoAVL nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    /**
     * Calcula el factor de balance de un nodo
     */
    private int factorBalance(NodoAVL nodo) {
        return nodo == null ? 0 : altura(nodo.izquierdo) - altura(nodo.derecho);
    }

    /**
     * Actualiza la altura de un nodo
     */
    private void actualizarAltura(NodoAVL nodo) {
        if (nodo != null) {
            nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
        }
    }

    /**
     * Rotación simple a la derecha
     */
    private NodoAVL rotarDerecha(NodoAVL y) {
        NodoAVL x = y.izquierdo;
        NodoAVL T2 = x.derecho;

        // Realizar rotación
        x.derecho = y;
        y.izquierdo = T2;

        // Actualizar alturas
        actualizarAltura(y);
        actualizarAltura(x);

        return x;
    }

    /**
     * Rotación simple a la izquierda
     */
    private NodoAVL rotarIzquierda(NodoAVL x) {
        NodoAVL y = x.derecho;
        NodoAVL T2 = y.izquierdo;

        // Realizar rotación
        y.izquierdo = x;
        x.derecho = T2;

        // Actualizar alturas
        actualizarAltura(x);
        actualizarAltura(y);

        return y;
    }

    /**
     * Método público para insertar
     */
    public void insertar(int dato) {
        raiz = insertarRecursivo(raiz, dato);
    }

    /**
     * Método recursivo para insertar y balancear
     */
    private NodoAVL insertarRecursivo(NodoAVL nodo, int dato) {
        // 1. Inserción normal de BST
        if (nodo == null) {
            return new NodoAVL(dato);
        }

        if (dato < nodo.dato) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato);
        } else if (dato > nodo.dato) {
            nodo.derecho = insertarRecursivo(nodo.derecho, dato);
        } else {
            return nodo; // No se permiten duplicados
        }

        // 2. Actualizar altura del nodo ancestro
        actualizarAltura(nodo);

        // 3. Obtener factor de balance
        int balance = factorBalance(nodo);

        // 4. Si el nodo está desbalanceado, hay 4 casos

        // Caso Izquierda-Izquierda
        if (balance > 1 && dato < nodo.izquierdo.dato) {
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Derecha
        if (balance < -1 && dato > nodo.derecho.dato) {
            return rotarIzquierda(nodo);
        }

        // Caso Izquierda-Derecha
        if (balance > 1 && dato > nodo.izquierdo.dato) {
            nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Izquierda
        if (balance < -1 && dato < nodo.derecho.dato) {
            nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    /**
     * Encuentra el nodo con el valor mínimo
     */
    private NodoAVL nodoMinimo(NodoAVL nodo) {
        NodoAVL actual = nodo;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual;
    }

    /**
     * Método público para eliminar
     */
    public void eliminar(int dato) {
        raiz = eliminarRecursivo(raiz, dato);
    }

    /**
     * Método recursivo para eliminar y balancear
     */
    private NodoAVL eliminarRecursivo(NodoAVL nodo, int dato) {
        // 1. Eliminación normal de BST
        if (nodo == null) {
            return nodo;
        }

        if (dato < nodo.dato) {
            nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, dato);
        } else if (dato > nodo.dato) {
            nodo.derecho = eliminarRecursivo(nodo.derecho, dato);
        } else {
            // Nodo con un hijo o sin hijos
            if (nodo.izquierdo == null || nodo.derecho == null) {
                NodoAVL temp = (nodo.izquierdo != null) ? nodo.izquierdo : nodo.derecho;

                if (temp == null) {
                    nodo = null;
                } else {
                    nodo = temp;
                }
            } else {
                // Nodo con dos hijos: obtener sucesor inorden
                NodoAVL temp = nodoMinimo(nodo.derecho);
                nodo.dato = temp.dato;
                nodo.derecho = eliminarRecursivo(nodo.derecho, temp.dato);
            }
        }

        if (nodo == null) {
            return nodo;
        }

        // 2. Actualizar altura
        actualizarAltura(nodo);

        // 3. Obtener factor de balance
        int balance = factorBalance(nodo);

        // 4. Balancear el árbol si está desbalanceado

        // Caso Izquierda-Izquierda
        if (balance > 1 && factorBalance(nodo.izquierdo) >= 0) {
            return rotarDerecha(nodo);
        }

        // Caso Izquierda-Derecha
        if (balance > 1 && factorBalance(nodo.izquierdo) < 0) {
            nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Derecha
        if (balance < -1 && factorBalance(nodo.derecho) <= 0) {
            return rotarIzquierda(nodo);
        }

        // Caso Derecha-Izquierda
        if (balance < -1 && factorBalance(nodo.derecho) > 0) {
            nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    /**
     * Buscar un elemento
     */
    public boolean buscar(int dato) {
        return buscarRecursivo(raiz, dato);
    }

    private boolean buscarRecursivo(NodoAVL nodo, int dato) {
        if (nodo == null) {
            return false;
        }

        if (nodo.dato == dato) {
            return true;
        }

        return dato < nodo.dato
                ? buscarRecursivo(nodo.izquierdo, dato)
                : buscarRecursivo(nodo.derecho, dato);
    }

    /**
     * Recorrido InOrden
     */
    public void recorridoInOrden() {
        System.out.print("InOrden: ");
        inOrdenRecursivo(raiz);
        System.out.println();
    }

    private void inOrdenRecursivo(NodoAVL nodo) {
        if (nodo != null) {
            inOrdenRecursivo(nodo.izquierdo);
            System.out.print(nodo.dato + "(h:" + nodo.altura + ") ");
            inOrdenRecursivo(nodo.derecho);
        }
    }

    /**
     * Muestra información del árbol
     */
    public void mostrarInfo() {
        System.out.println("Altura del árbol: " + altura(raiz));
        System.out.println("Factor de balance de la raíz: " + factorBalance(raiz));
        System.out.println("Está balanceado: " + estaBalanceado());
    }

    /**
     * Verifica si el árbol está balanceado
     */
    private boolean estaBalanceado() {
        return verificarBalance(raiz);
    }

    private boolean verificarBalance(NodoAVL nodo) {
        if (nodo == null) {
            return true;
        }

        int balance = Math.abs(factorBalance(nodo));

        return balance <= 1 && verificarBalance(nodo.izquierdo) && verificarBalance(nodo.derecho);
    }

    /**
     * Método main para pruebas
     */
    public static void main(String[] args) {
        System.out.println("=== ÁRBOL AVL (AUTOBALANCEABLE) ===\n");

        ArbolAVL arbol = new ArbolAVL();

        // Insertar elementos
        System.out.println("--- Insertando elementos ---");
        int[] elementos = {10, 20, 30, 40, 50, 25};

        for (int elem : elementos) {
            System.out.println("\nInsertando: " + elem);
            arbol.insertar(elem);
            arbol.recorridoInOrden();
            arbol.mostrarInfo();
        }

        // Búsquedas
        System.out.println("\n--- Búsquedas ---");
        int[] busquedas = {25, 15, 50};
        for (int valor : busquedas) {
            System.out.println("Buscar " + valor + ": " +
                    (arbol.buscar(valor) ? "Encontrado" : "No encontrado"));
        }

        // Eliminaciones
        System.out.println("\n--- Eliminando elementos ---");
        int[] eliminaciones = {20, 30};

        for (int elem : eliminaciones) {
            System.out.println("\nEliminando: " + elem);
            arbol.eliminar(elem);
            arbol.recorridoInOrden();
            arbol.mostrarInfo();
        }
    }
}