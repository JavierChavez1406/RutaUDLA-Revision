
package interfaz;

import java.util.ArrayList;
import java.util.Scanner;
import modelo.Ruta;
import modelo.Servicio;
import modelo.Paso;
import modelo.Novedad;
import modelo.ObjetoOlvidado;
import negocio.GestorRutas;
import negocio.GestorReportes;
import negocio.GestorEstimaciones;
import negocio.GestorObjetos;
import negocio.GestorConsultas;

public class MainConsola {

    private Scanner teclado = new Scanner(System.in);
    private GestorRutas rutas = new GestorRutas();
    private GestorReportes reportes = new GestorReportes();
    private GestorEstimaciones estimaciones =
            new GestorEstimaciones(reportes);
    private GestorObjetos objetos = new GestorObjetos();
    private GestorConsultas consultas =
            new GestorConsultas(rutas, reportes, objetos, estimaciones);

    private boolean demoCargada = false;

    private void titulo(String texto) {
        System.out.println("\n==============================================");
        System.out.println("  RUTAUDLA | " + texto);
        System.out.println("==============================================");
    }

    private int numero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(
                    mensaje + " (" + minimo + " a " + maximo + "): ");

            if (teclado.hasNextInt()) {
                int n = teclado.nextInt();
                teclado.nextLine();

                if (n >= minimo && n <= maximo) {
                    return n;
                }
            } else {
                teclado.nextLine();
            }

