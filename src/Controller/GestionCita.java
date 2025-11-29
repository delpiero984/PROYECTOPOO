/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import modelos.Cita;
import modelos.Consultorio;
import modelos.Medico;
import modelos.Paciente;

public class GestionCita {

    private static Cita[] citas;
    private static int cantidad;

    public GestionCita() {
        if (citas == null) {
            citas = new Cita[100];
            cantidad = 0;
        }
    }

    public boolean medicoDisponible(Medico m, String fecha, String hora) {
        for (int i = 0; i < cantidad; i++) {
            Cita c = citas[i];
            if (c.getMedico().equals(m) && c.getFecha().equals(fecha) && c.getHora().equals(hora)) {

                if (!c.getEstado().equalsIgnoreCase("Cancelada")) {
                    return false; 
                }
            }
        }
        return true;
    }

    public boolean ConsultorioDisponible(Consultorio cons, String fecha, String hora) {
        if (!cons.getEstado().equalsIgnoreCase("Disponible")) {
            return false;
        }
        for (int i = 0; i < cantidad; i++) {
            Cita c = citas[i];
            if (c.getConsultorio().getCodigo().equals(cons.getCodigo()) && c.getFecha().equals(fecha) && c.getHora().equals(hora)) {

                if (!c.getEstado().equalsIgnoreCase("Cancelada")) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean AñadirCita(Cita cita) {

        if (!medicoDisponible(cita.getMedico(), cita.getFecha(), cita.getHora())) {
            System.out.println("Médico no disponible");
            return false; 
        }
        if (!ConsultorioDisponible(cita.getConsultorio(), cita.getFecha(), cita.getHora())) {
            System.out.println("Consultorio no disponible");
            return false;
        }

        if (cantidad < citas.length) {
            citas[cantidad] = cita;
            cantidad++;
            return true;
        }
        return false;
    }

    public void EliminarCita(String fecha, String hora) {
        boolean encontrado = false;
        for (int i = 0; i < cantidad; i++) {
            if (citas[i].getFecha().equalsIgnoreCase(fecha) && citas[i].getHora().equalsIgnoreCase(hora)) {
                citas[i] = citas[cantidad - 1];
                citas[cantidad - 1] = null;
                cantidad--;
                encontrado = true;
                System.out.println("Cita eliminada correctamente");
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró la cita");
        }
    }

    public static Cita[] getCitas() {
        return citas;
    }

    public static int getCantidad() {
        return cantidad;
    }

    public Cita Buscarxfechayhora(String fecha, String hora) {
        for (int i = 0; i < cantidad; i++) {
            if (citas[i].getFecha().equalsIgnoreCase(fecha) && citas[i].getHora().equalsIgnoreCase(hora)) {
                return citas[i];
            }
        }
        return null;
    }

    public String GenerarReportePorMedico() {
        String reporte = "=== REPORTE GENERAL DE CITAS ===\n\n";
        if (cantidad == 0) return "No hay citas registradas en el sistema.";
        
        for (int i = 0; i < cantidad; i++) {
            reporte += (i + 1) + ". " + citas[i].Mostrar() + "\n--------------------\n";
        }
        reporte += "\nTotal de citas registradas: " + cantidad;
        return reporte;
    }

    public void Modificar(String fecha, String hora, Cita datosnuevos) {
         for (int i = 0; i < cantidad; i++) {
            if (citas[i].getFecha().equalsIgnoreCase(fecha) && citas[i].getHora().equalsIgnoreCase(hora)) {
                citas[i] = datosnuevos;
                return;
            }
         }
    }
}