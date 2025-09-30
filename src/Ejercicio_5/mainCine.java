package Ejercicio_5;

import javax.swing.*;
import java.io.ObjectStreamException;
import java.util.*;

public class mainCine {

    private static List<Pelicula> peliculas = new ArrayList<>();
    private  static  List<Sala> salas = new ArrayList<>();
    private static List<Reserva> reservas = new ArrayList<>();

    public static void main(String[] args) {

        //Arreglo con las opciones del menu
        String[] menuOP = {
                "Agregar pelicula y sala",
                "Realizar una reserva",
                "Cancelar una reserva",
                "Ver todas las reservas",
                "Ver peliculas y salas",
                "Salir"
        };

        while(true){
            String op = (String) JOptionPane.showInputDialog(null, "Menu", "Reservas de cine", JOptionPane.INFORMATION_MESSAGE, null, menuOP, menuOP[0]);

            switch (op){
                case "Agregar pelicula y sala":
                    registroPeliSalas();
                    break;
                case "Realizar una reserva":
                    realizarReserva();
                    break;
                case "Cancelar una reserva":
                    cancelarReserva();
                    break;
                case "Ver todas las reservas":
                    verReservas();
                    break;
                case "Ver peliculas y salas":
                    verPelisYSalas();
                    break;
                case "Salir":
                    System.exit(0);
                default:
                    JOptionPane.showMessageDialog(null,"ERROR, opcion no valida");
                    break;
            }
        }
    }

    //Funcion que comprueba que el codigo de la pelicula no este repetida
    private static boolean  idRepetidaP(String codigo){
        for(Pelicula pelicula : peliculas){
            if (codigo.equals(pelicula.getCodigo())){
                return true;
            }
        }
        return false;
    }

    //Funcion que comprueba que el numero de slaa no este repetido
    private static boolean  idRepetidaS(int numeroSala){
        for(Sala sala : salas){
            if (numeroSala == sala.getNumeroSala()){
                return true;
            }
        }
        return false;
    }

