package co.edu.remington.grafos.modelo;

public class Via {
    public int destino;
    public double distancia;
    public String estado;

    public Via(int destino, double distancia, String estado) {
        this.destino = destino;
        this.distancia = distancia;
        this.estado = estado;
    }
}