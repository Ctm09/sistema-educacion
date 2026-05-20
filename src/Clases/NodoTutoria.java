package Clases;

import java.util.ArrayList;
import java.util.List;

public class NodoTutoria {

    public String nombreTutor;
    public List<String> especialidades;
    public int capacidadTutoria;
    public int estudiantesAsignados;
    public List<String> estudiantesActuales;

    public NodoTutoria izquierdo;
    public NodoTutoria derecho;

    public NodoTutoria(String nombreTutor) {
        this.nombreTutor = nombreTutor;
        this.especialidades = new ArrayList<>();
        this.estudiantesActuales = new ArrayList<>();
        this.capacidadTutoria = 5;
        this.estudiantesAsignados = 0;
        this.izquierdo = null;
        this.derecho = null;
    }

    public void agregarEspecialidad(String especialidad) {
        especialidades.add(especialidad);
    }
}
