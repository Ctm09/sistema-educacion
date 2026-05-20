package clases;

import Clases.Alumno;
import Clases.Curso;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Matricula {

    private String codMatricula;
    private String fecha;
    private Alumno alumno;  // Relación con Alumno (solo usaremos nombre y DNI)
    private Curso curso;    // Relación con Curso (solo usaremos código y nombre)

    public Matricula(String codMatricula, String fecha, Alumno alumno, Curso curso) {
        this.codMatricula = codMatricula;
        this.fecha = fecha;
        this.alumno = alumno;
        this.curso = curso;
    }

    // Getters
    public String getCodMatricula() {
        return codMatricula;
    }

    public String getFecha() {
        return fecha;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public Curso getCurso() {
        return curso;
    }

    // Método para guardar la matrícula en el archivo TXT
    public void guardarEnArchivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("matricula.txt", true))) {
            writer.write("Código Matrícula: " + codMatricula + "\n");
            writer.write("Fecha: " + fecha + "\n");
            writer.write("Alumno: " + alumno.getNombre() + " - DNI: " + alumno.getDni() + "\n");
            writer.write("Curso: " + curso.getCodCurso() + " - Nombre Curso: " + curso.getAsignatura()+ "\n");
            writer.write("-----------------------------\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
