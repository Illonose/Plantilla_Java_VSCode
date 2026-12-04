package dominio;

public abstract class Actividad {
    private String codigo;
    private String nombre;
    private int aforoMaximo;
    public Actividad(String codigo, String nombre, int aforoMaximo){
        this.codigo = codigo;
        this.nombre = nombre;
        this.aforoMaximo = aforoMaximo;
    }
    public String getcodigo(){
        return codigo;
    }
    public String getnombre(){
        return nombre;
    }
    public int getaforoMaximo(){
        return aforoMaximo;
    }
    public void setcodigo(){
        this.codigo= codigo;
    }
    public void setnombre(){
        this.nombre = nombre;
    }
    public void setaforoMaximo(){
        this.aforoMaximo=aforoMaximo;
    }
    public abstract int CalcularPrecio();

}
