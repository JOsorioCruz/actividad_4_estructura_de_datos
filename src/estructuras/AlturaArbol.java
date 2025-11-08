package estructuras;

/**
 * Clase para calcular la altura de un árbol binario
 */
public class AlturaArbol {

    /**
     * Calcula la altura del árbol
     * La altura es la longitud del camino más largo desde la raíz hasta una hoja
     */
    public int calcularAltura(NodoArbol nodo) {
        // Caso base: árbol vacío tiene altura -1 (o 0 según convención)
        if (nodo == null) {
            return -1;
        }

        // Calcular altura de subárboles izquierdo y derecho
        int alturaIzquierda = calcularAltura(nodo.izquierdo);
        int alturaDerecha = calcularAltura(nodo.derecho);

        // La altura del nodo actual es 1 + máxima altura de sus subárboles
        return 1 + Math.max(alturaIzquierda, alturaDerecha);
    }

    /**
     * Calcula el número de nodos del árbol
     */
    public int contarNodos(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodos(nodo.izquierdo) + contarNodos(nodo.derecho);
    }

    /**
     * Verifica si el árbol está balanceado
     */
    public boolean estaBalanceado(NodoArbol nodo) {
        if (nodo == null) {
            return true;
        }

        int alturaIzq = calcularAltura(nodo.izquierdo);
        int alturaDer = calcularAltura(nodo.derecho);

        return Math.abs(alturaIzq - alturaDer) <= 1
                && estaBalanceado(nodo.izquierdo)
                && estaBalanceado(nodo.derecho);
    }

    /**
     * Método main para pruebas
     */
    public static void main(String[] args) {
        System.out.println("=== CÁLCULO DE ALTURA DE ÁRBOL BINARIO ===\n");

        // Crear árbol de prueba usando la clase del Ejercicio 1
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(60);
        arbol.insertar(80);
        arbol.insertar(10);
        arbol.insertar(25);

        // Necesitamos acceso a la raíz, modificar ArbolBinarioBusqueda
        // Para efectos de demostración, creamos un árbol directamente
        NodoArbol raiz = new NodoArbol(50);
        raiz.izquierdo = new NodoArbol(30);
        raiz.derecho = new NodoArbol(70);
        raiz.izquierdo.izquierdo = new NodoArbol(20);
        raiz.izquierdo.derecho = new NodoArbol(40);
        raiz.derecho.izquierdo = new NodoArbol(60);
        raiz.derecho.derecho = new NodoArbol(80);
        raiz.izquierdo.izquierdo.izquierdo = new NodoArbol(10);
        raiz.izquierdo.izquierdo.derecho = new NodoArbol(25);

        AlturaArbol calculador = new AlturaArbol();

        System.out.println("Estructura del árbol:");
        System.out.println("          50");
        System.out.println("         /  \\");
        System.out.println("       30    70");
        System.out.println("      /  \\   / \\");
        System.out.println("    20   40 60 80");
        System.out.println("   /  \\");
        System.out.println("  10  25");

        int altura = calculador.calcularAltura(raiz);
        int nodos = calculador.contarNodos(raiz);
        boolean balanceado = calculador.estaBalanceado(raiz);

        System.out.println("\n--- Resultados ---");
        System.out.println("Altura del árbol: " + altura);
        System.out.println("Número de nodos: " + nodos);
        System.out.println("Árbol balanceado: " + (balanceado ? "Sí" : "No"));

        // Probar con árbol desbalanceado
        System.out.println("\n--- Árbol Desbalanceado ---");
        NodoArbol raizDesbalanceada = new NodoArbol(1);
        raizDesbalanceada.derecho = new NodoArbol(2);
        raizDesbalanceada.derecho.derecho = new NodoArbol(3);
        raizDesbalanceada.derecho.derecho.derecho = new NodoArbol(4);

        System.out.println("Estructura: 1 -> 2 -> 3 -> 4 (lista enlazada)");
        System.out.println("Altura: " + calculador.calcularAltura(raizDesbalanceada));
        System.out.println("Balanceado: " + calculador.estaBalanceado(raizDesbalanceada));
    }
}