package Clases;

public class EventoExamen {
    private String tipoExamen;
    private String curso;
    private String semana;

    // Constructor
    public EventoExamen(String tipoExamen, String curso, String semana) {
        this.tipoExamen = tipoExamen;
        this.curso = curso;
        this.semana = semana;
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

    @Override
    public String toString() {
        return tipoExamen + "," + curso + "," + semana; // Forma de almacenar los datos
    }
}
