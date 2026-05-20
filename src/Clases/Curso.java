package Clases;

public class Curso {
     private String codCurso;
    private int ciclo;
    private int creditos;
    private int horas;
    private String asignatura;

    public Curso() {
    }

    public Curso(String codCurso, int ciclo, int creditos, int horas, String asignatura) {
        this.codCurso = codCurso;
        this.ciclo = ciclo;
        this.creditos = creditos;
        this.horas = horas;
        this.asignatura = asignatura;
    }

    public String getCodCurso() {
        return codCurso;
    }

    public void setCodCurso(String codCurso) {
        this.codCurso = codCurso;
    }

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    @Override
    public String toString() {
        return "Curso{" + "codCurso=" + codCurso + ", ciclo=" + ciclo + ", creditos=" + creditos + ", horas=" + horas + ", asignatura=" + asignatura + '}';
    }
    
}