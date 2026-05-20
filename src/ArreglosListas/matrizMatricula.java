package ArreglosListas;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class matrizMatricula {

    private static final String ARCHIVO_MATRICULAS = "matriculas.txt";

    // Método para guardar los datos de matrícula en un archivo de texto
    public static void guardarMatriculas(List<String[]> matriculas) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_MATRICULAS, true))) {
            for (String[] matricula : matriculas) {
                // Asegurarse de que no haya campos nulos
                for (int i = 0; i < matricula.length; i++) {
                    if (matricula[i] == null) {
                        matricula[i] = "";
                    }
                }

                // Crear línea con los datos separados por comas
                String linea = String.join(",", matricula);

                // Escribir la línea y añadir salto de línea
                writer.newLine();
                writer.write(linea);
                writer.newLine();
            }

            // Forzar la escritura al archivo
            writer.flush();
        } catch (IOException e) {
            System.err.println("Error al guardar matrículas: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Método para cargar las matrículas desde el archivo
    public static List<String[]> cargarMatriculas() {
        List<String[]> matriculas = new ArrayList<>();
        File archivo = new File(ARCHIVO_MATRICULAS);

        // Si el archivo no existe, crearlo
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
            } catch (IOException e) {
                System.err.println("Error al crear el archivo: " + e.getMessage());
                return matriculas;
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {  // Ignorar líneas vacías
                    String[] matricula = linea.split(",");
                    // Asegurarse de que el array tenga el tamaño correcto
                    if (matricula.length == 6) {  // Ajusta este número según tus columnas
                        matriculas.add(matricula);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al cargar matrículas: " + e.getMessage());
            e.printStackTrace();
        }

        return matriculas;
    }

    // Método para eliminar una matrícula
    public static void eliminarMatricula(String codigoMatricula) {
        List<String[]> matriculas = cargarMatriculas();
        List<String[]> matriculasActualizadas = new ArrayList<>();

        for (String[] matricula : matriculas) {
            if (!matricula[0].equals(codigoMatricula)) {
                matriculasActualizadas.add(matricula);
            }
        }

        // Sobreescribir el archivo con las matrículas actualizadas
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_MATRICULAS, false))) {
            for (String[] matricula : matriculasActualizadas) {
                String linea = String.join(",", matricula);
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al eliminar matrícula: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
