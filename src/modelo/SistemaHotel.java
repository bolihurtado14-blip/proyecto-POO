package modelo;

import java.util.ArrayList;

public class SistemaHotel {

    private ArrayList<Huesped> listaHuespedes;
    private ArrayList<Habitacion> listaHabitaciones;
    private ArrayList<Reserva> listaReservas;

    public SistemaHotel() {
        this.listaHuespedes = new ArrayList<>();
        this.listaHabitaciones = new ArrayList<>();
        this.listaReservas = new ArrayList<>();
    }

    // --- Huespedes ---
    public void agregarHuesped(Huesped huesped) {
        listaHuespedes.add(huesped);
    }

    public void eliminarHuesped(Huesped huesped) {
        listaHuespedes.remove(huesped);
    }

    public Huesped buscarHuespedPorDocumento(String doc) {
        for (Huesped h : listaHuespedes) {
            if (h.getDocumentoIdentidad().equals(doc)) {
                return h;
            }
        }
        return null;
    }

    public void agregarHabitacion(Habitacion habitacion) {
        listaHabitaciones.add(habitacion);
    }

    public void eliminarHabitacion(Habitacion habitacion) {
        listaHabitaciones.remove(habitacion);
    }

    public Habitacion buscarHabitacionPorNumero(String numero) {
        for (Habitacion h : listaHabitaciones) {
            if (h.getNumeroHabitacion().equals(numero)) {
                return h;
            }
        }
        return null;
    }

    // --- Reservas ---
    public void agregarReserva(Reserva reserva) {
        listaReservas.add(reserva);
    }

    public void cancelarReserva(Reserva reserva) {
        listaReservas.remove(reserva);
    }

    public Reserva buscarReservaPorId(String id) {
        for (Reserva r : listaReservas) {
            if (r.getIdReserva().equals(id)) {
                return r;
            }
        }
        return null;
    }

    // --- Getters ---
    public ArrayList<Huesped> getListaHuespedes() {
        return listaHuespedes;
    }

    public ArrayList<Habitacion> getListaHabitaciones() {
        return listaHabitaciones;
    }

    public ArrayList<Reserva> getListaReservas() {
        return listaReservas;
    }
}
