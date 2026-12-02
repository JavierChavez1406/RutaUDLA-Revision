package modelo;

public class ObjetoOlvidado {
    private int id;
    private Servicio servicio;
    private int tramo;
    private String tipo;
    private String descripcion;
    private long fechaHora;
    private String estado;

    public ObjetoOlvidado(int id, Servicio servicio, int tramo, String tipo,
                          String descripcion, long fechaHora) {
        this.id = id;
        this.servicio = servicio;
        this.tramo = tramo;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fechaHora = fechaHora;
        estado = "Pendiente";
    }
    public int getId() { return id; }
    public Servicio getServicio() { return servicio; }
    public int getTramo() { return tramo; }
    public String getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public long getFechaHora() { return fechaHora; }
    public String getEstado() { return estado; }
    public boolean cambiarEstado(String nuevo) {
        if (estado.equals("Pendiente") && nuevo.equals("Localizado")) {
            estado = nuevo;
            return true;
        }
        if (estado.equals("Localizado") && nuevo.equals("Recuperado")) {
            estado = nuevo;
            return true;
        }
        return false;
    }
}
