package co.edu.remington.grafos.utilidades;
import co.edu.remington.grafos.modelo.Via;
import java.util.*;

public class MatrizAdyacencia {
    public static void mostrar(Map<Integer, List<Via>> grafo, int totalNodos) {
        double[][] matriz = new double[totalNodos][totalNodos];
        
        for (int i = 0; i < totalNodos; i++) {
            for (Via via : grafo.getOrDefault(i, new ArrayList<>())) {
                matriz[i][via.destino] = via.distancia;
            }
        }

        System.out.println("\n--- MATRIZ DE ADYACENCIA (O(V^2)) ---");
        for (int i = 0; i < totalNodos; i++) {
            for (int j = 0; j < totalNodos; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}