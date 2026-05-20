package ArreglosListas;

import Clases.Curso;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class vectorCurso {

    private Curso[] cursos;
    private int cantCursos;
    private static final int maxCursos = 7;
    private static final String FILE_NAME = "cursos.txt";

    public vectorCurso() {
        this.cursos = new Curso[maxCursos];
        this.cantCursos = 0;
        cargarCursosDesdeArchivo();
    }

    // Método para agregar un curso y guardar en el archivo
    public boolean agregarCurso(String codigo, int ciclo, int creditos, int horas, String asignatura) {
        if (buscarCurso(codigo) != null) {
            return false; // No agregar si el curso ya existe
        }
        if (cantCursos < maxCursos) {
            cursos[cantCursos] = new Curso(codigo, ciclo, creditos, horas, asignatura);
            cantCursos++;
            return true;
        }
        return false;
    }

    // Método para buscar un curso por su código
    public Curso buscarCurso(String codigo) {
        for (int i = 0; i < cantCursos; i++) {
            if (cursos[i].getCodCurso().equalsIgnoreCase(codigo)) {
                return cursos[i];
            }
        }
        return null;
    }

    // Método para modificar un curso existente y guardar cambios en el archivo
    public boolean modificarCurso(String codigo, int ciclo, int creditos, int horas, String asignatura) {
        Curso cursoExistente = buscarCurso(codigo);
        if (cursoExistente != null) {
            cursoExistente.setCiclo(ciclo);
            cursoExistente.setCreditos(creditos);
            cursoExistente.setHoras(horas);
            cursoExistente.setAsignatura(asignatura);
            guardarCursosEnArchivo(); // Guardar los cambios en el archivo
            return true;
        }
        return false;
    }

    // Método para eliminar un curso por su código
    public boolean eliminarCurso(String codigo) {
        for (int i = 0; i < cantCursos; i++) {
            if (cursos[i].getCodCurso().equals(codigo)) {
                for (int j = i; j < cantCursos - 1; j++) {
                    cursos[j] = cursos[j + 1];
                }
                cursos[cantCursos - 1] = null;
                cantCursos--;
                guardarCursosEnArchivo(); // Guardar los cambios en el archivo
                return true;
            }
        }
        return false;
    }

    // Método para listar los cursos
    public Curso[] listarCursos() {
        Curso[] cursosValidos = new Curso[cantCursos];
        for (int i = 0; i < cantCursos; i++) {
            cursosValidos[i] = cursos[i];
        }
        return cursosValidos;
    }

    // Método para cargar los cursos desde el archivo
    public void cargarCursosDesdeArchivo() {
        try (BufferedReader reader = new BufferedReader(new FileReader("cursos.txt"))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) { // Asegúrate de que la línea tenga todos los datos
                    String codigo = datos[0];
                    int ciclo = Integer.parseInt(datos[1]);
                    int creditos = Integer.parseInt(datos[2]);
                    int horas = Integer.parseInt(datos[3]);
                    String asignatura = datos[4];

                    if (buscarCurso(codigo) == null) {
                        agregarCurso(codigo, ciclo, creditos, horas, asignatura);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al cargar los cursos desde el archivo.");
        }
    }

    // Método para guardar los cursos en el archivo
    public void guardarCursosEnArchivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("cursos.txt"))) {
            for (int i = 0; i < cantCursos; i++) {
                if (cursos[i] != null) {
                    writer.write(cursos[i].getCodCurso() + ","
                            + cursos[i].getCiclo() + ","
                            + cursos[i].getCreditos() + ","
                            + cursos[i].getHoras() + ","
                            + cursos[i].getAsignatura());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al guardar los cursos en el archivo.");
        }
    }

    // Método para obtener un curso por código
    public Curso obtenerCursoPorCodigo(String codigo) {
        for (Curso curso : cursos) {
            if (curso.getCodCurso().equals(codigo)) {
                return curso;
            }
        }
        return null;
    }

    // Método para obtener la lista de códigos de cursos
    public ArrayList<String> obtenerCodigosCursos() {
        ArrayList<String> codigos = new ArrayList<>();
        for (Curso curso : cursos) {
            if (curso != null) {  // Verificar si el curso no es null
                codigos.add(curso.getCodCurso());
            }
        }
        return codigos;
    }
    public ArrayList<Curso> obtenerTodosLosCursos() {
    ArrayList<Curso> cursosList = new ArrayList<>();
    for (Curso curso : cursos) {
        if (curso != null) {
            cursosList.add(curso);
        }
    }
    return cursosList;
}
}
