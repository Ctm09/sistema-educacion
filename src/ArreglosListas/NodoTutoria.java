package ArreglosListas;

import Clases.Tutoria;

public class NodoTutoria {

    private Tutoria tutoria;
    private NodoTutoria izquierdo;
    private NodoTutoria derecho;

    public NodoTutoria(Tutoria tutoria) {
        this.tutoria = tutoria;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Tutoria getTutoria() {
        return tutoria;
    }

    public void setTutoria(Tutoria tutoria) {
        this.tutoria = tutoria;
    }

    public NodoTutoria getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoTutoria izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoTutoria getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoTutoria derecho) {
        this.derecho = derecho;
    }
}
