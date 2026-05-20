package Clases;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;

public class RegistroAcciones {

    private static RegistroAcciones instancia;
    private LinkedList<String> acciones;
    private static final int MAX_REGISTROS = 100;

    private RegistroAcciones() {
        acciones = new LinkedList<>();
    }

    public static RegistroAcciones getInstancia() {
        if (instancia == null) {
            instancia = new RegistroAcciones();
        }
        return instancia;
    }

    public void registrarAccion(String accion) {
        // Agregar timestamp si no tiene uno
        if (!accion.contains("Fecha: ")) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            accion += " - Fecha: " + sdf.format(new Date());
        }

        acciones.push(accion);

        // Mantener el límite de registros
        while (acciones.size() > MAX_REGISTROS) {
            acciones.removeLast();
        }
    }

    public LinkedList<String> obtenerAcciones() {
        return new LinkedList<>(acciones); // Retorna una copia para evitar modificaciones externas
    }

    public void limpiarRegistros() {
        acciones.clear();
    }

    public int cantidadRegistros() {
        return acciones.size();
    }
}
