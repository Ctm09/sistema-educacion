package ArreglosListas;

import Clases.NodoArbol;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ArbolAlumnos {

    private NodoArbol raiz;
    private static final String NOMBRE_ARCHIVO = "Notas.txt";

    public ArbolAlumnos() {
        this.raiz = null;
    }

    public void insertarAlumno(String codigoAlumno, String nombre, String apellido, String dni, double gpa) {
        raiz = insertarRecursivo(raiz, codigoAlumno, nombre, apellido, dni, gpa);
    }

    private NodoArbol insertarRecursivo(NodoArbol actual, String codigoAlumno, String nombre, String apellido, String dni, double gpa) {
        if (actual == null) {
            return new NodoArbol(codigoAlumno, nombre, apellido, dni, gpa);
        }

        if (gpa < actual.getGpa()) {
            actual.setIzquierdo(insertarRecursivo(actual.getIzquierdo(), codigoAlumno, nombre, apellido, dni, gpa));
        } else {
            actual.setDerecho(insertarRecursivo(actual.getDerecho(), codigoAlumno, nombre, apellido, dni, gpa));
        }

        return balancear(actual);
    }

    private NodoArbol balancear(NodoArbol nodo) {
        if (nodo == null) {
            return null;
        }

        int factorEquilibrio = obtenerFactorEquilibrio(nodo);

        if (factorEquilibrio > 1 && obtenerFactorEquilibrio(nodo.getIzquierdo()) >= 0) {
            return rotacionDerecha(nodo);
        }

        if (factorEquilibrio < -1 && obtenerFactorEquilibrio(nodo.getDerecho()) <= 0) {
            return rotacionIzquierda(nodo);
        }

        if (factorEquilibrio > 1 && obtenerFactorEquilibrio(nodo.getIzquierdo()) < 0) {
            nodo.setIzquierdo(rotacionIzquierda(nodo.getIzquierdo()));
            return rotacionDerecha(nodo);
        }

        if (factorEquilibrio < -1 && obtenerFactorEquilibrio(nodo.getDerecho()) > 0) {
            nodo.setDerecho(rotacionDerecha(nodo.getDerecho()));
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    private NodoArbol rotacionDerecha(NodoArbol y) {
        NodoArbol x = y.getIzquierdo();
        NodoArbol T2 = x.getDerecho();

        x.setDerecho(y);
        y.setIzquierdo(T2);

        return x;
    }

    private NodoArbol rotacionIzquierda(NodoArbol x) {
        NodoArbol y = x.getDerecho();
        NodoArbol T2 = y.getIzquierdo();

        y.setIzquierdo(x);
        x.setDerecho(T2);

        return y;
    }

    private int obtenerFactorEquilibrio(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        return obtenerAltura(nodo.getIzquierdo()) - obtenerAltura(nodo.getDerecho());
    }

    public NodoArbol buscarAlumnoPorCodigo(String codigo) {
        return buscarPorCodigoRecursivo(raiz, codigo);
    }

    private NodoArbol buscarPorCodigoRecursivo(NodoArbol actual, String codigo) {
        if (actual == null || actual.getCodigoAlumno().equals(codigo)) {
            return actual;
        }

        return buscarPorCodigoRecursivo(actual.getIzquierdo(), codigo) != null
                ? buscarPorCodigoRecursivo(actual.getIzquierdo(), codigo)
                : buscarPorCodigoRecursivo(actual.getDerecho(), codigo);
    }

    public NodoArbol obtenerMejorAlumno() {
        if (raiz == null) {
            return null;
        }
        NodoArbol actual = raiz;
        while (actual.getDerecho() != null) {
            actual = actual.getDerecho();
        }
        return actual;
    }

    public NodoArbol obtenerAlumnoEnRiesgo() {
        if (raiz == null) {
            return null;
        }
        NodoArbol actual = raiz;
        while (actual.getIzquierdo() != null) {
            actual = actual.getIzquierdo();
        }
        return actual;
    }

    // Recorridos
    public List<NodoArbol> obtenerListadoInorden() {
        List<NodoArbol> lista = new ArrayList<>();
        recorridoInorden(raiz, lista);
        return lista;
    }

    private void recorridoInorden(NodoArbol nodo, List<NodoArbol> lista) {
        if (nodo != null) {
            recorridoInorden(nodo.getIzquierdo(), lista);
            lista.add(nodo);
            recorridoInorden(nodo.getDerecho(), lista);
        }
    }

    // Altura del árbol
    public int obtenerAltura() {
        return obtenerAltura(raiz);
    }

    private int obtenerAltura(NodoArbol nodo) {
        if (nodo == null) {
            return -1;
        }
        return 1 + Math.max(obtenerAltura(nodo.getIzquierdo()), obtenerAltura(nodo.getDerecho()));
    }

    public static void guardarArbolEnArchivo(ArbolAlumnos arbol) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))) {
            List<NodoArbol> alumnos = arbol.obtenerListadoInorden();

            writer.write(String.valueOf(alumnos.size()));
            writer.newLine();

            for (NodoArbol alumno : alumnos) {
                String linea = String.format("%s,%s,%s,%s,%.2f",
                        alumno.getCodigoAlumno(),
                        alumno.getNombre(),
                        alumno.getApellido(),
                        alumno.getDni(),
                        alumno.getGpa());
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar en archivo: " + e.getMessage());
        }
    }

    public static ArbolAlumnos cargarArbolDesdeArchivo() {
        ArbolAlumnos arbol = new ArbolAlumnos();
        File archivo = new File(NOMBRE_ARCHIVO);

        if (!archivo.exists()) {
            return arbol; // Retorna un árbol vacío si el archivo no existe
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            // Leer cantidad de alumnos
            String primeraLinea = reader.readLine();
            if (primeraLinea == null) {
                return arbol;
            }

            int cantidadAlumnos = Integer.parseInt(primeraLinea);

            // Leer cada alumno
            for (int i = 0; i < cantidadAlumnos; i++) {
                String linea = reader.readLine();
                if (linea != null) {
                    String[] datos = linea.split(",");
                    if (datos.length == 5) {
                        arbol.insertarAlumno(
                                datos[0], // código
                                datos[1], // nombre
                                datos[2], // apellido
                                datos[3], // dni
                                Double.parseDouble(datos[4]) // gpa
                        );
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar desde archivo: " + e.getMessage());
        }

        return arbol;
    }

    public void eliminarAlumno(String codigoAlumno) {
        raiz = eliminarRecursivo(raiz, codigoAlumno);
    }

    private NodoArbol eliminarRecursivo(NodoArbol actual, String codigoAlumno) {
        // Si el árbol está vacío
        if (actual == null) {
            return null;
        }

        if (codigoAlumno.compareTo(actual.getCodigoAlumno()) < 0) {
            actual.setIzquierdo(eliminarRecursivo(actual.getIzquierdo(), codigoAlumno));
        } else if (codigoAlumno.compareTo(actual.getCodigoAlumno()) > 0) {
            actual.setDerecho(eliminarRecursivo(actual.getDerecho(), codigoAlumno));
        } else {

            if (actual.getIzquierdo() == null && actual.getDerecho() == null) {
                return null;
            }

            if (actual.getIzquierdo() == null) {
                return actual.getDerecho();
            }
            if (actual.getDerecho() == null) {
                return actual.getIzquierdo();
            }

            NodoArbol sucesor = encontrarSucesor(actual.getDerecho());
            actual.setCodigoAlumno(sucesor.getCodigoAlumno());
            actual.setNombre(sucesor.getNombre());
            actual.setApellido(sucesor.getApellido());
            actual.setDni(sucesor.getDni());
            actual.setGpa(sucesor.getGpa());

            actual.setDerecho(eliminarRecursivo(actual.getDerecho(), sucesor.getCodigoAlumno()));
        }

        return balancear(actual);
    }

    private NodoArbol encontrarSucesor(NodoArbol nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }
}
