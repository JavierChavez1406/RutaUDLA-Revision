package negocio;

import modelo.Novedad;
import modelo.ObjetoOlvidado;

// El panel de Felipe solo lee informacion de los otros modulos.
public class GestorConsultas {
    private GestorRutas rutas;
    private GestorReportes reportes;
    private GestorObjetos objetos;
    private GestorEstimaciones estimaciones;

    public GestorConsultas(GestorRutas rutas, GestorReportes reportes,
                          GestorObjetos objetos, GestorEstimaciones estimaciones) {
        this.rutas = rutas;
        this.reportes = reportes;
        this.objetos = objetos;
        this.estimaciones = estimaciones;
    }

    public int getCantidadServicios() { return rutas.getServicios().size(); }
    public int getCantidadReportesPaso() { return reportes.getPasos().size(); }
    public int getPasosUltimaHora() { return reportes.contarPasosRecientes(60); }
    public int getIncidentesVigentes() { return reportes.contarIncidentesVigentes(); }
    public int getObjetosSinRecuperar() { return objetos.contarSinRecuperar(); }
    public int getTotalObjetos() { return objetos.getObjetos().size(); }
    public int getParadasConEstimacion() {
        int total = 0;
        for (modelo.Servicio s : rutas.getServicios()) {
            for (String parada : s.getRuta().getParadas()) {
                if (estimaciones.esperaEstimativa(s, parada) >= 0) total++;
            }
        }
        return total;
    }
    public int contarIncidentesPorTipo(String tipo) {
        int c = 0;
        for (Novedad n : reportes.getIncidentes()) {
            if (n.getTipo().equals(tipo)) c++;
        }
        return c;
    }
    public int contarObjetosPorTipo(String tipo) {
        int c = 0;
        for (ObjetoOlvidado o : objetos.getObjetos()) {
            if (o.getTipo().equals(tipo)) c++;
        }
        return c;
    }
}
