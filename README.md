# PORTADA

```
UNIVERSIDAD DE CARTAGENA
FACULTAD DE INGENIERÍA
PROGRAMA DE INGENIERÍA DE SOFTWARE

TALLER PRÁCTICO
IMPLEMENTACIÓN DE ESTRUCTURAS DE DATOS NO LINEALES EN JAVA

Árboles Binarios de Búsqueda, Árboles AVL y Grafos

Presentado por:
Jairo Alonso Osorio Cruz

Asignatura:
Estructura de Datos

Docente:
[Nombre del docente]

Cartagena de Indias, Colombia
Noviembre de 2025
```

---

# INTRODUCCIÓN

Las estructuras de datos no lineales constituyen herramientas fundamentales en la ingeniería de software moderna, permitiendo modelar y resolver problemas computacionales complejos que involucran relaciones jerárquicas y multidireccionales entre datos. A diferencia de las estructuras lineales como listas, pilas y colas, los árboles y grafos ofrecen capacidades superiores para representar información con conexiones sofisticadas, optimizando operaciones críticas como búsqueda, inserción y recorrido de datos.

El presente trabajo práctico implementa en lenguaje Java cinco ejercicios que abarcan los conceptos fundamentales estudiados en la Unidad 4 del curso de Estructuras de Datos. Los ejercicios progresivamente aumentan en complejidad, iniciando con la implementación básica de un árbol binario de búsqueda, continuando con el cálculo de propiedades estructurales como la altura, avanzando hacia algoritmos de búsqueda de rutas en grafos no dirigidos, implementando estructuras autobalanceables como árboles AVL, y culminando con algoritmos de optimización en grafos ponderados mediante el algoritmo de Dijkstra.

Cada implementación ha sido desarrollada aplicando principios de programación orientada a objetos, encapsulamiento y reutilización de código, demostrando la aplicación práctica de los conceptos teóricos estudiados. Las soluciones incluyen métodos auxiliares para visualización de resultados y casos de prueba que validan el correcto funcionamiento de cada estructura y algoritmo implementado.

---

# OBJETIVOS

## Objetivo General

Implementar estructuras de datos dinámicas no lineales en lenguaje Java, incluyendo árboles binarios de búsqueda, árboles AVL y grafos, desarrollando algoritmos fundamentales de manipulación, recorrido y búsqueda que demuestren comprensión práctica de los conceptos teóricos estudiados en la unidad.

## Objetivos Específicos

1. Desarrollar una clase funcional de árbol binario de búsqueda en Java que implemente operaciones de inserción, búsqueda y los tres recorridos fundamentales (inorden, preorden, postorden).

2. Implementar un algoritmo recursivo para calcular la altura de un árbol binario, aplicando conceptos de recursividad y propiedades estructurales de árboles.

3. Diseñar e implementar un algoritmo de búsqueda de ruta más corta en grafos no dirigidos utilizando BFS (Breadth-First Search), demostrando comprensión de algoritmos de recorrido en grafos.

4. Crear una clase de árbol AVL autobalanceable que mantenga invariantes de balanceo mediante rotaciones, implementando operaciones de inserción, eliminación y búsqueda.

5. Aplicar el algoritmo de Dijkstra para encontrar caminos más cortos en grafos dirigidos ponderados, utilizando estructuras auxiliares como colas de prioridad para optimización.

---

# JUSTIFICACIÓN

La implementación práctica de estructuras de datos no lineales es fundamental en la formación de ingenieros de software competentes, ya que estas estructuras constituyen la base de innumerables aplicaciones reales en la industria tecnológica. Los árboles binarios de búsqueda son componentes esenciales en bases de datos, compiladores y sistemas de archivos, mientras que los árboles AVL garantizan operaciones logarítmicas en escenarios donde el balanceo es crítico para el rendimiento.

Los grafos, por su parte, son indispensables en aplicaciones modernas como sistemas de navegación GPS, redes sociales, motores de recomendación, análisis de redes de comunicación y optimización de logística. La capacidad de implementar algoritmos de búsqueda de rutas y caminos más cortos es una habilidad diferenciadora en el mercado laboral tecnológico.

Este taller práctico permite consolidar los conocimientos teóricos adquiridos mediante la construcción de código funcional, enfrentando desafíos reales de implementación como gestión de memoria dinámica, manejo de casos especiales, implementación de rotaciones en árboles balanceados y optimización de algoritmos de grafos. La experiencia práctica desarrollada fortalece el pensamiento algorítmico y la capacidad de traducir conceptos abstractos en soluciones computacionales eficientes.

