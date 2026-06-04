package modelo;

public class HabitacionDoble extends Habitacion {

    private int cantidadCamas;

    public HabitacionDoble(int cantidadCamas, String numeroHabitacion, double precioBase, boolean estaDisponible) {
        super(numeroHabitacion, precioBase, estaDisponible);
        this.cantidadCamas = cantidadCamas;
    }

    @Override
    public double calcularCosto() {
        return getPrecioBase() + (cantidadCamas * 20);
    }

    @Override
    public String mostrarInformacion() {
        return "Habitación Doble #" + getNumeroHabitacion() + 
               " | Camas: " + cantidadCamas +
               " | Precio: $" + calcularCosto() +
               " | Disponible: " + (isEstaDisponible() ? "Sí" : "No");
    }

    public int getCantidadCamas() {
        return cantidadCamas;
    }

    public void setCantidadCamas(int cantidadCamas) {
        this.cantidadCamas = cantidadCamas;
    }

}
