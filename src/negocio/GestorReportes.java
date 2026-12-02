package negocio;

import java.util.ArrayList;
import modelo.Servicio;
import modelo.Paso;
import modelo.Novedad;

public class GestorReportes {
    private ArrayList<Paso> pasos = new ArrayList<Paso>();
    private ArrayList<Novedad> incidentes = new ArrayList<Novedad>();

    public ArrayList<Paso> getPasos() { return pasos; }
    public ArrayList<Novedad> getIncidentes() { return incidentes; }

    public Paso registrarPaso(Servicio s, String parada, int minutosAtras) {
        if (s == null || !s.getRuta().tieneParada(parada) ||
                minutosAtras < 0 || minutosAtras > 10080) return null;
        long fecha = System.currentTimeMillis() - minutosAtras * 60000L;
        Paso p = new Paso(pasos.size() + 1, s, parada, fecha);
        pasos.add(p);
        // No confundimos dos buses diferentes con reportes duplicados:
        // sin identificador del vehiculo no podemos saber si son el mismo bus.
        return p;
    }

    public Novedad registrarIncidente(Servicio s, int tramo, String tipo,
                                     String descripcion, int minutosAtras) {
        if (s == null || tramo < 0 || tramo >= s.getRuta().getCantidadTramos() ||
                descripcion == null || descripcion.trim().isEmpty() ||
                minutosAtras < 0 || minutosAtras > 10080) return null;
        if (!tipo.equals("RETRASO") && !tipo.equals("ACCIDENTE") &&
                !tipo.equals("AVERIA") && !tipo.equals("DESVIO") &&
                !tipo.equals("SUSPENSION")) return null;
        Novedad n = new Novedad(incidentes.size() + 1, s, tramo, tipo,
                descripcion.trim(), System.currentTimeMillis() - minutosAtras * 60000L);
        incidentes.add(n);
        return n;
    }

    public boolean resolverIncidente(int id) {
        for (Novedad n : incidentes) {
            if (n.getId() == id && n.getEstado().equals("Pendiente")) {
                n.resolver();
                return true;
            }
        }
        return false;
    }

    public Paso ultimoPaso(Servicio s, String parada) {
        Paso ultimo = null;
        for (Paso p : pasos) {
            if (p.getServicio() == s && p.getParada().equals(parada)) {
                if (ultimo == null || p.getFechaHora() > ultimo.getFechaHora()) ultimo = p;
            }
        }
        return ultimo;
    }

    public int minutosDesde(long instante) {
        return (int) Math.max(0, (System.currentTimeMillis() - instante) / 60000L);
    }

    // Un reporte comunitario sin confirmacion deja de generar alertas tras 90 minutos.
    public boolean incidenteVigente(Novedad n) {
        return n.getEstado().equals("Pendiente") && minutosDesde(n.getFechaHora()) <= 90;
    }

    public int contarIncidentesVigentes() {
        int total = 0;
        for (Novedad n : incidentes) if (incidenteVigente(n)) total++;
        return total;
    }

    public boolean hayIncidenteVigente(Servicio s) {
        for (Novedad n : incidentes) {
            if (n.getServicio() == s && incidenteVigente(n)) return true;
        }
        return false;
    }

    // Indica la parada inmediatamente posterior al tramo afectado; no ubica el vehiculo.
    public boolean hayIncidenteEnAcceso(Servicio s, String parada) {
        for (Novedad n : incidentes) {
            if (n.getServicio() == s && incidenteVigente(n) &&
                    s.getRuta().getParadaDespuesDelTramo(n.getTramo()).equals(parada)) return true;
        }
        return false;
    }

    public int contarPasosRecientes(int minutos) {
        int c = 0;
        for (Paso p : pasos) if (minutosDesde(p.getFechaHora()) <= minutos) c++;
        return c;
    }
}
