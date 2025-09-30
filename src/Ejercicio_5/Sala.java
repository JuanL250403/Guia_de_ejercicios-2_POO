package Ejercicio_5;

public class Sala {

    //Atributos de la clase
    private int numeroSala;

    private int capacidadTotal;

    private int capacidadDisponible;

    //Constructor vacio
    public Sala(){

    }

    //metodos getters y setters para los atributos
    public int getNumeroSala() {
        return numeroSala;
    }

    public void setNumeroSala(int numeroSala) {
        this.numeroSala = numeroSala;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public int getCapacidadDisponible() {
        return capacidadDisponible;
    }

    public void setCapacidadDisponible(int capacidadDisponible) {
        this.capacidadDisponible = capacidadDisponible;
    }
}
