package Ejercicio_5;

public class Reserva {

    //Atributos de la clase
    private String codigoReserva;

    private String nombreCliente;

    private Pelicula pelicula;

    private int numeroAsientosR;

    //Constructor vacio
    public Reserva(){

    }

    //metodos getters y setters para los atributos
    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public int getNumeroAsientosR() {
        return numeroAsientosR;
    }

    public void setNumeroAsientosR(int numeroAsientosR) {
        this.numeroAsientosR = numeroAsientosR;
    }
}
