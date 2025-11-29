/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class HistoriaClinica {
    private Consulta[] consultas;
    private int cantidadconsultas;
    private Paciente paciente;

    public HistoriaClinica(Paciente paciente) {
        this.paciente=paciente;
        this.consultas= new Consulta[1000];
        this.cantidadconsultas=0;
    }

    public Paciente getPaciente() {
        return paciente;
    }
    
    
    public void AñadirConsulta(Consulta consulta){
        if (this.cantidadconsultas<consultas.length) {  
            consultas[cantidadconsultas]=consulta;
            this.cantidadconsultas++; 
        } else {
            System.out.println("No hay más espacio");
        }
    }
    
    public void Modificar(String motivo, Consulta nueva){
        for (int i = 0; i < cantidadconsultas; i++) {
            if (consultas[i].getMotivo().equalsIgnoreCase(motivo)) {
                consultas[i]=nueva;
                System.out.println("Consultada modificada correctamente");
                return;
            }
        }
        System.out.println("No se encontro ninguna consulta con ese motivo");
    }
    
    public void Eliminar(String motivo){
        for (int i = 0; i < cantidadconsultas; i++) {
            if (consultas[i].getMotivo().equalsIgnoreCase(motivo)) {
                consultas[i]=consultas[cantidadconsultas-1];
                consultas[cantidadconsultas-1]=null;
                cantidadconsultas--;
                System.out.println("Consulta eliminada exitosamente");
                return;
            }
        }
        System.out.println("No se encontro ninguna consulta con ese motivo");
    }
    
    public void ver(){
        System.out.println("===== HISTORIA CLÍNICA =====");

        if (paciente != null) {
            System.out.println("Paciente: " + paciente.getNombres() + " " + paciente.getApellidos());
            System.out.println("DNI: " + paciente.getDni());
        }

        if (cantidadconsultas == 0) {
            System.out.println("No hay consultas registradas.");
            return;
        }

        for (int i = 0; i < cantidadconsultas; i++) {
            System.out.println("\nCONSULTA #" + (i + 1));
            System.out.println(consultas[i].Mostrar());
        }
    }
}