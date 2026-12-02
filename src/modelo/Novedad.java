package modelo;

// Un incidente del transporte pertenece al modulo 2 (Marcos).
public class Novedad {
    private int id;
    private Servicio servicio;
    private int tramo;
    private String tipo;
    private String descripcion;
    private long fechaHora;
    private String estado;
    private String gravedad;

    public Novedad(int id, Servicio servicio, int tramo, String tipo,
                   String descripcion, long fechaHora) {
        this.id = id;
        this.servicio = servicio;
        this.tramo = tramo;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fechaHora = fechaHora;
        this.estado = "Pendiente";
        if (tipo.equals("ACCIDENTE") || tipo.equals("AVERIA") || tipo.equals("SUSPENSION")) {
            gravedad = "CRITICA";
        } else {
            gravedad = "MODERADA";
        }
    }
    public int getId() { return id; }
    public Servicio getServicio() { return servicio; }
    public int getTramo() { return tramo; }
    public String getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public long getFechaHora() { return fechaHora; }
    public String getEstado() { return estado; }
    public String getGravedad() { return gravedad; }
    public void resolver() { estado = "Resuelta"; }
}
