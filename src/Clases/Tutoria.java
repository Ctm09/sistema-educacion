package Clases;

public class Tutoria {

    private String codigo;
    private String codigoDocente;
    private String codigoCurso;
    private String horaInicio;
    private String horaFin;
    private int capacidad;
    private String estado;
    private String apellido;
    private String curso;
    private int alumnosMatriculados;

    public Tutoria(String codigo, String codigoDocente, String apellido, String codigoCurso, String curso, String horaInicio, String horaFin, int capacidad, String estado) {
        this.codigo = codigo;
        this.codigoDocente = codigoDocente;
        this.apellido = apellido;
        this.codigoCurso = codigoCurso;
        this.curso = curso;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.capacidad = capacidad;
        this.estado = estado;
        this.alumnosMatriculados = 0;
    }

    public Tutoria() {
    }

    public String getCodigoDocente() {
        return codigoDocente;
    }

    public void setCodigoDocente(String codigoDocente) {
        this.codigoDocente = codigoDocente;
    }

    public String getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(String codigoCurso) {
        this.codigoCurso = codigoCurso;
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

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getAlumnosMatriculados() {
        return alumnosMatriculados;
    }

    public void matricularAlumno() {
        if (alumnosMatriculados < capacidad) {
            alumnosMatriculados++;
        } else {
            System.out.println("Capacidad máxima alcanzada.");
        }
    }

    public void setAlumnosMatriculados(int alumnosMatriculados) {
        this.alumnosMatriculados = alumnosMatriculados;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
