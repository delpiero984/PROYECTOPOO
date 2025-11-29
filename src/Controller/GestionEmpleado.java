/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import modelos.Empleado;

/**
 *
 * @author O26337
 */
public class GestionEmpleado {

    private static Empleado[] empleados;
    private static int cantidad;

    public GestionEmpleado() {
        
        if (empleados == null) {
            empleados = new Empleado[100];
            cantidad = 0;
        }
    }

    public static Empleado[] getEmpleados() {
        return empleados;
    }

    public static int getCantidad() {
        return cantidad;
    }
    
    

    public Empleado BuscarEmpleado(String dni) {
        if (dni==null || dni.isEmpty()) {
            System.out.println("DNI invalido.");
            return null;
        }
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i]!=null && empleados[i].getDni().equals(dni)) {
                return empleados[i];
            }
        }
        return null;
    }

    public boolean AñadirEmpleado(Empleado empleado) {
        if (BuscarEmpleado(empleado.getDni())!=null) {
            System.out.println("Ya existe un empleado con el dni: "+empleado.getDni());
            return false;
        }
        if (cantidad < empleados.length) {
            empleados[cantidad] = empleado;
            cantidad++;
            return true;
        }
        System.out.println("No hay espacios para más empleados");
        return false;
    }

    public void EliminarEmpleado(String dni) {
        boolean encontrado = false;
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getDni().equals(dni)) {
                String eliminado = empleados[i].getDni();
                empleados[i] = empleados[cantidad - 1];
                empleados[cantidad - 1] = null;
                cantidad--;
                encontrado = true;
                System.out.println("Se elimino el empleado con DNI: "+eliminado);
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se ha encontrado a ese empleado");
        }
    }

    public void Modificar(String dni, Empleado datosNuevos) {
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getDni().equals(dni)) {
                empleados[i] = datosNuevos;
                System.out.println("Se modifico el empleado con DNI: "+empleados[i].getDni());
                return;
            }
        }
        System.out.println("No se encontro ese empleado");
    }
    public String Ver(){
        String cad="";
        for (int i = 0; i < cantidad; i++) {
            cad+=empleados[i].Mostrar()+"\n\n";
            
        }
        return cad;
    }
}
