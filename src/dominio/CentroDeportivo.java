package dominio;
import java.util.ArrayList;

public class CentroDeportivo {
public String nombre;
private ArrayList<Actividad> actividades;
    public CentroDeportivo(String nombre){
        this.actividades = new ArrayList<>();
        this.nombre = nombre;
    }
    public void agregarActividad(Actividad actividad){
        if(actividad == null){
            throw new IllegalArgumentException(" la actividad ya ha sido agregada");
        }
        actividades.add(actividad);
    }
public void listarActividades(){
    for (Actividad A : actividades) {
        System.out.println("nombre: " + A.getnombre() + " precio: " + A.CalcularPrecio());
    }
}
}
