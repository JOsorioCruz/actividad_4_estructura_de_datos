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
