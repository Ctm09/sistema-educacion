package ArreglosListas;

public class NodoExamen {

    String tipoExamen;
    String curso;
    String semana;
    NodoExamen siguiente; // Puntero al siguiente examen

    // Constructor
    public NodoExamen(String tipoExamen, String curso, String semana) {
        this.tipoExamen = tipoExamen;
        this.curso = curso;
        this.semana = semana;
        this.siguiente = null; // Inicialmente no apunta a nada
    }

    public String getTipoExamen() {
        return tipoExamen;
    }

    public void setTipoExamen(String tipoExamen) {
        this.tipoExamen = tipoExamen;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getSemana() {
        return semana;
    }

    public void setSemana(String semana) {
        this.semana = semana;
    }

    public NodoExamen getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoExamen siguiente) {
        this.siguiente = siguiente;
    }
}
