package ArreglosListas;

import Clases.Alumno;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ArrayAlumno {

    private ArrayList<Alumno> listaAlumnos;
    private String archivo = "alumnos.txt";

    public ArrayAlumno() {
        listaAlumnos = new ArrayList<>();
        cargarAlumnosDesdeArchivo();
    }

    public void agregarAlumno(Alumno alumno) {
        listaAlumnos.add(alumno);
        guardarAlumnosEnArchivo();
    }

    public boolean modificarAlumno(String codigo, String nombre, String apellido, int edad, String celular) {
        for (Alumno alumno : listaAlumnos) {
            if (alumno.getCodigoAlumno().equals(codigo)) {
                alumno.setNombre(nombre);
                alumno.setApellido(apellido);
                alumno.setCelular(celular);
                alumno.setEdad(edad);
                guardarAlumnosEnArchivo();
                return true;
            }
        }
        return false;
    }

    public boolean eliminarAlumno(String dni) {
        for (int i = 0; i < listaAlumnos.size(); i++) {
            if (listaAlumnos.get(i).getDni().equals(dni)) {
                listaAlumnos.remove(i);
                guardarAlumnosEnArchivo();
                return true;
            }
        }
        return false;
    }

    public Alumno buscarAlumno(String dni) {
        for (Alumno alu : listaAlumnos) {
            if (alu.getDni().equals(dni)) {
                return alu;
            }
        }
        return null;
    }

    public ArrayList<Alumno> listarAlumnos() {
        return listaAlumnos;
    }

    public void ordenarPorNombre() {
        Collections.sort(listaAlumnos, new Comparator<Alumno>() {
            @Override
            public int compare(Alumno a1, Alumno a2) {
                return a1.getNombre().compareTo(a2.getNombre());
            }
        });
        guardarAlumnosEnArchivo();
    }

    public void ordenarPorCodigo() {
        Collections.sort(listaAlumnos, new Comparator<Alumno>() {
            @Override
            public int compare(Alumno a1, Alumno a2) {
                return a1.getCodigoAlumno().compareTo(a2.getCodigoAlumno());
            }
        });
        guardarAlumnosEnArchivo();
    }   

    // Métodos para trabajar con archivos
    private void cargarAlumnosDesdeArchivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 6) {
                    Alumno alumno = new Alumno(datos[0], datos[1], datos[2], datos[3], Integer.parseInt(datos[4]), datos[5]);
                    listaAlumnos.add(alumno);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar los alumnos desde el archivo: " + e.getMessage());
        }
    }

    private void guardarAlumnosEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
            for (Alumno alumno : listaAlumnos) {
                pw.println(alumno.getCodigoAlumno() + "," + alumno.getNombre() + "," + alumno.getApellido() + ","
                        + alumno.getDni() + "," + alumno.getEdad() + "," + alumno.getCelular());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar los alumnos en el archivo: " + e.getMessage());
        }
    }

    // Método para obtener todos los alumnos
    public ArrayList<Alumno> getAlumnos() {
        return listaAlumnos;
    }

    // Método para obtener un alumno por código
    public Alumno obtenerAlumnoPorCodigo(String codigo) {
        for (Alumno alumno : listaAlumnos) {
            if (alumno.getCodigoAlumno().equalsIgnoreCase(codigo)) {
                return alumno;
            }
        }
        return null;
    }

    // Método para obtener la lista de códigos de alumnos
    public ArrayList<String> obtenerCodigosAlumnos() {
        ArrayList<String> codigos = new ArrayList<>();
        for (Alumno alumno : listaAlumnos) {
            codigos.add(alumno.getCodigoAlumno());
        }
        return codigos;
    }

}
