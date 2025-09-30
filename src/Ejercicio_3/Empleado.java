package Ejercicio_3;

public class Empleado {

    //Atributos de la clase

    private String id;

    private String nombre;

    private String puesto;

    private double salario;

    //Constructor vacio
    public Empleado(){

    }

    //metodos getters y setters para los atributos
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
