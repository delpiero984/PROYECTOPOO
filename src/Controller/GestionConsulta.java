/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import modelos.Cita;
import modelos.Consulta;
import modelos.Receta;

/**
 *
 * @author USER
 */
public class GestionConsulta {

    
    private static Consulta[] consultas;
    private static int cantidad;

    public GestionConsulta() {
        
        if (consultas == null) {
            consultas = new Consulta[50];
            cantidad = 0;
        }
    }
    

    
    public void AgregarConsulta(Consulta consulta) {
        if (cantidad < consultas.length) {
            consultas[cantidad] = consulta;
            cantidad++;
        } else {
            System.out.println("No hay más espacio para más consultas");
        }
    }


    // BUSCAR CONSULTA POR CITA
    public Consulta BuscarPorCita(Cita cita) {
        for (int i = 0; i < cantidad; i++) {
            if (consultas[i].getCita().equals(cita)) {
                return consultas[i];
            }
        }
        return null;
    }

    // ELIMINAR CONSULTA POR CITA
    public void EliminarPorCita(Cita cita) {
        for (int i = 0; i < cantidad; i++) {
            if (consultas[i].getCita().equals(cita)) {

                Consulta eliminada = consultas[i];

                consultas[i] = consultas[cantidad - 1];
                consultas[cantidad - 1] = null;
                cantidad--;

                System.out.println(
                        "Consulta eliminada (Paciente: " +
                                eliminada.getCita().getPaciente().getNombres() + ")");
                return;
            }
        }
        System.out.println("No existe consulta asociada a esa cita.");
    }

    public void Modificar(String motivo, Consulta nuevaconsulta) {
        boolean encontrado = false;
        for (int i = 0; i < cantidad; i++) {
            if (consultas[i].getMotivo().equalsIgnoreCase(motivo)) {
                consultas[i] = nuevaconsulta;
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se hallo ese motivo de consulta");
        }
    }

    public String Mostrar() {
        String cad = "";
        for (int i = 0; i < cantidad; i++) {
            cad += consultas[i].Mostrar();
        }
        return cad;
    }
    public static modelos.Consulta[] getConsultas() {
        return consultas;
    }
    
    public static int getCantidad() {
        return cantidad;
    }
}