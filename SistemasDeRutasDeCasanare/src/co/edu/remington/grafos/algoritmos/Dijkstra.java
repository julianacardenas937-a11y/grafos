package co.edu.remington.grafos.algoritmos;
import co.edu.remington.grafos.modelo.Via;
import java.util.*;

public class Dijkstra {
    public static void calcularRuta(Map<Integer, List<Via>> grafo, int inicio, int fin, int totalNodos) {
        double[] distancias = new double[totalNodos];
        Arrays.fill(distancias, Double.MAX_VALUE);
        distancias[inicio] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.distancia));
        pq.add(new Node(inicio, 0));

        while (!pq.isEmpty()) {
            Node actual = pq.poll();

            if (actual.id == fin) break;

            for (Via via : grafo.getOrDefault(actual.id, new ArrayList<>())) {
                // PENALIZACIÓN: Malo x1.5, Regular x1.2
                double factor = via.estado.equals("Malo") ? 1.5 : (via.estado.equals("Regular") ? 1.2 : 1.0);
                double nuevaDist = distancias[actual.id] + (via.distancia * factor);

                if (nuevaDist < distancias[via.destino]) {
                    distancias[via.destino] = nuevaDist;
                    pq.add(new Node(via.destino, distancias[via.destino]));
                }
            }
        }
        System.out.println("Distancia mínima (con penalización): " + distancias[fin] + " km");
    }

    private static class Node {
        int id; double distancia;
        Node(int id, double d) { this.id = id; this.distancia = d; }
    }
}