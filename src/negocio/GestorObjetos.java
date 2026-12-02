package negocio;

import java.util.ArrayList;
import modelo.ObjetoOlvidado;
import modelo.Servicio;

public class GestorObjetos {
    private ArrayList<ObjetoOlvidado> objetos = new ArrayList<ObjetoOlvidado>();

    public ArrayList<ObjetoOlvidado> getObjetos() { return objetos; }

    public ObjetoOlvidado registrar(Servicio servicio, int tramo, String tipo,
                                   String descripcion, int minutosAtras) {
        if (servicio == null || tramo < 0 || tramo >= servicio.getRuta().getCantidadTramos() ||
                (!tipo.equals("OLVIDADO") && !tipo.equals("ENCONTRADO")) ||
                descripcion == null || descripcion.trim().isEmpty() ||
                minutosAtras < 0 || minutosAtras > 10080) return null;
        ObjetoOlvidado o = new ObjetoOlvidado(objetos.size() + 1, servicio, tramo, tipo,
                descripcion.trim(), System.currentTimeMillis() - minutosAtras * 60000L);
        objetos.add(o);
        return o;
    }

    public boolean cambiarEstado(int id, String nuevo) {
        for (ObjetoOlvidado o : objetos) {
            if (o.getId() == id) return o.cambiarEstado(nuevo);
        }
        return false;
    }

    public ObjetoOlvidado buscar(int id) {
        for (ObjetoOlvidado o : objetos) if (o.getId() == id) return o;
        return null;
    }

    // Devuelve TODOS los candidatos y nunca los vincula automaticamente.
    // Compara texto completo, mismo servicio y mismo tramo, ademas del tipo opuesto.
    public ArrayList<ObjetoOlvidado> coincidencias(int id) {
        ArrayList<ObjetoOlvidado> posibles = new ArrayList<ObjetoOlvidado>();
        ObjetoOlvidado nuevo = buscar(id);
        if (nuevo == null || nuevo.getEstado().equals("Recuperado")) return posibles;
        String contrario = nuevo.getTipo().equals("OLVIDADO") ? "ENCONTRADO" : "OLVIDADO";
        for (ObjetoOlvidado o : objetos) {
            if (o.getId() != id && o.getServicio() == nuevo.getServicio() &&
                    o.getTramo() == nuevo.getTramo() &&
                    o.getTipo().equals(contrario) &&
                    !o.getEstado().equals("Recuperado") &&
                    o.getDescripcion().trim().equalsIgnoreCase(nuevo.getDescripcion().trim())) {
                posibles.add(o);
            }
        }
        return posibles;
    }

    public int contarSinRecuperar() {
        int total = 0;
        for (ObjetoOlvidado o : objetos) {
            if (!o.getEstado().equals("Recuperado")) total++;
        }
        return total;
    }
}
