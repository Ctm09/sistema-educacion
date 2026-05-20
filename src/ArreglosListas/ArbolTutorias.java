package ArreglosListas;

import Clases.Curso;
import Clases.Docente;
import Clases.Tutoria;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArbolTutorias {

    private NodoTutoria raiz;
    private static final String ARCHIVO_TUTORIAS = "tutorias.txt";

    public ArbolTutorias() {
        this.raiz = null;
        cargarTutoriasDesdeArchivo();
    }

    // Método para insertar una nueva tutoría
    public void insertarTutoria(Tutoria tutoria) {
        raiz = insertarRecursivo(raiz, tutoria);
    }

    private NodoTutoria insertarRecursivo(NodoTutoria nodo, Tutoria tutoria) {
        // Si el árbol está vacío, crea un nuevo nodo
        if (nodo == null) {
            return new NodoTutoria(tutoria);
        }

        // Inserción basada en el código de docente como criterio de ordenamiento
        int comparacion = tutoria.getCodigoDocente().compareTo(nodo.getTutoria().getCodigoDocente());

        if (comparacion < 0) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), tutoria));
        } else if (comparacion > 0) {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), tutoria));
        }
        return nodo;
    }

    // Método para buscar una tutoría por código de docente
    public Tutoria buscarTutoria(String codigoDocente) {
        return buscarRecursivo(raiz, codigoDocente);
    }

    private Tutoria buscarRecursivo(NodoTutoria nodo, String codigoDocente) {
        // Si el nodo es nulo, no se encontró
        if (nodo == null) {
            return null;
        }

        int comparacion = codigoDocente.compareTo(nodo.getTutoria().getCodigoDocente());

        if (comparacion == 0) {
            return nodo.getTutoria();
        } else if (comparacion < 0) {
            return buscarRecursivo(nodo.getIzquierdo(), codigoDocente);
        } else {
            return buscarRecursivo(nodo.getDerecho(), codigoDocente);
        }
    }

    public void eliminarTutoria(String codigoDocente) {
        // Primero, verificar si la tutoría existe
        Tutoria tutoriaAEliminar = buscarTutoria(codigoDocente);

        if (tutoriaAEliminar == null) {
            System.out.println("No se encontró tutoría con código de docente: " + codigoDocente);
            return;
        }

        // Eliminar el nodo del árbol
        raiz = eliminarRecursivo(raiz, codigoDocente);

        // Guardar los cambios en el archivo
        guardarTutoriasEnArchivo();

        System.out.println("Tutoría eliminada: " + codigoDocente);
    }

    private NodoTutoria eliminarRecursivo(NodoTutoria nodo, String codigoDocente) {
        // Si el árbol está vacío
        if (nodo == null) {
            return null;
        }

        // Buscar el nodo a eliminar
        int comparacion = codigoDocente.compareTo(nodo.getTutoria().getCodigoDocente());

        if (comparacion < 0) {
            nodo.setIzquierdo(eliminarRecursivo(nodo.getIzquierdo(), codigoDocente));
        } else if (comparacion > 0) {
            nodo.setDerecho(eliminarRecursivo(nodo.getDerecho(), codigoDocente));
        } else {
            // Nodo encontrado, hay tres casos de eliminación

            // Caso 1: Nodo hoja (sin hijos)
            if (nodo.getIzquierdo() == null && nodo.getDerecho() == null) {
                return null;
            }

            // Caso 2: Nodo con un solo hijo
            if (nodo.getIzquierdo() == null) {
                return nodo.getDerecho();
            }
            if (nodo.getDerecho() == null) {
                return nodo.getIzquierdo();
            }

            // Caso 3: Nodo con dos hijos
            // Encontrar el sucesor (mínimo del subárbol derecho)
            NodoTutoria sucesor = encontrarMinimo(nodo.getDerecho());

            // Copiar datos del sucesor
            nodo.setTutoria(sucesor.getTutoria());

            // Eliminar el sucesor
            nodo.setDerecho(eliminarRecursivo(nodo.getDerecho(), sucesor.getTutoria().getCodigoDocente()));
        }

        return nodo;
    }

    // Método auxiliar para encontrar el nodo mínimo (más a la izquierda)
    private NodoTutoria encontrarMinimo(NodoTutoria nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }

    // Método para obtener todas las tutorías en orden
    public List<Tutoria> obtenerTutoriasOrdenadas() {
        List<Tutoria> tutorias = new ArrayList<>();
        recorridoInorden(raiz, tutorias);
        return tutorias;
    }

    private void recorridoInorden(NodoTutoria nodo, List<Tutoria> tutorias) {
        if (nodo != null) {
            recorridoInorden(nodo.getIzquierdo(), tutorias);
            tutorias.add(nodo.getTutoria());
            recorridoInorden(nodo.getDerecho(), tutorias);
        }
    }

    // Getter para la raíz (útil para recorridos externos)
    public NodoTutoria getRaiz() {
        return raiz;
    }

    // Método para obtener el número de tutorías
    public int cantidadTutorias() {
        return contarNodos(raiz);
    }

    private int contarNodos(NodoTutoria nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodos(nodo.getIzquierdo()) + contarNodos(nodo.getDerecho());
    }

    public NodoTutoria buscarTutoriaPorDocenteCodigo(String codigoDocente) {
        return buscarNodoPorDocenteCodigo(raiz, codigoDocente);
    }

    private NodoTutoria buscarNodoPorDocenteCodigo(NodoTutoria nodo, String codigoDocente) {
        if (nodo == null) {
            return null;
        }

        if (nodo.getTutoria().getCodigoDocente().equalsIgnoreCase(codigoDocente)) {
            return nodo;
        }

        // Recursively search left and right subtrees
        NodoTutoria nodoIzquierdo = buscarNodoPorDocenteCodigo(nodo.getIzquierdo(), codigoDocente);
        if (nodoIzquierdo != null) {
            return nodoIzquierdo;
        }

        return buscarNodoPorDocenteCodigo(nodo.getDerecho(), codigoDocente);
    }

    public String obtenerMatriculadosPorDocente(String codigoDocente) {
        Tutoria tutoria = buscarTutoria(codigoDocente);
        if (tutoria != null) {
            return tutoria.getAlumnosMatriculados() + "/" + tutoria.getCapacidad();
        } else {
            return "Docente no encontrado.";
        }
    }

    // Método para cargar las tutorías desde el archivo
    public void cargarTutoriasDesdeArchivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_TUTORIAS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Suponiendo que cada línea tiene el formato: codigoDocente,nombre,otrosDatos
                String[] datos = linea.split(",");
                if (datos.length >= 2) { // Asegurarse de que hay suficientes datos
                    String codigo = datos[0];
                    String codigoDocente = datos[1];
                    String apellido = datos[2];
                    String codigoCurso = datos[3];
                    String curso = datos[4];
                    String horaInicio = datos[5];
                    String horaFin = datos[6];
                    int capacidad = Integer.parseInt(datos[7]);
                    String estado = datos[8];
                    Tutoria tutoria = new Tutoria(codigo, codigoDocente, apellido, codigoCurso, curso, horaInicio, horaFin, capacidad, estado);
                    insertarTutoria(tutoria);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al cargar las tutorías desde el archivo: " + e.getMessage());
        }
    }

    public void guardarTutoriasEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_TUTORIAS))) {
            List<Tutoria> tutorias = obtenerTutoriasOrdenadas();

            // Verificar si la lista está vacía
            if (tutorias.isEmpty()) {
                System.out.println("No hay tutorías para guardar.");
                return;
            }

            for (Tutoria tutoria : tutorias) {
                String lineaArchivo = String.join(",",
                        tutoria.getCodigo(),
                        tutoria.getCodigoDocente(),
                        tutoria.getApellido(),
                        tutoria.getCodigoCurso(),
                        tutoria.getCurso(),
                        tutoria.getHoraInicio(),
                        tutoria.getHoraFin(),
                        String.valueOf(tutoria.getCapacidad()),
                        tutoria.getEstado()
                );

                bw.write(lineaArchivo);
                bw.newLine(); // Agregar nueva línea después de cada registro
            }

            System.out.println("Tutorías guardadas exitosamente. Total: " + tutorias.size());
        } catch (IOException e) {
            System.err.println("Error al guardar las tutorías en el archivo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Método para buscar una tutoría por su código
    public NodoTutoria buscarTutoriaPorCodigo(String codigo) {
        return buscarNodoPorCodigo(raiz, codigo);
    }

    private NodoTutoria buscarNodoPorCodigo(NodoTutoria nodo, String codigo) {
        if (nodo == null) {
            return null;
        }

        // Comparar el código de la tutoría actual con el código buscado
        if (nodo.getTutoria().getCodigo().equalsIgnoreCase(codigo)) {
            return nodo; // Si se encuentra, devolver el nodo
        }

        // Recursivamente buscar en el subárbol izquierdo y derecho
        NodoTutoria nodoIzquierdo = buscarNodoPorCodigo(nodo.getIzquierdo(), codigo);
        if (nodoIzquierdo != null) {
            return nodoIzquierdo; // Si se encuentra en el subárbol izquierdo, devolverlo
        }

        return buscarNodoPorCodigo(nodo.getDerecho(), codigo); // Buscar en el subárbol derecho
    }

// Método para obtener la cantidad de matriculados por código de tutoría
    public String obtenerMatriculadosPorTutoria(String codigoTutoria) {
        NodoTutoria nodoTutoria = buscarTutoriaPorCodigo(codigoTutoria);
        if (nodoTutoria != null) {
            Tutoria tutoria = nodoTutoria.getTutoria();
            return tutoria.getAlumnosMatriculados() + "/" + tutoria.getCapacidad();
        } else {
            return "Tutoría no encontrada.";
        }
    }

}