Además, trabajar con Java refuerza competencias en programación orientada a objetos, un paradigma dominante en la industria del software, preparando al estudiante para proyectos profesionales que requieren diseño de sistemas escalables y mantenibles. Las implementaciones realizadas pueden servir como base de código reutilizable en proyectos futuros, maximizando el valor del esfuerzo invertido en este ejercicio académico.

---

# DESARROLLO

## Ejercicio 1: Árbol Binario de Búsqueda

### Archivo: `estructuras.ArbolBinarioBusqueda.java`

```java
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
public class estructuras.ArbolBinarioBusqueda {
    private NodoArbol raiz;
    
    public estructuras.ArbolBinarioBusqueda() {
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
        estructuras.ArbolBinarioBusqueda arbol = new estructuras.ArbolBinarioBusqueda();
        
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
```

---

## Ejercicio 2: Calcular Altura de Árbol Binario

### Archivo: `AlturaArbol.java`

```java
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
        estructuras.ArbolBinarioBusqueda arbol = new estructuras.ArbolBinarioBusqueda();
        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(60);
        arbol.insertar(80);
        arbol.insertar(10);
        arbol.insertar(25);
        
        // Necesitamos acceso a la raíz, modificar estructuras.ArbolBinarioBusqueda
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
```

---

## Ejercicio 3: Ruta Más Corta en Grafo No Dirigido (BFS)

### Archivo: `GrafoNoDirigido.java`

```java
package estructuras;

import java.util.*;

/**
 * Implementación de Grafo No Dirigido con búsqueda de ruta más corta
 */
public class GrafoNoDirigido {
    private Map<Integer, List<Integer>> listaAdyacencia;
    
    public GrafoNoDirigido() {
        listaAdyacencia = new HashMap<>();
    }
    
    /**
     * Agregar un vértice al grafo
     */
    public void agregarVertice(int vertice) {
        listaAdyacencia.putIfAbsent(vertice, new ArrayList<>());
    }
    
    /**
     * Agregar una arista no dirigida entre dos vértices
     */
    public void agregarArista(int origen, int destino) {
        listaAdyacencia.putIfAbsent(origen, new ArrayList<>());
        listaAdyacencia.putIfAbsent(destino, new ArrayList<>());
        
        listaAdyacencia.get(origen).add(destino);
        listaAdyacencia.get(destino).add(origen);
    }
    
    /**
     * Encuentra la ruta más corta usando BFS (Breadth-First Search)
     */
    public List<Integer> rutaMasCorta(int origen, int destino) {
        if (!listaAdyacencia.containsKey(origen) || !listaAdyacencia.containsKey(destino)) {
            return null;
        }
        
        // Mapa para rastrear el padre de cada nodo en la ruta
        Map<Integer, Integer> padres = new HashMap<>();
        Set<Integer> visitados = new HashSet<>();
        Queue<Integer> cola = new LinkedList<>();
        
        cola.add(origen);
        visitados.add(origen);
        padres.put(origen, null);
        
        // BFS
        while (!cola.isEmpty()) {
            int actual = cola.poll();
            
            if (actual == destino) {
                return reconstruirRuta(padres, origen, destino);
            }
            
            for (int vecino : listaAdyacencia.get(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    padres.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }
        
        return null; // No hay ruta
    }
    
    /**
     * Reconstruye la ruta desde el destino hasta el origen
     */
    private List<Integer> reconstruirRuta(Map<Integer, Integer> padres, int origen, int destino) {
        List<Integer> ruta = new ArrayList<>();
        Integer actual = destino;
        
        while (actual != null) {
            ruta.add(actual);
            actual = padres.get(actual);
        }
        
        Collections.reverse(ruta);
        return ruta;
    }
    
    /**
     * Muestra el grafo
     */
    public void mostrarGrafo() {
        System.out.println("Representación del grafo (Lista de adyacencia):");
        for (Map.Entry<Integer, List<Integer>> entry : listaAdyacencia.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
    
    /**
     * Método main para pruebas
     */
    public static void main(String[] args) {
        System.out.println("=== RUTA MÁS CORTA EN GRAFO NO DIRIGIDO ===\n");
        
        GrafoNoDirigido grafo = new GrafoNoDirigido();
        
        // Crear un grafo de ejemplo
        System.out.println("Creando grafo con las siguientes conexiones:");
        System.out.println("1 -- 2, 1 -- 3, 2 -- 4, 3 -- 4, 3 -- 5, 4 -- 6, 5 -- 6");
        
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 4);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(3, 5);
        grafo.agregarArista(4, 6);
        grafo.agregarArista(5, 6);
        
        System.out.println("\nVisualizaci��n:");
        System.out.println("    1");
        System.out.println("   / \\");
        System.out.println("  2   3");
        System.out.println("  |   |\\");
        System.out.println("  4---+ 5");
        System.out.println("   \\ /");
        System.out.println("    6");
        
        System.out.println();
        grafo.mostrarGrafo();
        
        // Encontrar rutas más cortas
        int[][] pruebas = {{1, 6}, {1, 5}, {2, 5}, {1, 4}};
        
        System.out.println("\n--- Búsqueda de rutas más cortas ---");
        for (int[] prueba : pruebas) {
            int origen = prueba[0];
            int destino = prueba[1];
            
            List<Integer> ruta = grafo.rutaMasCorta(origen, destino);
            
            if (ruta != null) {
                System.out.println("Ruta de " + origen + " a " + destino + ": " + ruta);
                System.out.println("  Longitud: " + (ruta.size() - 1) + " aristas");
            } else {
                System.out.println("No existe ruta entre " + origen + " y " + destino);
            }
        }
    }
}
```

