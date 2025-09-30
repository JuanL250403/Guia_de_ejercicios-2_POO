package Ejercicio_4;

import java.util.*;

public class mainVehiculo {

    private static List<Auto> autos = new ArrayList<>();
    private static List<Moto> motos = new ArrayList<>();
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //Creacion de primer auto
        Auto auto1 = new Auto();
        auto1.setMarca("Subaru");
        auto1.setModelo("Subaru Forester");
        auto1.setAnio(2015);
        auto1.setNumeroPuertas(4);
        autos.add(auto1); //Añadimos el auto a la lista

        //Creacion de segundo auto
        Auto auto2 = new Auto();
        auto2.setMarca("Toyota");
        auto2.setModelo("Corolla");
        auto2.setAnio(2010);
        auto2.setNumeroPuertas(4);
        autos.add(auto2); //Añadimos el auto a la lista

        //Creacion de primera moto
        Moto moto1 = new Moto();
        moto1.setMarca("Benelli");
        moto1.setModelo("Benelli TRK 502X");
        moto1.setAnio(2017);
        moto1.setCilindraje(500);
        motos.add(moto1); //Añadimos la moto a la lista
        //Creacion de segunda moto
        Moto moto2 = new Moto();
        moto2.setMarca("Yamaha");
        moto2.setModelo("Aerox 155");
        moto2.setAnio(2015);
        moto2.setCilindraje(550);
        motos.add(moto2); //Añadimos la moto a la lista

        //Menu del sistema
        while(true){
            System.out.println("==================Vehículos=========================");
            System.out.println("a) Registrar un nuevo vehículo");
            System.out.println("b) Ver vehiculos registrados (registrados:"+ (autos.size() + motos.size()) +")");
            System.out.println("C) Salir");
            System.out.println("===================================================");
            System.out.print("Digite su opción: ");
            String op = entrada.nextLine();
            System.out.println("\n");

            switch (op){
                case "a":
                    registrarVehiculo();
                    break;
                case "b":
                    listaVehiculos();
                    break;
                case "c":
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opcion no valida. Intentelo de nuevo");
                    break;
            }
        }
    }

    //Metodo que permite registrar un vehiculo
    public static void registrarVehiculo(){
        Scanner entrada = new Scanner(System.in);

        System.out.println("*Registro*");
        System.out.println("==Escoge el tipo de vehiculo que desaeas registrar=");
        System.out.println("a) Auto");
        System.out.println("b) Moto");
        System.out.println("===================================================");
        System.out.print("Digite su opción: ");
        String op = entrada.nextLine();
        System.out.println("\n");

        switch (op){
            case "a":
                Auto auto = new Auto();
                //Obtenemos los datos del auto
                System.out.println("=================Registrar auto=====================");
                System.out.print("Marca : ");
                auto.setMarca(entrada.nextLine());
                System.out.print("Modelo: ");
                auto.setModelo(entrada.nextLine());
                System.out.print("Año: ");
                auto.setAnio(entrada.nextInt());
                System.out.print("Numero de puertas: ");
                auto.setNumeroPuertas(entrada.nextInt());
                System.out.println("===================================================");
                System.out.println("\n");

                autos.add(auto);
                break;
            case "b":
                Moto moto = new Moto();
                //Obtenemos los datos de la moto
                System.out.println("================Registrar moto=====================");
                System.out.print("Marca : ");
                moto.setMarca(entrada.nextLine());
                System.out.print("Modelo: ");
                moto.setModelo(entrada.nextLine());
                System.out.print("Año: ");
                moto.setAnio(entrada.nextInt());
                System.out.print("Cilindraje: ");
                moto.setCilindraje(entrada.nextInt());
                System.out.print("===================================================");
                System.out.println("\n");

                motos.add(moto);
                break;
            default:
                System.out.println("Opcion no valida. Intentelo de nuevo");
                break;
        }
    }

    //Metodo que permite ver los datos de los vehiculos registrados
    private static void listaVehiculos(){
        System.out.println("*Registro de vehiculos*");
        System.out.println("=====================Autos=========================");
        for(Auto auto: autos){ //Recoremos la lista de autos
            System.out.println("Marca : " + auto.getMarca());
            System.out.println("Modelo: " + auto.getModelo());
            System.out.println("Año: " + auto.getAnio());
            System.out.println("Numero de puertas: " + auto.getNumeroPuertas());
            System.out.println("*********************************************");
        }
        System.out.println("=====================Motos=========================");
        for(Moto moto: motos){ //Recoremos la lista de motos
            System.out.println("Marca : " + moto.getMarca());
            System.out.println("Modelo: " + moto.getModelo());
            System.out.println("Año: " + moto.getAnio());
            System.out.println("Cilindraje: " + moto.getCilindraje() + " cc");
            System.out.println("*********************************************");
        }
        System.out.println("===================================================");
        System.out.println("\n");
    }
}
