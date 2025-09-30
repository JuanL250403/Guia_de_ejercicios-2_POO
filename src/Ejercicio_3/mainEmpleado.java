package Ejercicio_3;

import javax.swing.*;
import java.nio.file.FileSystemLoopException;
import java.util.*;

public class mainEmpleado {

    private static List<Empleado> empleados = new ArrayList<>();

    public static void main(String[] args) {

        //Arreglo con las opciones del menu
        String [] opcionesMenu = {
                "Agregar empleado",
                "Listar empleados",
                "Buscar empleado",
                "Eliminar empleado",
                "Salir"
        };

        //Menu gráfico
        while(true){
            String menuOpciones = (String) JOptionPane.showInputDialog(null, "Menú", "Gestion de empleados", JOptionPane.INFORMATION_MESSAGE, null, opcionesMenu, opcionesMenu[0]);


            switch (menuOpciones){
                case "Agregar empleado":
                    AgregarEmpleado();
                    break;
                case "Listar empleados":
                    listarEmpleados();
                    break;
                case "Buscar empleado":
                    BuscarEmpleado();
                    break;
                case "Eliminar empleado":
                    EliminarEmpleado();
                    break;
                case "Salir":
                    System.exit(0);
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"ERROR, opcion no valida");
                    break;
        }
        }
    }

    //Metodo que comprueba si un id de empleado ya existe
    private static boolean idExistente(String idEmpleado){
        //Reccorre la lista de empleados
        for(Empleado empleado : empleados){
            if(idEmpleado.equals(empleado.getId())){
                return true;
            }
        }
        return false;
    }

    //Valida que las cadenas sean vlaidas: no vacias y no numeros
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

    //Metoo para agregar un empleado a la lista
    private static void AgregarEmpleado(){
        Empleado empleado = new Empleado(); //creamos el empleado

        //Validamos y obteneos el id del empleado
        while(true){
            String idEmpleado = JOptionPane.showInputDialog(null, "Ingrese el id del empleado", "Registro de nuevo empleado", JOptionPane.INFORMATION_MESSAGE);

            if (idEmpleado.isBlank()) {
                JOptionPane.showMessageDialog(null, "Campo vacio", "Campo requerido", JOptionPane.ERROR_MESSAGE);
                continue;
            }else  if(idExistente(idEmpleado)){ //si el id del empledo no esta repetido se continua con el registro
                JOptionPane.showMessageDialog(null, "El id:\"" + idEmpleado + "\" ya se encuentra registrado");
                continue;
            }
            empleado.setId(idEmpleado);
            break;
        }

        //Validamos y obtenemos el nombre del Empleado
        while (true){
            String nombreEmpleado = JOptionPane.showInputDialog(null, "Nombre del empleado", "Registro de nuevo empleado", JOptionPane.INFORMATION_MESSAGE);

            if(!cadenaValida(nombreEmpleado)){
                continue;
            }
            empleado.setNombre(nombreEmpleado);
            break;
        }

        //validamos y obtenemos el puesto del empleado
        while(true){
            String puestoEmpleado = JOptionPane.showInputDialog(null, "Puesto que desempeña", "Registro de nuevo empleado", JOptionPane.INFORMATION_MESSAGE);

            if(!cadenaValida(puestoEmpleado)){
                continue;
            }

            empleado.setPuesto(puestoEmpleado);
            break;
        }

        //Validamos y obtenemos el sueldo del empleado
        while (true){
            try{
                double salarioEmpleado = Double.parseDouble(JOptionPane.showInputDialog(null, "Salario del empleado", "Registro de nuevo empleado", JOptionPane.INFORMATION_MESSAGE));

                if(salarioEmpleado <= 0){
                    JOptionPane.showMessageDialog(null,"El sueldo del empleado es invalida", "Registro de nuevo empleado", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                empleado.setSalario(salarioEmpleado);
                break;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Campo vacio o datos invalidos", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            }
        }

        empleados.add(empleado);
    }

    //Meto para mostrar todos los empleados registrados
    private static void listarEmpleados(){
        if(empleados.isEmpty()){ //Si no existen empleados registrados
            JOptionPane.showMessageDialog(null, "No existen empleados dentro del registro", "Error al buscar empleado", JOptionPane.ERROR_MESSAGE);
            return;
        }
            //Cadena que almacenara la lista de empelados con sus datos
            String lista;
            lista = "Lista de empleados" + "\n\n";

            //Recorre la lista de empleados y obtiene sus datos
            for(Empleado empleado : empleados){
                lista += "ID: " + empleado.getId() + "\n";
                lista += "Nombre: " + empleado.getNombre() + "\n";
                lista += "Puesto: " + empleado.getPuesto() + "\n";
                lista += "Sueldo: $" + empleado.getSalario() + "\n";
                lista += "========================================\n";
            }
            //Muestra el listado de empleados graficamente
            JOptionPane.showMessageDialog(null, lista, "Listado de empleados", JOptionPane.INFORMATION_MESSAGE);
    }

    //Metodo para buscar empleado por su id
    private static void BuscarEmpleado(){
        if(empleados.isEmpty()){ //Si no existen empleados registrados
            JOptionPane.showMessageDialog(null, "No existen empleados dentro del registro", "Error al buscar empleado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean encontrado = false;
        Empleado empleadoEn = new Empleado();

        //Solicita el id del empleado para su busqueda
        String idEmpleado = JOptionPane.showInputDialog(null, "Ingrese el id del empleado que desea encontrar", "Buscar un empleado", JOptionPane.INFORMATION_MESSAGE);
        //Recorre el listado de empleados
        for(Empleado empleado : empleados){
            //Compara la id ingresada por el usuario se busca dentro de la lista
            if (idEmpleado.equals(empleado.getId())){//Si el id pertenece a un empleado
                empleadoEn = empleado;
                encontrado = true;
            }
        }
        if(encontrado){//Si el empleado se encuentra en la lista
            String datosEmpleado;
            datosEmpleado = "El empleado con id: " + idEmpleado + " ha sido encontrado\n";
            datosEmpleado += "Nombre: " + empleadoEn.getNombre() + "\n";
            datosEmpleado += "Puesto: " + empleadoEn.getPuesto() + "\n";
            datosEmpleado += "Salario: $" + empleadoEn.getSalario() + "\n";
            JOptionPane.showMessageDialog(null, datosEmpleado, "Empleado encontrado", JOptionPane.INFORMATION_MESSAGE);
        }
        else { //Si el empleado no se encuentra en la lista
            JOptionPane.showMessageDialog(null, "El id: " + idEmpleado + " no pertenece a ningun empleado", "Empleado no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Metodo para eliminar empleado de la lista
    private static void EliminarEmpleado(){
        if(empleados.isEmpty()){ //Si no existen empleados registrados
            JOptionPane.showMessageDialog(null, "No existen empleados dentro del registro", "Error al buscar empleado", JOptionPane.ERROR_MESSAGE);
            return;
        }
            //Solicita id del empleado para buscarlo y eliminarlo
        String idEmpleado  = JOptionPane.showInputDialog(null,"Ingrese el id del empleado que desea eliminar", "Eliminar empleado", JOptionPane.INFORMATION_MESSAGE);

        boolean encontrado = false;
        Empleado empleadoEn = new Empleado();

        //Recorre el listado de empleados
        for(Empleado empleado : empleados){
            //Compara la id ingresada por el usuario se busca dentro de la lista
            if (idEmpleado.equals(empleado.getId())){//Si el id pertenece a un empleado
                empleadoEn = empleado;
                encontrado = true;
            }
        }

        if(encontrado){//Si el empleado se encuentra en la lista
            String datosEmpleado;
            datosEmpleado = "¿Desea eliminar los datos del siguiente empleado? \n\n";
            datosEmpleado += "ID: " + empleadoEn.getId() + "\n";
            datosEmpleado += "Nombre: " + empleadoEn.getNombre() + "\n";
            datosEmpleado += "Puesto: " + empleadoEn.getPuesto() + "\n";
            datosEmpleado += "Salario: $" + empleadoEn.getSalario() + "\n";

            int opcion = JOptionPane.showConfirmDialog(null, datosEmpleado, "Eliminar empleado", JOptionPane.INFORMATION_MESSAGE);

            if(opcion == 0){//Si se confrima la eliminacion del empleado
                empleados.remove(empleadoEn);
                JOptionPane.showMessageDialog(null, "Datos borrados exitosamente");
            }
        }
        else{//Si el empleado no se encuentra en la lista
            JOptionPane.showMessageDialog(null, "El id: " + idEmpleado + " no pertenece a ningun empleado", "Error al eliminar empleado", JOptionPane.ERROR_MESSAGE);
        }
    }
}
