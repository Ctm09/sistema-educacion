package ArreglosListas;

import Clases.Docente;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ListaEnlazadaDocente {

    private NodoDocente cabeza;
    private int tamaño;
    private final String archivo = "docentes.txt";

    public ListaEnlazadaDocente() {
        this.cabeza = null;
        this.tamaño = 0;
    }

    public void agregarDocente(Docente docente) {
        NodoDocente nuevoNodo = new NodoDocente(docente);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            NodoDocente temp = cabeza;
            while (temp.getSiguiente() != null) {
                temp = temp.getSiguiente();
            }
            temp.setSiguiente(nuevoNodo);
        }
        tamaño++;
        guardarDocentesEnArchivo(); // Guardar en el archivo después de agregar
    }

    public void agregarDocente(String codigo, String nombre, String apellido, String dni, int edad, String celular) {
        Docente docente = new Docente(codigo, nombre, apellido, dni, edad, celular);
        agregarDocente(docente);
    }

    public boolean eliminarDocente(String dni) {
        if (cabeza == null) {
            return false;
        }
        if (cabeza.getDocente().getDni().equalsIgnoreCase(dni)) {
            cabeza = cabeza.getSiguiente();
            tamaño--;
            guardarDocentesEnArchivo(); // Guardar en el archivo después de eliminar
            return true;
        }
        NodoDocente temp = cabeza;
        while (temp.getSiguiente() != null) {
            if (temp.getSiguiente().getDocente().getDni().equalsIgnoreCase(dni)) {
                temp.setSiguiente(temp.getSiguiente().getSiguiente());
                tamaño--;
                guardarDocentesEnArchivo(); // Guardar en el archivo después de eliminar
                return true;
            }
            temp = temp.getSiguiente();
        }
        return false;
    }

    public Docente buscarDocente(String dni) {
        NodoDocente temp = cabeza;
        while (temp != null) {
            if (temp.getDocente().getDni().equalsIgnoreCase(dni)) {
                return temp.getDocente();
            }
            temp = temp.getSiguiente();
        }
        return null;
    }

    public boolean modificarDocente(String codigo, String nombre, String apellido, String dni, int edad, String celular) {
        NodoDocente temp = cabeza;
        while (temp != null) {
            if (temp.getDocente().getCodigo().equals(codigo)) {
                temp.getDocente().setNombre(nombre);
                temp.getDocente().setApellido(apellido);
                temp.getDocente().setDni(dni);
                temp.getDocente().setEdad(edad);
                temp.getDocente().setCelular(celular);
                guardarDocentesEnArchivo(); // Guardar en el archivo después de modificar
                return true;
            }
            temp = temp.getSiguiente();
        }
        return false;
    }

    public Docente[] listarDocentes() {
        Docente[] doc = new Docente[tamaño];
        NodoDocente temp = cabeza;
        int indice = 0;
        while (temp != null) {
            doc[indice++] = temp.getDocente();
            temp = temp.getSiguiente();
        }
        return doc;
    }

    // Método para guardar docentes en un archivo
    public void guardarDocentesEnArchivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            NodoDocente temp = cabeza;
            while (temp != null) {
                // Escribe los datos del docente en un formato separado por comas
                Docente docente = temp.getDocente();
                writer.write(docente.getCodigo() + "," + docente.getNombre() + ","
                        + docente.getApellido() + "," + docente.getDni() + ","
                        + docente.getEdad() + "," + docente.getCelular());
                writer.newLine();
                temp = temp.getSiguiente();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Método para cargar docentes desde un archivo
    public void cargarDocentesDesdeArchivo() {
        File file = new File(archivo);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String linea;
                while ((linea = reader.readLine()) != null) {
                    String[] datos = linea.split(","); // Suponiendo que los datos están separados por comas
                    if (datos.length == 6) { // Asegúrate de que haya suficientes datos
                        String codigo = datos[0];
                        String nombre = datos[1];
                        String apellido = datos[2];
                        String dni = datos[3];
                        int edad = Integer.parseInt(datos[4]);
                        String celular = datos[5];
                        agregarDocente(codigo, nombre, apellido, dni, edad, celular);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.err.println("Error al convertir la edad de un docente: " + e.getMessage());
            }
        } else {
            System.out.println("El archivo no existe.");
        }
    }

    public Docente obtenerDocentePorCodigo(String codigo) {
        NodoDocente temp = cabeza;
        while (temp != null) {
            if (temp.getDocente().getCodigo().equals(codigo)) {
                return temp.getDocente();
            }
            temp = temp.getSiguiente();
        }
        return null; // Retorna null si no se encuentra el docente
    }

    public ArrayList<String> obtenerCodigosDocentes() {
        ArrayList<String> codigos = new ArrayList<>();
        NodoDocente temp = cabeza;
        while (temp != null) {
            if (temp.getDocente() != null) {  // Verificar si el docente no es null
                codigos.add(temp.getDocente().getCodigo());
            }
            temp = temp.getSiguiente();
        }
        return codigos; // Retorna un ArrayList con todos los códigos de los docentes
    }

    public ArrayList<Docente> obtenerTodosLosDocentes() {
        ArrayList<Docente> docentesList = new ArrayList<>();
        NodoDocente temp = cabeza;
        while (temp != null) {
            if (temp.getDocente() != null) {  // Verificar si el docente no es null
                docentesList.add(temp.getDocente());
            }
            temp = temp.getSiguiente();
        }
        return docentesList; // Retorna un ArrayList con todos los docentes
    }

}
