package Clases;

public class ServicioGeneral {

    private String titular;
    private String motivo;
    private String descripcion;


    public ServicioGeneral(String titular, String motivo, String descripcion) {
        this.titular = titular;
        this.motivo = motivo;
        this.descripcion = descripcion;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getTitular() {
        return titular;
    }

    public String getDescripcion() {
        return descripcion;
    }    
}
