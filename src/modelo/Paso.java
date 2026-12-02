package modelo;

public class Paso {
    private int id;
    private Servicio servicio;
    private String parada;
    private long fechaHora;

    public Paso(int id, Servicio servicio, String parada, long fechaHora) {
        this.id = id;
        this.servicio = servicio;
        this.parada = parada;
        this.fechaHora = fechaHora;
    }
    public int getId() { return id; }
    public Servicio getServicio() { return servicio; }
    public String getParada() { return parada; }
    public long getFechaHora() { return fechaHora; }
}
