package ArreglosListas;

import Clases.Docente;


public class NodoDocente {

    private Docente docente;
    private NodoDocente siguiente;

    public NodoDocente(Docente docente) {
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

    public NodoDocente getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDocente siguiente) {
        this.siguiente = siguiente;
    }
}
