package Clases;

public class NodoArbol {

    private String codigoAlumno;
    private String nombre;
    private String apellido;
    private String dni;
    private double gpa;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol(String codigoAlumno, String nombre, String apellido, String dni, double gpa) {
        this.codigoAlumno = codigoAlumno;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.gpa = gpa;
        this.izquierdo = null;
        this.derecho = null;
    }

    public String getCodigoAlumno() {
        return codigoAlumno;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public double getGpa() {
        return gpa;
    }

    public NodoArbol getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbol getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }

    public void setCodigoAlumno(String codigoAlumno) {
        this.codigoAlumno = codigoAlumno;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

}