            System.out.println(
                    "Opcion incorrecta. Escriba un numero del rango indicado.");
        }
    }

    private String texto(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            String dato = teclado.nextLine().trim();

            if (!dato.isEmpty()) {
                return dato;
            }

            System.out.println("Este campo no puede estar vacio.");
        }
    }

    private Servicio elegirServicio() {
        System.out.println("\nQue transporte deseas seleccionar?");

        for (Servicio s : rutas.getServicios()) {
            System.out.println(s.getId() + ". " + s.getNombre());
        }

        System.out.println("0. Cancelar");

        int op = numero(
                "Transporte", 0, rutas.getServicios().size());

        return op == 0 ? null : rutas.buscarServicio(op);
    }

    private String elegirParada(Servicio servicio) {
        ArrayList<String> paradas =
                servicio.getRuta().getParadas();

        if (paradas.isEmpty()) {
            System.out.println(
                    "Aun no hay paradas registradas para este transporte.");
            return null;
        }

        System.out.println("\nSelecciona la parada:");

        for (int i = 0; i < paradas.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + paradas.get(i));
        }

        System.out.println("0. Cancelar");

        int op = numero("Parada", 0, paradas.size());

        return op == 0 ? null : paradas.get(op - 1);
    }

    private int elegirTramo(Servicio servicio) {
        Ruta r = servicio.getRuta();

        if (r.getCantidadTramos() == 0) {
            System.out.println(
                    "Aun no hay tramos registrados para este transporte.");
            return -1;
        }

        System.out.println(
                "\nSelecciona el tramo del recorrido:");

        for (int i = 0; i < r.getCantidadTramos(); i++) {
            System.out.println(
                    (i + 1) + ". " + r.getTramo(i));
        }

        System.out.println("0. Cancelar");

        int op = numero("Tramo", 0, r.getCantidadTramos());

        return op - 1;
    }

    // MODULO 1 - JUAN

    private void menuJuan() {
        int op;

        do {
            titulo("RUTAS Y TRANSPORTE - JUAN");

            System.out.println(
                    "1. Consultar trayecto entre campus");
            System.out.println(
                    "2. Ver informacion de transportes");
            System.out.println("0. Regresar");

            op = numero("Opcion", 0, 2);

            switch (op) {
                case 1: {
                    System.out.println(
                            "\nDESDE QUE CAMPUS SALES?");

                    for (int i = 0;
                         i < rutas.getCampus().size(); i++) {
                        System.out.println(
                                (i + 1) + ". " +
                                        rutas.getCampus().get(i));
                    }

                    System.out.println("0. Regresar");

                    int desde = numero(
                            "Origen", 0, rutas.getCampus().size());

                    if (desde == 0) {
                        break;
                    }

                    System.out.println(
                            "\nA QUE CAMPUS QUIERES LLEGAR?");

                    for (int i = 0;
                         i < rutas.getCampus().size(); i++) {
                        System.out.println(
                                (i + 1) + ". " +
                                        rutas.getCampus().get(i));
                    }

                    System.out.println("0. Regresar");

                    int hasta = numero(
                            "Destino", 0, rutas.getCampus().size());

                    if (hasta == 0) {
                        break;
                    }

                    if (desde == hasta) {
                        System.out.println(
                                "Origen y destino deben ser distintos.");
                        break;
                    }

                    String origen =
                            rutas.getCampus().get(desde - 1);

                    String destino =
                            rutas.getCampus().get(hasta - 1);

                    System.out.println(
                            rutas.consultarTrayecto(origen, destino));
                    break;
                }

                case 2: {
                    System.out.println(
                            "\n======= TRANSPORTES REGISTRADOS =======");

                    for (Servicio servicio : rutas.getServicios()) {
                        System.out.println(
                                "\n" + servicio.getId() +
                                        ". " + servicio.getNombre());

                        System.out.println(
                                "Tarifa: " +
                                        servicio.getTarifaTexto());

                        Ruta ruta = servicio.getRuta();

                        if (ruta.getCantidadTramos() == 0) {
                            System.out.println(
                                    "Recorrido: No registrado");
                        } else {
                            System.out.println(
                                    "Recorrido: " + ruta.getNombre());

                            for (int i = 0;
                                 i < ruta.getCantidadTramos(); i++) {
                                System.out.println(
                                        "  " + ruta.getTramo(i));
                            }
                        }
                    }
                    break;
                }
            }
        } while (op != 0);
    }

    // MODULO 2 - MARCOS

    private void menuMarcos() {
        int op;

        do {
            titulo("REPORTES DEL TRANSPORTE - MARCOS");

            System.out.println(
                    "1. Avisar que paso un transporte");
            System.out.println(
                    "2. Reportar problema del recorrido");
            System.out.println(
                    "3. Consultar reportes del transporte");
            System.out.println("0. Regresar");

            op = numero("Opcion", 0, 3);

            switch (op) {
                case 1: {
                    Servicio s = elegirServicio();

                    if (s == null) {
                        break;
                    }

                    String parada = elegirParada(s);

                    if (parada == null) {
                        break;
                    }

                    int hace = numero(
                            "Hace cuantos minutos paso", 0, 10080);

                    Paso p = reportes.registrarPaso(
                            s, parada, hace);

                    if (p == null) {
                        System.out.println(
                                "No se pudo guardar el reporte.");
                    } else {
                        System.out.println(
                                "REPORTE #" + p.getId() +
                                        " GUARDADO: " +
                                        s.getNombre() +
                                        " paso por " + parada +
                                        " hace " + hace + " min.");
                    }
                    break;
                }

                case 2: {
                    Servicio s = elegirServicio();

                    if (s == null) {
                        break;
                    }

                    int tramo = elegirTramo(s);

                    if (tramo < 0) {
                        break;
                    }

                    System.out.println(
                            "\nQue problema observaste?");
                    System.out.println("1. Retraso");
                    System.out.println("2. Accidente de transito");
                    System.out.println("3. Bus averiado");
                    System.out.println("4. Desvio o cierre de via");
                    System.out.println("5. Servicio suspendido");

                    int tipoNumero = numero("Problema", 1, 5);

                    String tipo = "";

                    switch (tipoNumero) {
                        case 1:
                            tipo = "RETRASO";
                            break;
                        case 2:
                            tipo = "ACCIDENTE";
                            break;
                        case 3:
                            tipo = "AVERIA";
                            break;
                        case 4:
                            tipo = "DESVIO";
                            break;
                        case 5:
                            tipo = "SUSPENSION";
                            break;
                    }

                    String descripcion = texto(
                            "Describe brevemente el problema");

                    int hace = numero(
                            "Hace cuantos minutos sucedio", 0, 10080);

                    Novedad n = reportes.registrarIncidente(
                            s, tramo, tipo, descripcion, hace);

                    if (n == null) {
                        System.out.println(
                                "No se pudo registrar el incidente.");
                    } else {
                        System.out.println(
                                "INCIDENTE #" + n.getId() +
                                        " GUARDADO");

                        System.out.println(
                                "Tipo: " + n.getTipo());

                        System.out.println(
                                "Gravedad: " + n.getGravedad());

                        System.out.println(
                                "Estado: " + n.getEstado());

                        System.out.println(
                                "Tramo: " +
                                        s.getRuta().getTramo(tramo));
                    }
                    break;
                }

                case 3: {
                    Servicio s = elegirServicio();

                    if (s == null) {
                        break;
                    }

                    System.out.println(
                            "\nULTIMOS PASOS OBSERVADOS:");

                    for (String parada :
                            s.getRuta().getParadas()) {

                        Paso ultimo =
                                reportes.ultimoPaso(s, parada);

                        if (ultimo == null) {
                            System.out.println(
                                    "- " + parada +
                                            ": sin reportes");
                        } else {
                            System.out.println(
                                    "- " + parada +
                                            ": hace " +
                                            reportes.minutosDesde(
                                                    ultimo.getFechaHora()) +
                                            " min");
                        }
                    }

                    System.out.println(
                            "\nPROBLEMAS REPORTADOS:");

                    boolean alguno = false;

                    for (Novedad n :
                            reportes.getIncidentes()) {

                        if (n.getServicio() == s) {
                            alguno = true;

                            System.out.println(
                                    "#" + n.getId() +
                                            " " + n.getTipo() +
                                            " | " +
                                            s.getRuta().getTramo(n.getTramo()) +
                                            " | " + n.getEstado() +
                                            " | hace " +
                                            reportes.minutosDesde(
                                                    n.getFechaHora()) +
                                            " min");
                        }
                    }

                    if (!alguno) {
                        System.out.println(
                                "Sin incidentes registrados.");
                    }
                    break;
                }
            }
        } while (op != 0);
    }

    // MODULO 3 - JOSUE

    private void verTiempos(Servicio s) {
        System.out.println(
                "\nTIEMPOS APROXIMADOS - " +
                        s.getNombre());

        System.out.println(
                "Recorrido: " +
                        s.getRuta().getNombre());

        if (s.getRuta().getParadas().isEmpty()) {
            System.out.println(
                    "Aun no hay paradas registradas para este transporte.");
            return;
        }

        if (reportes.hayIncidenteVigente(s)) {
            System.out.println(
                    "ATENCION: Hay un incidente reciente reportado.");

            System.out.println(
                    "Las estimaciones pueden verse afectadas.");
        }

        for (String parada :
                s.getRuta().getParadas()) {

            Paso p = reportes.ultimoPaso(s, parada);

            System.out.println("\n- " + parada);

            if (p == null) {
                System.out.println(
                        "  Ultimo reporte: Sin datos");

                System.out.println(
                        "  Espera: No calculable");
                continue;
            }

            int hace = reportes.minutosDesde(
                    p.getFechaHora());

            System.out.println(
                    "  Ultimo reporte: Hace " +
                            hace + " min");

            int intervalo =
                    estimaciones.intervaloUsado(s, parada);

            int real =
                    estimaciones.intervaloObservado(s, parada);

            if (real > 0) {
                System.out.println(
                        "  Intervalo observado: " +
                                real + " min");

            } else if (intervalo > 0) {
                System.out.println(
                        "  Frecuencia de referencia: " +
                                intervalo + " min");

            } else {
                System.out.println(
                        "  Frecuencia: No disponible");
            }

            if (reportes.hayIncidenteEnAcceso(s, parada)) {
                System.out.println(
                        "  AVISO: Incidente en el tramo de acceso.");

                System.out.println(
                        "  Espera: No confiable");

            } else {
                int espera =
                        estimaciones.esperaEstimativa(s, parada);

                if (espera >= 0) {
                    System.out.println(
                            "  Proximo paso aproximado: En " +
                                    espera + " min");

                } else {
                    System.out.println(
                            "  Espera: Sin estimacion confiable");
                }
            }
        }

        System.out.println(
                "\nLos tiempos son aproximados y no incluyen GPS.");
    }

    private void menuJosue() {
        int op;

        do {
            titulo("TIEMPOS DE ESPERA - JOSUE");

            System.out.println(
                    "1. Ver tiempos del bus universitario");
            System.out.println(
                    "2. Ver tiempos de las busetas");
            System.out.println("0. Regresar");

            op = numero("Opcion", 0, 2);

            switch (op) {
                case 1:
                    verTiempos(rutas.buscarServicio(1));
                    break;

                case 2:
                    verTiempos(rutas.buscarServicio(2));
                    break;
            }

        } while (op != 0);
    }

    // MODULO 4 - JAVIER

    private void mostrarObjetos() {
        if (objetos.getObjetos().isEmpty()) {
            System.out.println(
                    "No hay objetos reportados.");
            return;
        }

        for (ObjetoOlvidado o :
                objetos.getObjetos()) {

            System.out.println(
                    "#" + o.getId() +
                            " " + o.getTipo() +
                            " | " + o.getDescripcion() +
                            " | " + o.getEstado() +
                            " | " + o.getServicio().getNombre() +
                            " | " +
                            o.getServicio().getRuta().getTramo(
                                    o.getTramo()));
        }
    }

    private void mostrarCoincidencias(int id) {
        ObjetoOlvidado original =
                objetos.buscar(id);

        if (original == null) {
            System.out.println(
                    "No existe ese numero de reporte.");
            return;
        }

        ArrayList<ObjetoOlvidado> lista =
                objetos.coincidencias(id);

        if (lista.isEmpty()) {
            System.out.println(
                    "No hay posibles coincidencias para el objeto #" +
                            id);

        } else {
            System.out.println(
                    "\nPOSIBLES COINCIDENCIAS:");

            for (ObjetoOlvidado o : lista) {
                System.out.println(
                        "Reporte #" + o.getId() +
                                " | " + o.getTipo() +
                                " | " + o.getDescripcion() +
                                " | " + o.getEstado());
            }

            System.out.println(
                    "Verificar las pertenencias antes de entregarlas.");
        }
    }

    private void menuJavier() {
        int op;

        do {
            titulo(
                    "OBJETOS PERDIDOS Y ENCONTRADOS - JAVIER");

            System.out.println(
                    "1. Reportar objeto perdido");
            System.out.println(
                    "2. Reportar objeto encontrado");
            System.out.println(
                    "3. Consultar objetos reportados");
            System.out.println(
                    "4. Buscar posibles coincidencias");
            System.out.println(
                    "5. Actualizar estado de un objeto");
            System.out.println("0. Regresar");

            op = numero("Opcion", 0, 5);

            switch (op) {
                case 1:
                case 2: {
                    Servicio s = elegirServicio();

                    if (s == null) {
                        break;
                    }

                    int tramo = elegirTramo(s);

                    if (tramo < 0) {
                        break;
                    }

                    String tipo =
                            op == 1 ? "OLVIDADO" : "ENCONTRADO";

                    String descripcion = texto(
                            "Descripcion general del objeto");

                    int hace = numero(
                            "Hace cuantos minutos sucedio",
                            0, 10080);

                    ObjetoOlvidado o = objetos.registrar(
                            s, tramo, tipo, descripcion, hace);

                    if (o == null) {
                        System.out.println(
                                "No se pudo registrar el objeto.");
                    } else {
                        System.out.println(
                                "Objeto #" + o.getId() +
                                        " guardado | " + tipo +
                                        " | Pendiente");

                        mostrarCoincidencias(o.getId());
                    }
                    break;
                }

                case 3:
                    mostrarObjetos();
                    break;

                case 4: {
                    mostrarObjetos();

                    if (!objetos.getObjetos().isEmpty()) {
                        int id = numero(
                                "Numero del reporte",
                                1, 999999);

                        mostrarCoincidencias(id);
                    }
                    break;
                }

                case 5: {
                    mostrarObjetos();

                    if (objetos.getObjetos().isEmpty()) {
                        break;
                    }

                    int id = numero(
                            "Numero del reporte",
                            1, 999999);

                    System.out.println("1. Localizado");
                    System.out.println("2. Recuperado");

                    int e = numero(
                            "Nuevo estado", 1, 2);

                    String estado =
                            e == 1 ? "Localizado" : "Recuperado";

                    if (objetos.cambiarEstado(id, estado)) {
                        System.out.println(
                                "Estado actualizado.");
                    } else {
                        System.out.println(
                                "No se pudo actualizar el estado.");
                    }
                    break;
                }
            }
        } while (op != 0);
    }

    // MODULO 5 - FELIPE

    private void menuFelipe() {
        int op;

        do {
            titulo(
                    "PANEL GENERAL DEL SISTEMA - FELIPE");

            System.out.println(
                    "1. Ver resumen general");
            System.out.println(
                    "2. Ver actividad de los reportes");
            System.out.println(
                    "3. Ver alertas y asuntos pendientes");
            System.out.println("0. Regresar");

            op = numero("Opcion", 0, 3);

            switch (op) {
                case 1:
                    System.out.println(
                            "\nTransportes registrados: " +
                                    consultas.getCantidadServicios());

                    System.out.println(
                            "Reportes de paso: " +
                                    consultas.getCantidadReportesPaso());

                    System.out.println(
                            "Pasos durante la ultima hora: " +
                                    consultas.getPasosUltimaHora());

                    System.out.println(
                            "Incidentes vigentes: " +
                                    consultas.getIncidentesVigentes());

                    System.out.println(
                            "Objetos sin recuperar: " +
                                    consultas.getObjetosSinRecuperar());

                    System.out.println(
                            "Paradas con espera estimada: " +
                                    consultas.getParadasConEstimacion());
                    break;

                case 2:
                    System.out.println(
                            "\nACTIVIDAD REGISTRADA:");

                    System.out.println(
                            "Reportes de paso: " +
                                    consultas.getCantidadReportesPaso());

                    System.out.println(
                            "Pasos en los ultimos 60 min: " +
                                    consultas.getPasosUltimaHora());

                    System.out.println(
                            "Retrasos reportados: " +
                                    consultas.contarIncidentesPorTipo(
                                            "RETRASO"));

                    System.out.println(
                            "Accidentes reportados: " +
                                    consultas.contarIncidentesPorTipo(
                                            "ACCIDENTE"));

                    System.out.println(
                            "Objetos olvidados: " +
                                    consultas.contarObjetosPorTipo(
                                            "OLVIDADO"));

                    System.out.println(
                            "Objetos encontrados: " +
                                    consultas.contarObjetosPorTipo(
                                            "ENCONTRADO"));
                    break;

                case 3: {
                    System.out.println(
                            "\nINCIDENTES RECIENTES SIN RESOLVER:");

                    boolean hay = false;

                    for (Novedad n :
                            reportes.getIncidentes()) {

                        if (reportes.incidenteVigente(n)) {
                            hay = true;

                            System.out.println(
                                    "#" + n.getId() +
                                            " " + n.getTipo() +
                                            " | " +
                                            n.getServicio()
                                                    .getRuta()
                                                    .getTramo(n.getTramo()));
                        }
                    }

                    if (!hay) {
                        System.out.println(
                                "Sin incidentes vigentes.");
                    }

                    System.out.println(
                            "\nOBJETOS SIN RECUPERAR:");

                    boolean alguno = false;

                    for (ObjetoOlvidado o :
                            objetos.getObjetos()) {

                        if (!o.getEstado()
                                .equals("Recuperado")) {
                            alguno = true;

                            System.out.println(
                                    "#" + o.getId() +
                                            " " + o.getDescripcion() +
                                            " | " + o.getEstado());
                        }
                    }

                    if (!alguno) {
                        System.out.println(
                                "Sin objetos pendientes.");
                    }
                    break;
                }
            }
        } while (op != 0);
    }

    // DATOS DE PRUEBA

    private void datosDemo() {
        if (demoCargada) {
            System.out.println(
                    "Los datos de prueba ya fueron cargados.");
            return;
        }

        demoCargada = true;

        Servicio bus = rutas.buscarServicio(1);

        reportes.registrarPaso(bus, "UDLA Granados", 34);
        reportes.registrarPaso(bus, "UDLA Granados", 19);
        reportes.registrarPaso(bus, "UDLA Granados", 4);
        reportes.registrarPaso(bus, "UDLA Park", 9);
        reportes.registrarPaso(bus, "UDLA Arena", 12);
        reportes.registrarPaso(bus, "Metro Jipijapa", 17);

        objetos.registrar(
                bus, 2, "OLVIDADO", "Mochila negra", 8);

        System.out.println(
                "Datos de prueba cargados correctamente.");
    }

    // MENU PRINCIPAL

    public void ejecutar() {
        titulo("SISTEMA DE TRANSPORTE UDLA");

        int op;

        do {
            System.out.println(
                    "\n=============== MENU PRINCIPAL ===============");

            System.out.println(
                    "1. Juan   - Rutas y transporte");
            System.out.println(
                    "2. Marcos - Reportes del transporte");
            System.out.println(
                    "3. Josue  - Tiempos de espera");
            System.out.println(
                    "4. Javier - Objetos perdidos y encontrados");
            System.out.println(
                    "5. Felipe - Panel general del sistema");
            System.out.println(
                    "6. Cargar datos de prueba");
            System.out.println("0. Salir");

            op = numero("Seleccione modulo", 0, 6);

            switch (op) {
                case 1:
                    menuJuan();
                    break;
                case 2:
                    menuMarcos();
                    break;
                case 3:
                    menuJosue();
                    break;
                case 4:
                    menuJavier();
                    break;
                case 5:
                    menuFelipe();
                    break;
                case 6:
                    datosDemo();
                    break;
                case 0:
                    System.out.println("Hasta pronto.");
                    break;
            }

        } while (op != 0);
    }

    public static void main(String[] args) {
        new MainConsola().ejecutar();
    }
}



