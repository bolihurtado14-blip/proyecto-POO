package modelo;

public abstract class Habitacion {
 
    private String numeroHabitacion;
    private double precioBase;
    private boolean estaDisponible;
 
    public Habitacion(String numeroHabitacion, double precioBase, boolean estaDisponible) {
        this.numeroHabitacion = numeroHabitacion;
        this.precioBase = precioBase;
        this.estaDisponible = estaDisponible;
    }
 
    // Métodos abstractos para aplicar Polimorfismo
    public abstract double calcularCosto();
    public abstract String mostrarInformacion();
 
    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }
 
    public void setNumeroHabitacion(String numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }
 
    public double getPrecioBase() {
        return precioBase;
    }
 
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public boolean isEstaDisponible() {
        return estaDisponible;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }
 
    @Override
    public String toString() {
        return numeroHabitacion;
    }
}