---

## Ejercicio 4: Árbol AVL

### Archivo: `ArbolAVL.java`

```java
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
```

---

## Ejercicio 5: Algoritmo de Dijkstra (Camino Más Corto en Grafo Ponderado)

### Archivo: `GrafoDijkstra.java`

```java
package estructuras;

import java.util.*;

/**
 * Clase para representar una arista con peso
 */
class Arista {
    int destino;
    int peso;
    
    public Arista(int destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }
}

/**
 * Clase para nodos en la cola de prioridad
 */
class NodoDijkstra implements Comparable<NodoDijkstra> {
    int vertice;
    int distancia;
    
    public NodoDijkstra(int vertice, int distancia) {
        this.vertice = vertice;
        this.distancia = distancia;
    }
    
    @Override
    public int compareTo(NodoDijkstra otro) {
        return Integer.compare(this.distancia, otro.distancia);
    }
}

/**
 * Implementación del algoritmo de Dijkstra para grafos dirigidos ponderados
 */
public class GrafoDijkstra {
    private Map<Integer, List<Arista>> listaAdyacencia;
    private int numVertices;
    
    public GrafoDijkstra(int numVertices) {
        this.numVertices = numVertices;
        this.listaAdyacencia = new HashMap<>();
        
        for (int i = 0; i < numVertices; i++) {
            listaAdyacencia.put(i, new ArrayList<>());
        }
    }
    
    /**
     * Agregar arista dirigida con peso
     */
    public void agregarArista(int origen, int destino, int peso) {
        listaAdyacencia.get(origen).add(new Arista(destino, peso));
    }
    
    /**
     * Algoritmo de Dijkstra para encontrar el camino más corto
     */
    public ResultadoDijkstra dijkstra(int origen, int destino) {
        // Arreglo de distancias mínimas
        int[] distancias = new int[numVertices];
        Arrays.fill(distancias, Integer.MAX_VALUE);
        distancias[origen] = 0;
        
        // Arreglo de predecesores para reconstruir el camino
        int[] predecesores = new int[numVertices];
        Arrays.fill(predecesores, -1);
        
        // Cola de prioridad para procesar nodos
        PriorityQueue<NodoDijkstra> colaPrioridad = new PriorityQueue<>();
        colaPrioridad.add(new NodoDijkstra(origen, 0));
        
        // Conjunto de nodos visitados
        Set<Integer> visitados = new HashSet<>();
        
        while (!colaPrioridad.isEmpty()) {
            NodoDijkstra nodoActual = colaPrioridad.poll();
            int u = nodoActual.vertice;
            
            // Si ya visitamos este nodo, continuar
            if (visitados.contains(u)) {
                continue;
            }
            
            visitados.add(u);
            
            // Si llegamos al destino, podemos terminar
            if (u == destino) {
                break;
            }
            
            // Explorar vecinos
            for (Arista arista : listaAdyacencia.get(u)) {
                int v = arista.destino;
                int peso = arista.peso;
                
                // Relajación de la arista
                if (!visitados.contains(v) && distancias[u] != Integer.MAX_VALUE) {
                    int nuevaDistancia = distancias[u] + peso;
                    
                    if (nuevaDistancia < distancias[v]) {
                        distancias[v] = nuevaDistancia;
                        predecesores[v] = u;
                        colaPrioridad.add(new NodoDijkstra(v, nuevaDistancia));
                    }
                }
            }
        }
        
        // Reconstruir camino
        List<Integer> camino = reconstruirCamino(predecesores, origen, destino);
        
        return new ResultadoDijkstra(distancias[destino], camino);
    }
    
    /**
     * Reconstruye el camino desde origen hasta destino
     */
    private List<Integer> reconstruirCamino(int[] predecesores, int origen, int destino) {
        List<Integer> camino = new ArrayList<>();
        
        if (predecesores[destino] == -1 && origen != destino) {
            return camino; // No hay camino
        }
        
        int actual = destino;
        while (actual != -1) {
            camino.add(actual);
            actual = predecesores[actual];
        }
        
        Collections.reverse(camino);
        return camino;
    }
    
    /**
     * Muestra el grafo
     */
    public void mostrarGrafo() {
        System.out.println("Grafo dirigido ponderado (Lista de adyacencia):");
        for (Map.Entry<Integer, List<Arista>> entry : listaAdyacencia.entrySet()) {
            System.out.print(entry.getKey() + " -> ");
            for (Arista arista : entry.getValue()) {
                System.out.print("[" + arista.destino + ":" + arista.peso + "] ");
            }
            System.out.println();
        }
    }
    
    /**
     * Clase interna para almacenar resultados de Dijkstra
     */
    public static class ResultadoDijkstra {
        int distanciaTotal;
        List<Integer> camino;
        
        public ResultadoDijkstra(int distanciaTotal, List<Integer> camino) {
            this.distanciaTotal = distanciaTotal;
            this.camino = camino;
        }
    }
    
    /**
     * Método main para pruebas
     */
    public static void main(String[] args) {
        System.out.println("=== ALGORITMO DE DIJKSTRA ===");
        System.out.println("Camino más corto en grafo dirigido ponderado\n");
        
        // Crear grafo de ejemplo
        GrafoDijkstra grafo = new GrafoDijkstra(6);
        
        System.out.println("Creando grafo con 6 vértices (0-5):");
        grafo.agregarArista(0, 1, 4);
        grafo.agregarArista(0, 2, 2);
        grafo.agregarArista(1, 2, 1);
        grafo.agregarArista(1, 3, 5);
        grafo.agregarArista(2, 3, 8);
        grafo.agregarArista(2, 4, 10);
        grafo.agregarArista(3, 4, 2);
        grafo.agregarArista(3, 5, 6);
        grafo.agregarArista(4, 5, 3);
        
        System.out.println("\nVisualizaci��n del grafo:");
        System.out.println("       4        5");
        System.out.println("  0 -----> 1 -----> 3");
        System.out.println("  |  2   / \\  8   / | 2");
        System.out.println("  v     /   v    /  v");
        System.out.println("  2 ---     4 --    5");
        System.out.println("    \\  10    / 3  / 6");
        System.out.println("     ------->------");
        
        System.out.println();
        grafo.mostrarGrafo();
        
        // Encontrar caminos más cortos
        int[][] pruebas = {{0, 5}, {0, 4}, {1, 5}, {0, 3}};
        
        System.out.println("\n--- Búsqueda de caminos más cortos ---");
        for (int[] prueba : pruebas) {
            int origen = prueba[0];
            int destino = prueba[1];
            
            ResultadoDijkstra resultado = grafo.dijkstra(origen, destino);
            
            if (!resultado.camino.isEmpty()) {
                System.out.println("\nCamino de " + origen + " a " + destino + ":");
                System.out.println("  Ruta: " + resultado.camino);
                System.out.println("  Distancia total: " + resultado.distanciaTotal);
            } else {
                System.out.println("\nNo existe camino entre " + origen + " y " + destino);
            }
        }
        
        // Ejemplo adicional: Grafo no conexo
        System.out.println("\n\n--- Caso: Grafo no conexo ---");
        GrafoDijkstra grafoNoConexo = new GrafoDijkstra(4);
        grafoNoConexo.agregarArista(0, 1, 1);
        grafoNoConexo.agregarArista(2, 3, 1);
        
        ResultadoDijkstra resultadoNoConexo = grafoNoConexo.dijkstra(0, 3);
        if (resultadoNoConexo.camino.isEmpty()) {
            System.out.println("No existe camino entre 0 y 3 (componentes separadas)");
        }
    }
}
```

