package Clases;

public class ServicioPrioridad implements Comparable<ServicioPrioridad> {

    private String titular;
    private String motivo;
    private String descripcion;
    private int prioridad; // 1 = Alta, 2 = Media, 3 = Baja
    private long ordenLlegada; 
    private static long contadorLlegada = 0; 

    public ServicioPrioridad(String titular, String motivo, String descripcion, int prioridad) {
        this.titular = titular;
        this.motivo = motivo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.ordenLlegada = ++contadorLlegada; 
    }

    public String getMotivo() {
        return motivo;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public String getTitular() {
        return titular;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public long getOrdenLlegada() {
        return ordenLlegada;
    }

    @Override
    public int compareTo(ServicioPrioridad otra) {
        int comparacionPrioridad = Integer.compare(this.prioridad, otra.prioridad);

        if (comparacionPrioridad == 0) {
            return Long.compare(this.ordenLlegada, otra.ordenLlegada);
        }

        return comparacionPrioridad;
    }
}
