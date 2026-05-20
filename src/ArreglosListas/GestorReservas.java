package ArreglosListas;

import Clases.Reserva;
import java.io.*;
import java.util.LinkedList;

public class GestorReservas {

    private LinkedList<Reserva> reservas;
    private static final String ARCHIVO_RESERVAS = "reservas.txt";

    public GestorReservas() {
        this.reservas = cargarReservas();
    }

    private LinkedList<Reserva> cargarReservas() {
        LinkedList<Reserva> listaReservas = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_RESERVAS))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 8) {
                    Reserva reserva = new Reserva(
                            datos[0], // codigoRegistro
                            datos[1], // codigoTutoria
                            datos[2], // tutorApellido
                            datos[3], // curso
                            datos[4], // horaInicio
                            datos[5], // horaFin
                            datos[6], // codigoAlumno
                            datos[7]
                    );
                    listaReservas.add(reserva);
                }
            }
        } catch (IOException e) {
            System.out.println("No se encontró el archivo de reservas. Se creará uno nuevo.");
            // Aquí podrías crear el archivo si no existe, si es necesario
        }
        return listaReservas;
    }

    public void registrarReserva(Reserva reserva) {
        // Verificar si la reserva ya existe
        for (Reserva r : reservas) {
            if (r.getCodigoRegistro().equals(reserva.getCodigoRegistro())) {
                System.out.println("La reserva ya existe.");
                return;
            }
        }

        reservas.add(reserva);
        guardarReservas();
    }

    public void eliminarReserva(String codigoRegistro) {
        reservas.removeIf(r -> r.getCodigoRegistro().equalsIgnoreCase(codigoRegistro));
        guardarReservas();
    }

    private void guardarReservas() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_RESERVAS))) {
            for (Reserva reserva : reservas) {
                writer.write(
                        reserva.getCodigoRegistro() + ","
                        + reserva.getCodigoTutoria() + ","
                        + reserva.getTutorApellido() + ","
                        + reserva.getCurso() + ","
                        + reserva.getHoraInicio() + ","
                        + reserva.getHoraFin() + ","
                        + reserva.getCodigoAlumno() + ","
                        + reserva.getNombreAlumno()
                );
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public LinkedList<Reserva> obtenerReservas() {
        return reservas;
    }

    public Reserva buscarReservaPorCodigo(String codigoRegistro) {
        for (Reserva reserva : reservas) {
            if (reserva.getCodigoRegistro().equalsIgnoreCase(codigoRegistro)) {
                return reserva;
            }
        }
        return null;
    }
}
