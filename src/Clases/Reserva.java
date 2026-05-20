package Clases;

public class Reserva {

    private String codigoRegistro;
    private String codigoTutoria;
    private String tutorApellido;
    private String curso;
    private String horaInicio;
    private String horaFin;
    private String codigoAlumno;
    private String NombreAlumno;

    public Reserva(String codigoRegistro, String codigoTutoria, String tutorApellido, String curso, String horaInicio, String horaFin, String codigoAlumno, String NombreAlumno) {
        this.codigoRegistro = codigoRegistro;
        this.codigoTutoria = codigoTutoria;
        this.tutorApellido = tutorApellido;
        this.curso = curso;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.codigoAlumno = codigoAlumno;
        this.NombreAlumno = NombreAlumno;
    }

    public String getCodigoRegistro() {
        return codigoRegistro;
    }

    public void setCodigoRegistro(String codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    public String getCodigoTutoria() {
        return codigoTutoria;
    }

    public void setCodigoTutoria(String codigoTutoria) {
        this.codigoTutoria = codigoTutoria;
    }

    public String getTutorApellido() {
        return tutorApellido;
    }

    public void setTutorApellido(String tutorApellido) {
        this.tutorApellido = tutorApellido;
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

    public String getCodigoAlumno() {
        return codigoAlumno;
    }

    public void setCodigoAlumno(String codigoAlumno) {
        this.codigoAlumno = codigoAlumno;
    }

    public String getNombreAlumno() {
        return NombreAlumno;
    }

    public void setNombreAlumno(String NombreAlumno) {
        this.NombreAlumno = NombreAlumno;
    }

    
    
}
