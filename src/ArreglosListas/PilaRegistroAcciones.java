package ArreglosListas;

import java.io.*;
import java.util.LinkedList;

public class PilaRegistroAcciones {

    private static PilaRegistroAcciones instancia;
    private static final String NOMBRE_ARCHIVO = "registros.txt";
    private File archivo;

    private PilaRegistroAcciones() {
        archivo = new File(NOMBRE_ARCHIVO);
        crearArchivoSiNoExiste();
    }

    public static PilaRegistroAcciones getInstancia() {
        if (instancia == null) {
            instancia = new PilaRegistroAcciones();
        }
        return instancia;
    }

    private void crearArchivoSiNoExiste() {
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
            } catch (IOException ex) {
                System.err.println("Error al crear el archivo: " + ex.getMessage());
            }
        }
    }

    public void guardarRegistros(LinkedList<String> acciones) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(archivo))) {
            for (String accion : acciones) {
                writer.println(accion);
            }
        } catch (IOException ex) {
            System.err.println("Error al guardar los registros: " + ex.getMessage());
        }
    }

    public LinkedList<String> cargarRegistros() {
        LinkedList<String> registros = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                registros.add(linea);
            }
        } catch (IOException ex) {
            System.err.println("Error al cargar los registros: " + ex.getMessage());
        }
        return registros;
    }

    public void limpiarArchivo() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(archivo))) {

        } catch (IOException ex) {
            System.err.println("Error al limpiar el archivo: " + ex.getMessage());
        }
    }

    public void exportarRegistros(String contenido, File archivoDestino) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(archivoDestino))) {
            writer.write(contenido);
        }
    }
}
