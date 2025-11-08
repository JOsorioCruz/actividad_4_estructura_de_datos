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