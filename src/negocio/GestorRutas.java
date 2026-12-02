package negocio;

import java.util.ArrayList;
import modelo.Ruta;
import modelo.Servicio;

public class GestorRutas {

    private ArrayList<Servicio> servicios = new ArrayList<Servicio>();
    private ArrayList<String> campus = new ArrayList<String>();

    // Tiempos orientativos por tramo, en minutos.
    // No son tiempos oficiales del bus.
    private int[] minimoPorTramo = {2, 5, 5, 15, 20};
    private int[] maximoPorTramo = {5, 10, 10, 25, 35};

    public GestorRutas() {

        Ruta udla = new Ruta(
                1, "Circuito del bus universitario UDLA", true);

        udla.agregarParada("UDLA Arena");
        udla.agregarParada("UDLA Park");
        udla.agregarParada("UDLA Granados");
        udla.agregarParada("Metro Jipijapa");
        udla.agregarParada("UDLA Colón");

        // No asignamos paradas inventadas a las busetas.
        Ruta buseta = new Ruta(
                2, "Recorrido no registrado", false);

        servicios.add(new Servicio(
                1,
                "Bus universitario UDLA",
                udla,
                "Gratis",
                15,
                ""
        ));

        servicios.add(new Servicio(
                2,
                "Buseta independiente",
                buseta,
                "$0,35",
                0,
                ""
        ));

        campus.add("UDLA Park");
        campus.add("UDLA Granados");
        campus.add("UDLA Colón");
        campus.add("UDLA Arena");
    }

    public ArrayList<Servicio> getServicios() {
        return servicios;
    }

    public ArrayList<String> getCampus() {
        return campus;
    }

    public Servicio buscarServicio(int id) {
        for (Servicio s : servicios) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Calcula el recorrido entre dos campus.
    public String consultarTrayecto(String origen, String destino) {

        Servicio bus = buscarServicio(1);
        Ruta circuito = bus.getRuta();

        ArrayList<String> paradas = circuito.getParadas();

        int inicio = paradas.indexOf(origen);
        int fin = paradas.indexOf(destino);

        if (inicio == -1 || fin == -1) {
            return "Campus no registrado en el circuito.";
        }

        if (inicio == fin) {
            return "El origen y el destino no pueden ser iguales.";
        }

        String resultado = "\n========== TU TRAYECTO ==========\n";

        resultado += "Origen: " + origen + "\n";
        resultado += "Destino: " + destino + "\n";
        resultado += "Transporte: " + bus.getNombre() + "\n";
        resultado += "Tarifa: " + bus.getTarifaTexto() + "\n";

        resultado += "\nParadas del recorrido:\n";
        resultado += "1. " + paradas.get(inicio) + "\n";

        int actual = inicio;
        int tramos = 0;

        int duracionMinima = 0;
        int duracionMaxima = 0;

        while (actual != fin && tramos < paradas.size()) {

            duracionMinima += minimoPorTramo[actual];
            duracionMaxima += maximoPorTramo[actual];

            actual = (actual + 1) % paradas.size();

            tramos++;

            resultado += (tramos + 1) + ". "
                    + paradas.get(actual) + "\n";
        }

        resultado += "\nTramos recorridos: " + tramos + "\n";

        resultado += "Tiempo de viaje estimado: "
                + duracionMinima + " a "
                + duracionMaxima + " minutos\n";

        resultado += "No incluye el tiempo de espera del bus.\n";

        if (tramos >= 4) {
            resultado += "Este trayecto recorre casi todo el circuito.\n";
        }

        resultado += "El tiempo puede variar por el trafico y las paradas.\n";

        return resultado;
    }
}
