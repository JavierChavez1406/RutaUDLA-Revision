package modelo;

import java.util.ArrayList;

// Una ruta circular regresa a la primera parada al terminar el listado.
public class Ruta {
    private int id;
    private String nombre;
    private boolean circular;
    private ArrayList<String> paradas = new ArrayList<String>();

    public Ruta(int id, String nombre, boolean circular) {
        this.id = id;
        this.nombre = nombre;
        this.circular = circular;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public boolean isCircular() { return circular; }
    public ArrayList<String> getParadas() { return paradas; }

    public void agregarParada(String parada) { paradas.add(parada); }

    public int getCantidadTramos() {
        if (paradas.size() < 2) return 0;
        return circular ? paradas.size() : paradas.size() - 1;
    }

    public String getTramo(int numero) {
        if (numero < 0 || numero >= getCantidadTramos()) return "Tramo no valido";
        String desde = paradas.get(numero);
        String hasta = paradas.get((numero + 1) % paradas.size());
        return desde + " -> " + hasta;
    }

    public String getParadaDespuesDelTramo(int numero) {
        if (numero < 0 || numero >= getCantidadTramos()) return "";
        return paradas.get((numero + 1) % paradas.size());
    }

    public boolean tieneParada(String parada) { return paradas.contains(parada); }
}
