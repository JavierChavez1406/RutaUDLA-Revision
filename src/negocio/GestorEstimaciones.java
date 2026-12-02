package negocio;

import java.util.ArrayList;
import modelo.Paso;
import modelo.Servicio;

public class GestorEstimaciones {
    private GestorReportes reportes;

    public GestorEstimaciones(GestorReportes reportes) {
        this.reportes = reportes;
    }

    // Calcula intervalo medio SOLO entre reportes del mismo servicio y parada.
    // -1 = no hay suficientes datos o los intervalos son demasiado irregulares.
    public int intervaloObservado(Servicio servicio, String parada) {
        ArrayList<Long> horas = new ArrayList<Long>();
        for (Paso p : reportes.getPasos()) {
            if (p.getServicio() == servicio && p.getParada().equals(parada)) {
                horas.add(p.getFechaHora());
            }
        }
        if (horas.size() < 3) return -1;
        for (int i = 0; i < horas.size(); i++) {
            for (int j = i + 1; j < horas.size(); j++) {
                if (horas.get(j) < horas.get(i)) {
                    long aux = horas.get(i);
                    horas.set(i, horas.get(j));
                    horas.set(j, aux);
                }
            }
        }
        int suma = 0;
        int minimo = 999999;
        int maximo = 0;
        int cantidad = 0;
        for (int i = 1; i < horas.size(); i++) {
            int diferencia = (int) ((horas.get(i) - horas.get(i - 1)) / 60000L);
            if (diferencia >= 3 && diferencia <= 120) {
                suma += diferencia;
                cantidad++;
                if (diferencia < minimo) minimo = diferencia;
                if (diferencia > maximo) maximo = diferencia;
            }
        }
        if (cantidad < 2 || maximo - minimo > 15) return -1;
        return Math.round((float) suma / cantidad);
    }

    public int intervaloUsado(Servicio servicio, String parada) {
        int observado = intervaloObservado(servicio, parada);
        if (observado > 0) return observado;
        return servicio.getFrecuenciaReferencia();
    }

    // No prolongamos estimaciones a partir de un reporte antiguo.
    public int esperaEstimativa(Servicio servicio, String parada) {
        Paso ultimo = reportes.ultimoPaso(servicio, parada);
        if (ultimo == null) return -1;
        int intervalo = intervaloUsado(servicio, parada);
        if (intervalo <= 0) return -1;
        int transcurrido = reportes.minutosDesde(ultimo.getFechaHora());
        if (transcurrido >= intervalo) return -1;
        if (reportes.hayIncidenteEnAcceso(servicio, parada)) return -1;
        return intervalo - transcurrido;
    }
}
