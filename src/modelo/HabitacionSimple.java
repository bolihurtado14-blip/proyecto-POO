package modelo;

public class HabitacionSimple extends Habitacion {
    
    private boolean tieneVistaExterior;

    public HabitacionSimple(boolean tieneVistaExterior, String numeroHabitacion, double precioBase, boolean estaDisponible) {
        super(numeroHabitacion, precioBase, estaDisponible);
        this.tieneVistaExterior = tieneVistaExterior;
    }

    @Override
    public double calcularCosto() {
        return getPrecioBase(); 
    }

    @Override
    public String mostrarInformacion() {
        return "Habitación Simple #" + getNumeroHabitacion() + 
               " | Vista Exterior: " + (tieneVistaExterior ? "Sí" : "No") +
               " | Precio: $" + calcularCosto() +
               " | Disponible: " + (isEstaDisponible() ? "Sí" : "No");
    }

    public boolean isTieneVistaExterior() {
        return tieneVistaExterior;
    }

    public void setTieneVistaExterior(boolean tieneVistaExterior) {
        this.tieneVistaExterior = tieneVistaExterior;
    }
}
