package modelo;

public class Servicio {
    private int id;
    private String nombre;
    private Ruta ruta;
    private String tarifaTexto;
    private int frecuenciaReferencia; // 0 significa que no conocemos una frecuencia.
    private String nota;

    public Servicio(int id, String nombre, Ruta ruta, String tarifaTexto,
                    int frecuenciaReferencia, String nota) {
        this.id = id;
        this.nombre = nombre;
        this.ruta = ruta;
        this.tarifaTexto = tarifaTexto;
        this.frecuenciaReferencia = frecuenciaReferencia;
        this.nota = nota;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public Ruta getRuta() { return ruta; }
    public String getTarifaTexto() { return tarifaTexto; }
    public int getFrecuenciaReferencia() { return frecuenciaReferencia; }
    public String getNota() { return nota; }
}
