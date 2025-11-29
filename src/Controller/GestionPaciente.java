/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import modelos.HistoriaClinica;
import modelos.Paciente;

public class GestionPaciente {

    private static Paciente[] pacientes;
    private static int cantidadpacientes;

    public GestionPaciente() {

        if (pacientes == null) {
            pacientes = new Paciente[100];
            cantidadpacientes = 0;
        }
    }

    public void Agregar(Paciente paciente) {
        if (cantidadpacientes < pacientes.length) {
            pacientes[cantidadpacientes] = paciente;
            cantidadpacientes++;
        } else {
            System.out.println("No hay espacio");
        }
    }

    public Paciente buscarPorDNI(String dni) {
        for (int i = 0; i < cantidadpacientes; i++) {
            if (pacientes[i].getDni().equals(dni)) {
                return pacientes[i];
            }
        }
        return null;
    }

    public void ModificarporDni(String dni, Paciente datosnuevos) {

        for (int i = 0; i < cantidadpacientes; i++) {
            if (pacientes[i].getDni().equalsIgnoreCase(dni)) {
                pacientes[i] = datosnuevos;
                return;
            }
        }
        System.out.println("Paciente no encontrado");
    }

    public void Eliminar(String dni) {
        for (int i = 0; i < cantidadpacientes; i++) {
            if (pacientes[i].getDni().equals(dni)) {
                pacientes[i] = pacientes[cantidadpacientes - 1];
                pacientes[cantidadpacientes - 1] = null;
                cantidadpacientes--;
                System.out.println("Paciente eliminado");
                return;
            }
        }
        System.out.println("Paciente no encontrado");
    }

    public HistoriaClinica buscarHistoriaPorDni(String dni) {
        Paciente p = buscarPorDNI(dni);

        if (p == null) {
            System.out.println("No existe un paciente con el DNI: " + dni);
            return null;
        }
        if (p.getHistoria() == null) {
            System.out.println("El paciente no tiene historia clínica registrada.");
            return null;
        }

        return p.getHistoria();
    }

    public String ver() {
        String cad = "";
        for (int i = 0; i < cantidadpacientes; i++) {
            cad += pacientes[i].Mostrar() + "\n";
        }
        return cad;
    }
}
