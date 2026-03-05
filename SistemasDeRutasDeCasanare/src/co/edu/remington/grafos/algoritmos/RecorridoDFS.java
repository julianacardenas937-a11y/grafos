package co.edu.remington.grafos.algoritmos;
import co.edu.remington.grafos.modelo.Via;
import java.util.*;

public class RecorridoDFS {
    public static void ejecutar(Map<Integer, List<Via>> grafo, int inicio, Map<Integer, String> nombres) {
        boolean[] visitados = new boolean[10];
        System.out.println("\n--- RECORRIDO DFS (Desde " + nombres.get(inicio) + ") ---");
        explorar(inicio, grafo, visitados, nombres);
        System.out.println("FIN");
    }

    private static void explorar(int actual, Map<Integer, List<Via>> grafo, boolean[] visitados, Map<Integer, String> nombres) {
        visitados[actual] = true;
        System.out.print(nombres.get(actual) + " -> ");

        for (Via via : grafo.getOrDefault(actual, new ArrayList<>())) {
            if (!visitados[via.destino]) {
                explorar(via.destino, grafo, visitados, nombres);
            }
        }
    }
}