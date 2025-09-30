package Ejercicio_1;

import java.util.*;

public class mainEstudiantes {

    private static List<Estudiante> estudiantes = new ArrayList<>();

    public static void main(String[] args) {
        //Registro de primer estudiante
        Estudiante estudiante1 = new Estudiante();
        estudiante1.setNombreCompleto("Jose Francisco Meléndez Gómez");
        estudiante1.setCarnet("JM9801");
        estudiante1.setCarrera("Diseño gráfico");
        double[] notas1 = {10, 7, 8}; //notas del estudiante 1
        estudiante1.setNotas(notas1);
        estudiantes.add(estudiante1);//añadimos el estudiante a la lista

        //Registro de segundo estudiante
        Estudiante estudiante2 = new Estudiante();
        estudiante2.setNombreCompleto("Kevin Vladimir Ramirez Batrez");
        estudiante2.setCarnet("KR0523");
        estudiante2.setCarrera("Ingeniería en sistemas");
        double[] notas2 = {5, 9, 9};// notas del estudiante 2
        estudiante2.setNotas(notas2);
        estudiantes.add(estudiante2);//añadimos el estudiante a la lista

        //Registro de tercer estudiante
        Estudiante estudiante3 = new Estudiante();
        estudiante3.setNombreCompleto("Vilma Beatriz Corea Navas");
        estudiante3.setCarnet("VC1402");
        estudiante3.setCarrera("Idiomas extranjeros");
        double[] notas3 = {3, 7,4}; // notas del estudiante 3
        estudiante3.setNotas(notas3);
        estudiantes.add(estudiante3);//añadimos el estudiante a la lista

        Menu();
    }

    //Metodo que muestra el menu
    private static void Menu(){

        while(true){
            Scanner entrada = new Scanner(System.in);
            System.out.println("============Registro de estudiantes================");
            System.out.println("a) Registrar un nuevo estudiante");
            System.out.println("b) Ver la lista de estudiantes (registrados: "+ estudiantes.size() + ")");
            System.out.println("c) Salir");
            System.out.println("===================================================");
            System.out.print("Digite su opción: ");
            String op = entrada.nextLine();
            System.out.println("\n");

            switch (op){
                case "a":
                    registrarEstudiante();
                    break;
                case "b":
                    listaEstudiantes();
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

    //Metodo que permite registrar un estudiante
    private static void registrarEstudiante(){
        Scanner entrada = new Scanner(System.in);
        Estudiante estudiante = new Estudiante(); //Instancia de la clase Estudiante

        double[] notas = new double[3];

        //Registro de datos dentro del objeto estudiante
        System.out.println("============Registrar un estudiante================");
        System.out.print("Nombre completo: ");
        estudiante.setNombreCompleto(entrada.nextLine());
        System.out.print("Carné: ");
        estudiante.setCarnet(entrada.nextLine());
        System.out.print("Carrera: ");
        estudiante.setCarrera(entrada.nextLine());
        System.out.print("Nota 1: ");
        notas[0] = entrada.nextInt();
        System.out.print("Nota 2: ");
        notas[1] = entrada.nextInt();
        System.out.print("Nota 3: ");
        notas[2] = entrada.nextInt();
        estudiante.setNotas(notas);
        System.out.println("===================================================");
        System.out.println("\n");
        estudiantes.add(estudiante); //Agregacion del estudiante a la lista
    }

    //Metodo que permite ver los datos de los estudiantes registrados
    private static void listaEstudiantes(){
        System.out.println("============Listado de estudiantes=================");
        for(Estudiante estudiante: estudiantes){
            System.out.println("Nombre completo: " + estudiante.getNombreCompleto());
            System.out.println("Carné: " + estudiante.getCarnet());
            System.out.println("Carrera: " + estudiante.getCarrera());
            for(int i = 0; i < 3; i++){
                System.out.println("Nota "+ (i + 1)+ ": "+ estudiante.getNotas()[i]);
            }
            //Comprobamos si el estudiante esta aprobado o reprobado a traves del metodo
            //establecido en la clase estudiante
            System.out.println("Promedio: " + String.format("%.2f",estudiante.Promedio()));
            System.out.println("Estado: " + (estudiante.EstaAprobado() ? "aprobado" : "reprobado"));
            System.out.println("*********************************************");
        }
        System.out.println("===================================================");
        System.out.println("\n");
    }
}