---

# CONCLUSIONES

La implementación práctica de estructuras de datos dinámicas no lineales en Java ha permitido consolidar los conocimientos teóricos adquiridos durante el estudio de la Unidad 4, demostrando la aplicabilidad directa de estos conceptos en la resolución de problemas computacionales reales. Los cinco ejercicios desarrollados abarcan progresivamente los aspectos fundamentales de árboles y grafos, desde operaciones básicas hasta algoritmos de optimización complejos.

El árbol binario de búsqueda implementado en el primer ejercicio estableció la base para comprender cómo las estructuras jerárquicas permiten operaciones eficientes de inserción, búsqueda y recorrido. La implementación de los tres tipos de recorrido (inorden, preorden, postorden) evidenció cómo diferentes secuencias de visita pueden ser útiles para diversos propósitos, como evaluación de expresiones o serialización de datos.

El segundo ejercicio reforzó el uso de recursividad para calcular propiedades estructurales como la altura del árbol, demostrando que el pensamiento recursivo es natural y elegante para procesar estructuras jerárquicas. La verificación de balance implementada permitió comprender las limitaciones de árboles binarios de búsqueda simples cuando se desbalancean.

La implementación del grafo no dirigido con búsqueda BFS en el tercer ejercicio introdujo conceptos fundamentales de teoría de grafos aplicada, demostrando cómo estructuras no jerárquicas pueden modelar redes complejas. El algoritmo BFS demostró ser eficiente para encontrar rutas más cortas en grafos no ponderados, con aplicaciones directas en sistemas de navegación y análisis de redes sociales.

