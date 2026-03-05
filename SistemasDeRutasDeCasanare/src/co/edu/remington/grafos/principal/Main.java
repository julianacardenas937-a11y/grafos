package co.edu.remington.grafos.principal;

import co.edu.remington.grafos.modelo.*;
import co.edu.remington.grafos.algoritmos.*;
import co.edu.remington.grafos.utilidades.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Inicializamos el grafo para los 10 municipios de Casanare
        GrafoCasanare casanare = new GrafoCasanare(10);
        Scanner sn = new Scanner(System.in);

        // 1. CARGA DE DATOS (Parte 4.1 del taller)
        configurarMunicipios(casanare);
        configurarVias(casanare);
        
        int opcion;
        do {
            System.out.println("\n======= SISTEMA DE RUTAS: CASANARE =======");
            System.out.println("1. Listar Municipios");
            System.out.println("2. Ver Matriz de Adyacencia");
            System.out.println("3. Recorrido BFS (Desde Yopal)");
            System.out.println("4. Recorrido DFS (Desde Yopal)");
            System.out.println("5. Calcular Ruta Optima (Dijkstra)");
            System.out.println("6. Verificar si el departamento esta conectado");
            System.out.println("7. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sn.nextInt();

            switch (opcion) {
                case 1:
                    casanare.getNombresMunicipios().forEach((id, nombre) -> 
                        System.out.println(id + ": " + nombre));
                    break;
                case 2:
                    MatrizAdyacencia.mostrar(casanare.getListaAdyacencia(), 10);
                    break;
                case 3:
                    RecorridoBFS.ejecutar(casanare.getListaAdyacencia(), 0, casanare.getNombresMunicipios());
                    break;
                case 4:
                    RecorridoDFS.ejecutar(casanare.getListaAdyacencia(), 0, casanare.getNombresMunicipios());
                    break;
                case 5:
                    System.out.print("ID Municipio Origen (ej. 0 para Yopal): ");
                    int or = sn.nextInt();
                    System.out.print("ID Municipio Destino (ej. 6 para Monterrey): ");
                    int des = sn.nextInt();
                    Dijkstra.calcularRuta(casanare.getListaAdyacencia(), or, des, 10);
                    break;
                case 6:
                    if(casanare.esConexo()) System.out.println("¡Toda la red vial esta conectada!");
                    else System.out.println("Alerta: Hay municipios aislados.");
                    break;
            }
        } while (opcion != 7);
    }

    private static void configurarMunicipios(GrafoCasanare g) {
        g.agregarMunicipio(0, "Yopal");
        g.agregarMunicipio(1, "Aguazul");
        g.agregarMunicipio(2, "Tauramena");
        g.agregarMunicipio(3, "Maní");
        g.agregarMunicipio(4, "Orocué");
        g.agregarMunicipio(5, "Villanueva");
        g.agregarMunicipio(6, "Monterrey");
        g.agregarMunicipio(7, "Paz de Ariporo");
        g.agregarMunicipio(8, "Trinidad");
        g.agregarMunicipio(9, "Hato Corozal");
    }

    private static void configurarVias(GrafoCasanare g) {
        // Datos extraídos de la tabla de "Vías (Aristas Ponderadas)"
        g.agregarVia(0, 1, 28, "Bueno");
        g.agregarVia(0, 7, 92, "Regular");
        g.agregarVia(0, 3, 65, "Bueno");
        g.agregarVia(1, 2, 35, "Bueno");
        g.agregarVia(1, 3, 42, "Regular");
        g.agregarVia(2, 5, 48, "Bueno");
        g.agregarVia(2, 6, 55, "Malo");
        g.agregarVia(3, 4, 78, "Regular");
        g.agregarVia(5, 6, 22, "Bueno");
        g.agregarVia(7, 8, 45, "Regular");
        g.agregarVia(7, 9, 38, "Bueno");
        g.agregarVia(8, 4, 95, "Malo");
        g.agregarVia(9, 8, 52, "Regular");
    }
}