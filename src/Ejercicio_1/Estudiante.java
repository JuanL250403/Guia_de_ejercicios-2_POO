package Ejercicio_1;

public class Estudiante {

    //Atributos privados de la clase

    private String nombreCompleto;

    private String carnet;

    private String carrera;

    private double[] notas = new double[3];

    //Constructor vacio
    public Estudiante(){

    }

    //metodos getters y setters para los atributos
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    //Metodo para calcular el promedio de notas
    public double Promedio(){
        double totalNotas = 0;
        for(double nota : notas){
            totalNotas += nota;
        }
        //devuelve el promedio: total de las notas dividido entre tres
        return totalNotas / 3;
    }

    //Metodo para verificar si el alumno esta aprobado
    public boolean EstaAprobado(){
        //Evaluacion del promedio
        if(this.Promedio() >= 6.0){
            return true;
        }
        else{
            return false;
        }
    }
}
