package Clases;

public class RegistroTutoria {

    private String codigoRegistro;
    private String nombreTutor;
    private String curso;
    private String horaInicio;
    private String horaFin;
    private String codigoEstudiante;
    private String nombreEstudiante;

    public RegistroTutoria(String codigoRegistro, String nombreTutor, String curso, String horaInicio, String horaFin, String codigoEstudiante, String nombreEstudiante) {
        this.codigoRegistro = codigoRegistro;
        this.nombreTutor = nombreTutor;
        this.curso = curso;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.codigoEstudiante = codigoEstudiante;
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getCodigoRegistro() {
        return codigoRegistro;
    }

    public void setCodigoRegistro(String codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    public String getNombreTutor() {
        return nombreTutor;
    }

    public void setNombreTutor(String nombreTutor) {
        this.nombreTutor = nombreTutor;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public String getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public void setCodigoEstudiante(String codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

}
