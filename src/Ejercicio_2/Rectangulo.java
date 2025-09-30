package Ejercicio_2;

public class Rectangulo {

    //Atributos de la clase

    private double base;

    private double altura;


    //metodos getters y setters para los atributos
    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    //Constructor en caso de un rectangulo
    public Rectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    //Constructor en caso de un cuadrado
    public Rectangulo(double longitudLado){
        //Se asigna el mismo valor a base y altura
        this.base = longitudLado;
        this.altura = longitudLado;
    }


    //Metodo que calcula el área
    public double Area(){
        double area = base * altura;
        return area;
    }

    //Metodo que calcula el perimetro
    public double Perimetro(){
        double perimetro = 2 * (base + altura);
        return perimetro;
    }
}
