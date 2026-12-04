package dominio;

public class ActividadLibre extends Actividad{
    public int tarifaBase;
    public int descuento;
    public ActividadLibre(String codigo, String nombre, int aforoMaximo, int tarifaBase, int descuento){
        super(codigo, nombre, aforoMaximo);
        this.tarifaBase = tarifaBase;
        this.descuento = descuento;
    }
    @Override
    public int CalcularPrecio(){
        int libre = tarifaBase - descuento;
        if(libre < 0){
            throw new IllegalArgumentException("libre no puede ser negativa");
        }
        return libre;
    }
    @Override
    public String toString() {
        return "ActividadLibre{tarifaBase=" + tarifaBase + ", descuento=" + descuento + "}";
    }

}
