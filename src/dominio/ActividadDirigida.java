package dominio;
public class ActividadDirigida extends Actividad{
    public int tarifaBase;
    public int suplementoMonitor;
    public ActividadDirigida(String codigo, String nombre, int aforoMaximo, int tarifaBase,int suplementoMonitor){
        super(codigo, nombre, aforoMaximo);
        this.tarifaBase = tarifaBase;
        this.suplementoMonitor = suplementoMonitor;

    }

    public int dirigida;
    @Override
    public int CalcularPrecio() {
        dirigida = tarifaBase + suplementoMonitor;
        if (dirigida < 0) {
            throw new IllegalArgumentException("dirigida no puede ser negativa");
        }
        return dirigida;
    }

    @Override
    public String toString() {
        return "ActividadDirigida{" +
                "tarifaBase=" + tarifaBase +
                ", suplementoMonitor=" + suplementoMonitor +
                '}';
    }
    



}
