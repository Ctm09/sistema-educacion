package ArreglosListas;

import Clases.Docente;


public class Nodo {

    private Docente docente;
    private Nodo siguiente;

    public Nodo(Docente docente) {
        this.docente = docente;
        this.siguiente = null;
    }

    // Getters y Setters
    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
