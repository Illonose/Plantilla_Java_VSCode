package presentacion;
import dominio.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Proyecto Java preparado.");
        List<Actividad> actividades = new ArrayList<>();
        actividades.add(new ActividadDirigida("hola", "go", 200, 60, 4));
        actividades.add(new ActividadDirigida("hola", "hola", 100, 100, 100));
        actividades.add(new ActividadLibre("hola", "fran", 70, 40, 5));
        actividades.add(new ActividadLibre("green", "juan", 400, 20, 2));
        System.out.println(actividades);
    }
}
