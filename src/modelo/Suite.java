package modelo;

public class Suite extends Habitacion {

    private boolean tieneJacuzzi;

    public Suite(boolean tieneJacuzzi, String numeroHabitacion, double precioBase, boolean estaDisponible) {
        super(numeroHabitacion, precioBase, estaDisponible);
        this.tieneJacuzzi = tieneJacuzzi;
    }

    @Override
    public double calcularCosto() {
        return getPrecioBase() + (tieneJacuzzi ? 50 : 0);
    }

    @Override
    public String mostrarInformacion() {
        return "Suite #" + getNumeroHabitacion() + 
               " | Jacuzzi: " + (tieneJacuzzi ? "Sí" : "No") +
               " | Precio: $" + calcularCosto() +
               " | Disponible: " + (isEstaDisponible() ? "Sí" : "No");
    }

    public boolean isTieneJacuzzi() {
        return tieneJacuzzi;
    }

    public void setTieneJacuzzi(boolean tieneJacuzzi) {
        this.tieneJacuzzi = tieneJacuzzi;
    }

}
