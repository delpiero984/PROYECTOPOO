/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import modelos.Consultorio;

public class GestionConsultorio {

    private static Consultorio[] consultorios;
    private static int cantidad;

    public GestionConsultorio() {

        if (consultorios == null) {
            consultorios = new Consultorio[30];
            cantidad = 0;
        }
    }

    public static Consultorio[] getConsultorios() {
        return consultorios;
    }

    public static int getCantidad() {
        return cantidad;
    }
    
    

    public Consultorio Buscar(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (consultorios[i].getCodigo().equalsIgnoreCase(codigo)) {
                return consultorios[i];
            }
        }
        return null;
    }

    public boolean AñadirConsultorio(Consultorio consultorio) {
        if (consultorio == null || consultorio.getCodigo() == null || consultorio.getCodigo().isEmpty()) {
            System.out.println("Consultorio inválido.");
            return false;
        }
        for (int i = 0; i < cantidad; i++) {
            if (consultorios[i].getCodigo().equalsIgnoreCase(consultorio.getCodigo())) {
                System.out.println("Ya existe un consultorio con el código: " + consultorio.getCodigo());
                return false;
            }
        }
        if (cantidad < consultorios.length) {
            consultorios[cantidad] = consultorio;
            cantidad++;
            System.out.println("Consultorio registrado");
            return true;
        }
        System.out.println("No hay más espacios para consultorios");
        return false;
    }

    public void EliminarConsultorio(String codigo) {
        boolean encontrado = false;
        for (int i = 0; i < cantidad; i++) {
            if (consultorios[i].getCodigo().equals(codigo)) {
                String eliminado = consultorios[i].getCodigo();
                consultorios[i] = consultorios[cantidad - 1];
                cantidad--;
                System.out.println("Se elimino el consultorio: " + eliminado);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Consultorio no encontrado");
        }
    }

    public void Modificar(String codigo, Consultorio nuevo) {
        for (int i = 0; i < cantidad; i++) {
            if (consultorios[i].getCodigo().equals(codigo)) {
                consultorios[i] = nuevo;
                System.out.println("Consultorio: " + consultorios[i].getCodigo() + " modificado correctamente");
                return;
            }
        }
        System.out.println("No se encontro ese consultorio");
    }

    public void Ver() {

        for (int i = 0; i < cantidad; i++) {
            System.out.println(consultorios[i].ver());
        }
    }
}
