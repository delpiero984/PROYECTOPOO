/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Cita implements Estadodecita {

    private String fecha;
    private String hora;
    private String modalidad;
    private Paciente paciente;
    private Medico medico;
    private Consultorio consultorio;
    private String estado;

    public Cita(String fecha, String hora, String modalidad, Paciente paciente, Medico medico, Consultorio consultorio) {
        this.fecha = fecha;
        this.hora = hora;
        this.modalidad = modalidad;
        this.paciente = paciente;
        this.medico = medico;
        this.consultorio = consultorio;
        this.estado = "PENDIENTE";
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }
    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }
    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Consultorio getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(Consultorio consultorio) {
        this.consultorio = consultorio;
    }
    
    

    @Override
    public void Confirmar() {
        if (!estado.equalsIgnoreCase("PENDIENTE")) {
            System.out.println("Solo las citas PENDIENTES pueden confirmarse.");
            return;
        }
        this.estado = "CONFIRMADA";
    }

    @Override
    public void Cancelar() {
        if (estado.equalsIgnoreCase("ATENDIDA")) {
            System.out.println("No se puede cancelar una cita ATENDIDA.");
            return;
        }
        if (estado.equalsIgnoreCase("CANCELADA")) {
            System.out.println("La cita ya estaba cancelada.");
            return;
        }
        this.estado = "CANCELADA";
    }

    @Override
    public void Marcarensala() {
        if (!estado.equalsIgnoreCase("CONFIRMADA")) {
            System.out.println("Solo las citas CONFIRMADAS pueden pasar a EN SALA.");
            return;
        }
        this.estado = "EN SALA";
    }

    @Override
    public void Atendida() {
        if (!estado.equalsIgnoreCase("EN SALA")) {
            System.out.println("Solo las citas EN SALA pueden ser marcadas como ATENDIDAS.");
            return;
        }
        this.estado = "ATENDIDA";
    }

    @Override
    public void Pendiente() {
        this.estado="PENDIENTE";
    }

    public String Mostrar() {
        return "CITA:\nFecha: " + fecha
                + "\nHora: " + hora
                + "\nModalidad: " + modalidad
                + "\nPaciente: " + paciente.getNombres()+" "+paciente.getApellidos()
                + "\nMédico: " + medico.getNombres()+" "+medico.getApellidos()
                + "\nConsultorio: " + consultorio.getCodigo()
                + "\nEstado: " + estado + "\n";
    }



}
