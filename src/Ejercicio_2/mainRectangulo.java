package Ejercicio_2;

import java.util.*;

public class mainRectangulo {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        while(true){
            System.out.println("============Figuras geométricas====================");
            System.out.println("a) Crear una figura geometrica (cuadrado o rectangulo)");
            System.out.println("b) Ver ejemplo de figura geometrica (cuadrado y rectangulo)");
            System.out.println("C) Salir");
            System.out.println("===================================================");
            System.out.print("Digite su opción: ");
            String op = entrada.nextLine();
            System.out.println("\n");

            switch (op){
                case "a":
                    crearFigura();
                    break;
                case "b":
                    ejemploFigura();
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

    //Metodo que permite crear una figura
    private static void crearFigura(){
        Scanner entrada = new Scanner(System.in);

        System.out.println("*Creacion*");
        System.out.println("=========Escoge la figura que desaeas crear========");
        System.out.println("a) Rectangulo");
        System.out.println("b) Cuadrado");
        System.out.println("===================================================");
        System.out.print("Digite su opción: ");
        String op = entrada.nextLine();
        System.out.println("\n");

        switch (op){
            case "a":
                //Obtenemos la base y altura para el rectangulo
                System.out.println("===================Rectangulo======================");
                System.out.print("Base: ");
                double base = entrada.nextInt();
                System.out.print("Altura: ");
                double altura = entrada.nextDouble();
                System.out.println("===================================================");

                //creamos el rectangulo con la base y altura obtenidas
                Rectangulo rectangulo = new Rectangulo(base, altura);

                System.out.println("=================Rectangulo creado==================");
                System.out.println("Base: " + rectangulo.getBase());
                System.out.println("Altura: " + rectangulo.getAltura());
                //Metodo que devuelver el area del rectangulo
                System.out.println("Área: " + String.format("%.2f",rectangulo.Area()));
                //Metodo que devuelver el perimetro del rectangulo
                System.out.println("Perímetro: " + String.format("%.2f",rectangulo.Perimetro()));
                System.out.println("====================================================");
                System.out.println("\n");
                break;
            case "b":
                //Obtenemos la longitud de uno de los lados del cuadrado
                System.out.println("=====================Cuadrado=======================");
                System.out.print("longitud de uno de sus lados: ");
                double longitud = entrada.nextDouble();
                System.out.println("===================================================");

                //creamos el cuadrado con la base y altura obtenidas
                Rectangulo cuadrado = new Rectangulo(longitud); //

                System.out.println("===================Cuadrado creado==================");
                System.out.println("Longitud de uno de sus lados: " + cuadrado.getBase());
                //Metodo que devuelver el area del cuadrado
                System.out.println("Área: " + String.format("%.2f",cuadrado.Area()));
                //Metodo que devuelver el perimetro del cuadrado
                System.out.println("Perímetro: " + String.format("%.2f",cuadrado.Perimetro()));
                System.out.println("====================================================");
                System.out.println("\n");
                break;
            default:
                System.out.println("Opcion no valida. Intentelo de nuevo");
                break;
        }
    }

    private static void ejemploFigura(){
        //Creamos los obejetos, un rectangulo y un cuadrado
        Rectangulo rectangulo = new Rectangulo(10, 3);
        Rectangulo cuadrado = new Rectangulo(9);

        //Obtenemos y mostramos los datos de cada uno
        System.out.println("*Ejemplos*");
        System.out.println("====================Rectangulo=====================");
        System.out.println("Base: " + rectangulo.getBase());
        System.out.println("Altura: " + rectangulo.getAltura());
        //Metodo que devuelver el area del rectangulo
        System.out.println("Área: " + String.format("%.2f",rectangulo.Area()));
        //Metodo que devuelver el perimetro del rectangulo
        System.out.println("Perímetro: " + String.format("%.2f",rectangulo.Perimetro()));
        System.out.println("=====================Cuadrado======================");
        System.out.println("Longitud de uno de sus lados: " + cuadrado.getBase());
        //Metodo que devuelver el area del cuadrado
        System.out.println("Área: " + String.format("%.2f",cuadrado.Area()));
        //Metodo que devuelver el perimetro del cuadrado
        System.out.println("Perímetro: " + String.format("%.2f",cuadrado.Perimetro()));
        System.out.println("===================================================");
        System.out.println("\n");
    }
}