El árbol AVL del cuarto ejercicio representó el mayor desafío técnico, requiriendo comprensión profunda de rotaciones y mantenimiento de invariantes de balanceo. La implementación exitosa de las cuatro rotaciones (simple derecha, simple izquierda, doble izquierda-derecha, doble derecha-izquierda) garantiza operaciones logarítmicas incluso en el peor caso, superando las limitaciones de árboles binarios de búsqueda simples.

Finalmente, el algoritmo de Dijkstra implementado en el quinto ejercicio demostró el poder de las estructuras de datos auxiliares (cola de prioridad) para optimizar algoritmos en grafos ponderados. Esta implementación tiene aplicaciones directas en sistemas GPS, ruteo de redes y optimización logística, demostrando la relevancia práctica de estos conceptos en la industria tecnológica.

---

# BIBLIOGRAFÍA

**Lecturas Principales:**

Mehlhorn, K., & Sanders, P. (2008). *Algorithms and Data Structures: The Basic Toolbox* (3rd ed.). Springer. https://link.springer.com/book/10.1007/978-3-540-77978-0

Ruiz Rodríguez, R. (2009). *Fundamentos de la programación orientada a objetos: una aplicación a las estructuras de datos en Java*. El Cid Editor. https://elibro.unicartagenaproxy.elogim.com/es/lc/unicartagena/titulos/34869

**Lecturas Complementarias:**

Martí D. Safe. (2018). *Árboles y distancia*. Universidad de Buenos Aires. https://www.ic.fcen.uba.ar/materias/grafosSafe/Arboles.pdf

Lipschutz, S. (2015). *Grafos, estructuras de datos*. UNAM. http://fcaenlinea1.unam.mx/anexos/1566/1566_u4_anexo3.pdf

**Videos Complementarios:**

grijalvaromero. (2021). *Árboles Binarios Explicación e Implementación en Java* [Serie de videos]. YouTube.
- https://youtu.be/MmA9ZJJhiYM
- https://youtu.be/22AE6WklXBg
- https://youtu.be/23pdz9VtIBo

**Material del Curso:**

Universidad de Cartagena - CTEV. (2025). *MÓDULO UNIDAD 4: Estructuras de datos dinámicas NO lineales*. Material didáctico del curso de Estructuras de Datos.

**Referencias Técnicas:**

Oracle. (2025). *Java Collections Framework Documentation*. https://docs.oracle.com/en/java/

Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley. http://algs4.cs.princeton.edu/home/

---