    private static boolean cadenaValida(String c){
        if(c.isBlank()){//si la cadena esta vacia
            JOptionPane.showMessageDialog(null, "Campo vacio", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        //verifica si la cadena solo es un numero
        try {
            Integer.parseInt(c);
            JOptionPane.showMessageDialog(null, "Este campo no admite numeros", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (Exception e){
            return true;
        }
    }

    //Metodo que permitira registrar peliculas y salas
    private static void registroPeliSalas(){
        Pelicula pelicula = new Pelicula();//Creamos la pelicula

        //Validamos y obteneos el codigo de la pelicula
        while (true) {
            String codigo = JOptionPane.showInputDialog(null, "Codigo", "Pelicula", JOptionPane.INFORMATION_MESSAGE);

            if(idRepetidaP(codigo)){
                JOptionPane.showMessageDialog(null, "El codigo de la pelicula ya existe", "Campo requerido", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            else if(codigo.isBlank()){
                JOptionPane.showMessageDialog(null, "Campo vacio", "Campo requerido", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            pelicula.setCodigo(codigo);
            break;
        }

        //Validamos y obteneos el titulo de la pelicula
        while (true){
            String titulo = JOptionPane.showInputDialog(null,"Titulo", "Pelicula", JOptionPane.INFORMATION_MESSAGE);

            if(titulo.isBlank()){
                JOptionPane.showMessageDialog(null, "Campo vacio", "Campo requerido", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            pelicula.setTitulo(titulo);
            break;
        }

        //Validamos y obteneos el  genero de la pelicula
        while(true){
            String genero = JOptionPane.showInputDialog(null,"Género", "Pelicula", JOptionPane.INFORMATION_MESSAGE);
            if(!cadenaValida(genero)){
                continue;
            }

            pelicula.setGenero(genero);
            break;
        }

        //Validamos y obteneos la duracion de la pelicula
        while(true){
            try{
                int duracion = Integer.parseInt(JOptionPane.showInputDialog(null,"Duracion (minutos)", "Reserva", JOptionPane.INFORMATION_MESSAGE));

                pelicula.setDuracion(duracion);
                break;
            } catch (Exception e){
                JOptionPane.showMessageDialog(null, "Campo vacio o datos invalidos", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            }

        }


        peliculas.add(pelicula);//Agregamos la pelicula a la lsita

        Sala sala = new Sala();//Creamos la sala

        //Validamos y obteneos el numero de la sala
        while(true){
            try{
                int numeroSala = Integer.parseInt(JOptionPane.showInputDialog(null,"Numero de sala", "Sala", JOptionPane.INFORMATION_MESSAGE));

                if(idRepetidaS(numeroSala)){
                    JOptionPane.showMessageDialog(null, "EL numero de sala ya existe", "Campo requerido", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                sala.setNumeroSala(numeroSala);
                break;
            } catch (Exception e){
                JOptionPane.showMessageDialog(null, "Campo vacio o datos invalidos", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            }

        }

        //Validamos y obteneos la capacidad de la sala
        while (true){
            try{
                int capacidad = Integer.parseInt(JOptionPane.showInputDialog(null,"Capacidad (asientos)", "Sala", JOptionPane.INFORMATION_MESSAGE));

                sala.setCapacidadTotal(capacidad);
                sala.setCapacidadDisponible(capacidad);
                break;
            }catch (Exception e){
                JOptionPane.showMessageDialog(null, "Campo vacio o datos invalidos", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            }

        }

        salas.add(sala);//Agregamos la sala a la lista
    }

    //Meotodo que permite realizar reservas
    private static void realizarReserva(){

        if (peliculas.isEmpty() && salas.isEmpty()){ //Si no existen peliculas y salas registradas
            JOptionPane.showMessageDialog(null,"No existen peliculas ni salas registradas", "Cancelar Reserva", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Pelicula pelicula = new Pelicula();

        boolean encontrada = false;
            while(!encontrada) {
                String mensajePelis = "\tCartelera\n";
                mensajePelis += "Peliculas   ---   Salas \n\n";

                //Recorremos la lista de peliculas y salas para mostrarlas
                for (int i = 0; i < peliculas.size(); i++) {
                    mensajePelis += "#" + peliculas.get(i).getCodigo() + " " + peliculas.get(i).getTitulo() + " ------ #" + salas.get(i).getNumeroSala() + " capacidad: (" + salas.get(i).getCapacidadDisponible() + "/" + salas.get(i).getCapacidadTotal() + ") \n";
                }
                mensajePelis += "\n Ingrese el codigo de la pelicula a reservar";

                //Obtenemos el codigo de la pelicula en la cual se realizara la reserva
                String peliculaCodigo = JOptionPane.showInputDialog(null, mensajePelis, "Reserva", JOptionPane.INFORMATION_MESSAGE);

                if(peliculaCodigo.isBlank()){
                    JOptionPane.showMessageDialog(null, "Campo vacio", "Campo requerido", JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                //Buscamos la pelicula por su codigo dentro del registro de peliculas
                for (Pelicula p : peliculas) {
                    if (peliculaCodigo.equals(p.getCodigo())) {
                        pelicula = p; //Obtenemos la pelicula
                        encontrada = true;
                    }
                }
                if(!encontrada){
                    JOptionPane.showMessageDialog(null, "La pelicula no se encuentra en cartelera", "Reserva", JOptionPane.ERROR_MESSAGE);
                }
            }

            Reserva reserva = new Reserva();

            //Relacionaos la pelicula con la sala en la que se esta proyectando
            Sala salaReservar = salas.get(peliculas.indexOf(pelicula));

            //Asignamos la pelicula a la reserva
            reserva.setPelicula(pelicula);

            if(salaReservar.getCapacidadDisponible() <= 0){
                JOptionPane.showMessageDialog(null,"La sala ya esta llena", "Reserva", JOptionPane.ERROR_MESSAGE);
                return;
            }

            //Obtenemos el nombre del cliente que realiza la reserva
            while (true){
                String nombreCLiente = JOptionPane.showInputDialog(null, "Nombre del cliente", "Reserva", JOptionPane.INFORMATION_MESSAGE);

                if(!cadenaValida(nombreCLiente)){
                    continue;
                }


                //Asignamos el nombre del cliente a la reserva
                reserva.setNombreCliente(nombreCLiente);
                break;
            }

            //Obtenemos la cantidad de asientos que el cliente desea reservar
            while(true){
                try{
                    int numeroAsientos = Integer.parseInt(JOptionPane.showInputDialog(null, "Cantidad de asiento a reservar", "Reserva", JOptionPane.INFORMATION_MESSAGE));

                    //Validacion de numero de asientos
                    if(numeroAsientos <= 0){
                        JOptionPane.showMessageDialog(null,"La cantidad de asientos a reservar es invalida", "Reserva", JOptionPane.ERROR_MESSAGE);
                        continue;
                    }
                    if(salaReservar.getCapacidadDisponible() - numeroAsientos < 0){
                        JOptionPane.showMessageDialog(null,"La cantidad de asientos a reservar supera la capacidad de la sala", "Reserva", JOptionPane.ERROR_MESSAGE);
                        continue;
                    }
                    else{
                        JOptionPane.showMessageDialog(null, "Se ha registrado la reserva correctamente", "Reserva", JOptionPane.INFORMATION_MESSAGE);
                        salaReservar.setCapacidadDisponible(salaReservar.getCapacidadDisponible() - numeroAsientos);
                        reserva.setNumeroAsientosR(numeroAsientos);
                    }

                    //Generamos un codigo para la reserva
                    Random r = new Random();
                    String codigoR = String.format("%04d",r.nextInt(1000));
                    reserva.setCodigoReserva(codigoR);

                    reservas.add(reserva); //Agregamos la reserva a la lista
                    break;
                }  catch (Exception e){
                    JOptionPane.showMessageDialog(null, "Campo vacio o datos invalidos", "Campo requerido", JOptionPane.ERROR_MESSAGE);
                }

            }

    }

    //Metodo que permite cancelar una reserva
    private static void cancelarReserva(){
        if(reservas.isEmpty()) {// Si no existen reservar registradas
            JOptionPane.showMessageDialog(null,"No existen reservas registradas", "Cancelar Reserva", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean encontrada = false;
        Reserva reservaEn = new Reserva();

        String codigoReserva = JOptionPane.showInputDialog(null, "Ingrese el codigo de la reserva a cancelar","Cancelar reserva", JOptionPane.INFORMATION_MESSAGE);

        for(Reserva reserva : reservas){
            if(codigoReserva.equals(reserva.getCodigoReserva())){
                encontrada = true;
                reservaEn = reserva;
            }
        }

        if(encontrada){
            String datosEReserva;
            datosEReserva = "¿Desea cancelar la siguiente reserva? \n\n";
            datosEReserva += "Codigo: " + reservaEn.getCodigoReserva() + "\n";
            datosEReserva += "Cliente: " + reservaEn.getNombreCliente() + "\n";
            datosEReserva += "Pelicula : " + reservaEn.getPelicula().getTitulo() + "\n";
            datosEReserva += "Asientos reservados : " + reservaEn.getNumeroAsientosR() + "\n";

            int opcion = JOptionPane.showConfirmDialog(null, datosEReserva, "Eliminar empleado", JOptionPane.INFORMATION_MESSAGE);

            if(opcion == 0){//Si se confrima la eliminacion del empleado
                //Obtenemos la pelicula en la cual se realizo la reserva
                Pelicula peliculaR = reservaEn.getPelicula();

                //Relacionamos la pelicula con la sala en laque se proyecta
                Sala salaR = salas.get(peliculas.indexOf(peliculaR));

                //Actualizamos los asientos disponibles en la sala
                salaR.setCapacidadDisponible(salaR.getCapacidadDisponible() + reservaEn.getNumeroAsientosR());

                //Eliminamos la reserva
                reservas.remove(reservaEn);

                JOptionPane.showMessageDialog(null, "Se ha cancelado la reserva a nombre de \"" + reservaEn.getNombreCliente() + "\"", "Cancelar Reserva", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        else {
            JOptionPane.showMessageDialog(null,"No existe ninguna reserva con codigo \"" + codigoReserva + "\"", "Cancelar Reserva", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Metodo que muestra las reservas realizadas
    private static void verReservas(){

        if(reservas.isEmpty()) {// Si no existen reservar registradas
            JOptionPane.showMessageDialog(null,"No existen reservas registradas", "Cancelar Reserva", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String listaReservas = "\tCartelera\n\n";

        //Recorremos la lista de reservas parapresentar sus datos
        for (Reserva reserva : reservas){
            listaReservas += "Codigo: " + reserva.getCodigoReserva() + "\n";
            listaReservas += "Cliente: " + reserva.getNombreCliente() + "\n";
            listaReservas += "Pelicula : " + reserva.getPelicula().getTitulo() + "\n";
            listaReservas += "Asientos reservados : " + reserva.getNumeroAsientosR() + "\n";
            listaReservas += "============================================= \n";
        }
        JOptionPane.showMessageDialog(null, listaReservas, "Lista de reservas", JOptionPane.INFORMATION_MESSAGE);

    }

    //Metodo que muestras las peliculas y las salas
    private static void verPelisYSalas(){
        if (peliculas.isEmpty() && salas.isEmpty()){ //Si no existen peliculas y salas registradas
            JOptionPane.showMessageDialog(null,"No existen peliculas ni salas registradas", "Cancelar Reserva", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String listaPYS = "\tCartelera\n";
        listaPYS += "Peliculas   ---   Salas \n\n";

        //Recorremos la lista de peliculas y salas para mostrarlas
        for (int i = 0; i < peliculas.size(); i++) {
            listaPYS += "#" + peliculas.get(i).getCodigo() + " " + peliculas.get(i).getTitulo() + " ------ #" + salas.get(i).getNumeroSala() + " capacidad: (" + salas.get(i).getCapacidadDisponible() + "/" + salas.get(i).getCapacidadTotal() + ") \n";
        }

        JOptionPane.showMessageDialog(null, listaPYS, "Lista de peliculas y salas", JOptionPane.INFORMATION_MESSAGE);
    }
}
