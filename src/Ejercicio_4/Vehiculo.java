package Ejercicio_4;

public class Vehiculo {
    //Atributos privados de la clase
    private String marca;

    private String modelo;

    private int anio;

    //Constructor vacio
    public Vehiculo(){

    }

    //metodos getters y setters para los atributos
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
}
