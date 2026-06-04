package modelo;

public class Huesped extends Persona {
    private String nacionalidad;
    private String metodoDePagoPreferido;

    public Huesped(String nacionalidad, String metodoDePagoPreferido, String documentoIdentidad, 
                   String nombreCompleto, String telefono, String correoElectronico) {
        super(documentoIdentidad, nombreCompleto, telefono, correoElectronico);
        this.nacionalidad = nacionalidad;
        this.metodoDePagoPreferido = metodoDePagoPreferido;
    }
    

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getMetodoDePagoPreferido() {
        return metodoDePagoPreferido;
    }

    public void setMetodoDePagoPreferido(String metodoDePagoPreferido) {
        this.metodoDePagoPreferido = metodoDePagoPreferido;
    }
    
    
    
}
