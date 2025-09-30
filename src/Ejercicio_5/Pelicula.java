package Ejercicio_5;

public class Pelicula {
    //Atributos de la clase
    private String codigo;
    private String titulo;
    private String genero;
    private int duracion;

    //Constructor vacio
    public Pelicula(){

    }

    //metodos getters y setters para los atributos
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
}
