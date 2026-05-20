package ArreglosListas;

import java.util.ArrayList;
import java.io.*;

public class ListaCircularExamenes {

    private NodoExamen cabeza;
    private NodoExamen cola;

    // Constructor de la lista circular
    public ListaCircularExamenes() {
        this.cabeza = null;
        this.cola = null;

        try {
            cargarExamenesDesdeArchivo("examenes.txt");
        } catch (IOException e) {
            System.out.println("No se pudo cargar los exámenes desde el archivo: " + e.getMessage());
        }
    }

    // Agregar un examen a la lista circular
    public boolean agregarExamen(String tipoExamen, String curso, String semana) {
        NodoExamen nuevoExamen = new NodoExamen(tipoExamen, curso, semana);

        if (cabeza == null) {
            cabeza = nuevoExamen;
            cola = nuevoExamen;
            cola.siguiente = cabeza;
        } else {
            cola.siguiente = nuevoExamen;
            cola = nuevoExamen;
            cola.siguiente = cabeza;
        }

        try {
            guardarExamenesEnArchivo("examenes.txt");
        } catch (IOException e) {
            System.out.println("Error al guardar el examen: " + e.getMessage());
        }

        return true;
    }

    // Mostrar todos los exámenes en la lista circular
    public ArrayList<String[]> mostrarExamenes() {
        ArrayList<String[]> examenes = new ArrayList<>();
        if (cabeza == null) {
            return examenes;  // Si no hay exámenes, devolver una lista vacía
        }

        NodoExamen actual = cabeza;  // Empezamos desde la cabeza
        do {
            // Agregar los datos del examen actual a la lista
            examenes.add(new String[]{actual.tipoExamen, actual.curso, actual.semana});
            actual = actual.siguiente;  // Mover al siguiente nodo
        } while (actual != cabeza);  // Si llegamos a la cabeza nuevamente, terminamos

        return examenes;
    }

    // Asignar el siguiente examen (rotación)
    public NodoExamen asignarSiguienteExamen() {
        if (cabeza == null) {
            return null;  // No hay exámenes disponibles en la lista
        }

        NodoExamen actual = cabeza;  // Empezamos desde la cabeza
        cabeza = cabeza.siguiente;  // Mover la cabeza al siguiente examen
        return actual;  // Retornar el examen que se acaba de asignar
    }

    // Método para guardar los exámenes en un archivo
    public void guardarExamenesEnArchivo(String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            if (cabeza == null) {
                return;  // Si no hay exámenes, no hacemos nada
            }
            NodoExamen actual = cabeza;
            do {
                // Guardar los datos del examen en el archivo
                writer.write(actual.tipoExamen + "," + actual.curso + "," + actual.semana);
                writer.newLine();
                actual = actual.siguiente;  // Avanzamos al siguiente examen
            } while (actual != cabeza);  // Continuamos hasta volver a la cabeza
        }
    }

    // Método para cargar los exámenes desde un archivo
    public void cargarExamenesDesdeArchivo(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] datos = line.split(",");
                if (datos.length == 3) {
                    String tipoExamen = datos[0];
                    String curso = datos[1];
                    String semana = datos[2];
                    agregarExamen(tipoExamen, curso, semana);  // Agregar el examen a la lista
                }
            }
        }
    }

    public boolean eliminarExamen(int indice) {
        if (cabeza == null) {
            return false; // Lista vacía, no se puede eliminar
        }

        NodoExamen actual = cabeza;
        NodoExamen anterior = cola;
        int contador = 0;

        if (indice == 0) {
            if (cabeza == cola) {
                cabeza = null;
                cola = null;
            } else {
                cabeza = cabeza.siguiente;
                cola.siguiente = cabeza;
            }
            guardarCambios();
            return true;
        }

        do {
            if (contador == indice) {
                anterior.siguiente = actual.siguiente;
                if (actual == cola) {
                    cola = anterior;
                }
                guardarCambios();
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
            contador++;
        } while (actual != cabeza);

        return false;
    }

    public NodoExamen getNodoEnPosicion(int posicion) {
        if (cabeza == null) {
            return null;  // La lista está vacía
        }

        NodoExamen actual = cabeza;
        int contador = 0;

        do {
            if (contador == posicion) {
                return actual;  // Devolver el nodo en la posición solicitada
            }
            actual = actual.siguiente;
            contador++;
        } while (actual != cabeza);

        return null;  // Si no se encuentra, retornar null (esto solo debería ocurrir si el índice está fuera de rango)
    }

    private void guardarCambios() {
        try {
            guardarExamenesEnArchivo("examenes.txt");
        } catch (IOException e) {
            System.out.println("Error al guardar cambios: " + e.getMessage());
        }
    }

    public int contarExamenes() {
        if (cabeza == null) {
            return 0;
        }

        int contador = 0;
        NodoExamen actual = cabeza;
        do {
            contador++;
            actual = actual.siguiente;
        } while (actual != cabeza);

        return contador;
    }

    public ArrayList<String[]> buscarExamenesPorCurso(String curso) {
        ArrayList<String[]> examenesDelCurso = new ArrayList<>();

        if (cabeza == null) {
            return examenesDelCurso;
        }

        NodoExamen actual = cabeza;
        do {
            if (actual.getCurso().equalsIgnoreCase(curso)) {
                examenesDelCurso.add(new String[]{
                    actual.getTipoExamen(),
                    actual.getCurso(),
                    actual.getSemana()
                });
            }
            actual = actual.siguiente;
        } while (actual != cabeza);

        return examenesDelCurso;
    }
}
