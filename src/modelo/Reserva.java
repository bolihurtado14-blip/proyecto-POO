package modelo;

public class Reserva {

    private String idReserva;
    private Huesped cliente;
    private Habitacion cuarto;
    private String fechaIngreso;
    private String fechaSalida;
    private double costoTotal;

    public Reserva(String idReserva, Huesped cliente, Habitacion cuarto, String fechaIngreso,
            String fechaSalida, double costoTotal) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.cuarto = cuarto;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.costoTotal = costoTotal;
    }

    public String getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(String idReserva) {
        this.idReserva = idReserva;
    }

    public Huesped getCliente() {
        return cliente;
    }

    public void setCliente(Huesped cliente) {
        this.cliente = cliente;
    }

    public Habitacion getCuarto() {
        return cuarto;
    }

    public void setCuarto(Habitacion cuarto) {
        this.cuarto = cuarto;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }   

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }

}
