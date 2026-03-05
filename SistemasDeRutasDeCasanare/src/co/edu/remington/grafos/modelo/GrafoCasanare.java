package co.edu.remington.grafos.modelo;

import java.util.*;

public class GrafoCasanare {
    // Lista de adyacencia: el ID del municipio mapea a su lista de Vías [cite: 26, 30, 31]
    private Map<Integer, List<Via>> listaAdyacencia;
    // Mapa para guardar los nombres de los municipios por su ID [cite: 66, 68]
    private Map<Integer, String> nombresMunicipios;
    private int totalNodos;

    public GrafoCasanare(int totalNodos) {
        this.totalNodos = totalNodos;
        this.listaAdyacencia = new HashMap<>();
        this.nombresMunicipios = new HashMap<>();
    }

    // Método para registrar municipios (Parte A.1) [cite: 70]
    public void agregarMunicipio(int id, String nombre) {
        nombresMunicipios.put(id, nombre);
        listaAdyacencia.putIfAbsent(id, new ArrayList<>());
    }

    // Método para registrar vías bidireccionales (Parte A.2 y A.3) [cite: 21, 66]
    public void agregarVia(int origen, int destino, double distancia, String estado) {
        // Se agrega de Origen a Destino [cite: 22]
        listaAdyacencia.get(origen).add(new Via(destino, distancia, estado));
        // Se agrega de Destino a Origen (Grafo No Dirigido) [cite: 21, 66]
        listaAdyacencia.get(destino).add(new Via(origen, distancia, estado));
    }

    // Retorna la lista de adyacencia para los algoritmos [cite: 31, 32]
    public Map<Integer, List<Via>> getListaAdyacencia() {
        return listaAdyacencia;
    }

    // Retorna los nombres para mostrar en consola [cite: 66]
    public Map<Integer, String> getNombresMunicipios() {
        return nombresMunicipios;
    }

    public int getTotalNodos() {
        return totalNodos;
    }

    // Método para verificar si el grafo es conexo (Parte D.11) [cite: 64]
    public boolean esConexo() {
        if (nombresMunicipios.isEmpty()) return true;
        
        Set<Integer> visitados = new HashSet<>();
        Queue<Integer> cola = new LinkedList<>();
        
        int inicio = nombresMunicipios.keySet().iterator().next();
        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            for (Via v : listaAdyacencia.get(actual)) {
                if (!visitados.contains(v.destino)) {
                    visitados.add(v.destino);
                    cola.add(v.destino);
                }
            }
        }
        // Si visitamos todos los nodos registrados, es conexo [cite: 66, 67]
        return visitados.size() == nombresMunicipios.size();
    }
}