package co.edu.remington.grafos.algoritmos;

import co.edu.remington.grafos.modelo.Via;
import java.util.*;

public class RecorridoBFS {
    /**
     * Ejecuta la búsqueda en anchura (BFS)
     * @param grafo La lista de adyacencia del GrafoCasanare
     * @param inicio El ID del municipio desde donde arranca (ej: 0 para Yopal)
     * @param nombres El mapa que contiene los nombres de los municipios
     */
    public static void ejecutar(Map<Integer, List<Via>> grafo, int inicio, Map<Integer, String> nombres) {
        // Usamos un set para los visitados por si los IDs no son correlativos
        Set<Integer> visitados = new HashSet<>();
        Queue<Integer> cola = new LinkedList<>();

        // Paso 1: Marcar el inicio como visitado y meterlo a la cola
        visitados.add(inicio);
        cola.add(inicio);

        System.out.println("\n--- RECORRIDO BFS (Exploracion por Niveles) ---");
        System.out.print("Punto de partida: " + nombres.get(inicio) + "\nOrden de visita: ");

        while (!cola.isEmpty()) {
            // Paso 2: Sacar un nodo de la cola para procesarlo
            int actualId = cola.poll();
            System.out.print(nombres.get(actualId) + " -> ");

            // Paso 3: Revisar todos los vecinos (vias) del municipio actual
            List<Via> conexiones = grafo.getOrDefault(actualId, new ArrayList<>());
            for (Via via : conexiones) {
                // Importante: via.destino es el ID del municipio vecino
                if (!visitados.contains(via.destino)) {
                    visitados.add(via.destino);
                    cola.add(via.destino);
                }
            }
        }
        System.out.println(" FIN");
    }
}