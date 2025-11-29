/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import Controller.GestionCita;
import Controller.GestionConsultorio;
import Controller.GestionEmpleado;
import Controller.GestionPaciente;

/**
 *
 * @author O26337
 */
public class Recepcionista extends Empleado {

    private GestionPaciente gestionpaciente;
    private GestionCita gestioncita;
    private GestionEmpleado gestionempleado;
    private GestionConsultorio gestionconsultorio;

    public Recepcionista(String dni, String nombres, String apellidos, String telefono, String rol, GestionPaciente gestionpaciente,
            GestionCita gestioncita, GestionEmpleado gestionempleado, GestionConsultorio gestionconsultorio) {
        super(dni, nombres, apellidos, telefono, rol);
        this.gestionpaciente = gestionpaciente;
        this.gestioncita = gestioncita;
        this.gestionempleado = gestionempleado;
        this.gestionconsultorio = gestionconsultorio;
    }

    public void AñadirPaciente(String dni, String nombres, String apellidos, String telefono, String fechadenacimiento, String sexo, String contactoemergencia) {
        Paciente existente = gestionpaciente.buscarPorDNI(dni);

        if (existente != null) {
            System.out.println("Ya existe un paciente con el DNI: " + dni);
            return;
        }
        Paciente nuevo = new Paciente(dni, nombres, apellidos, telefono, fechadenacimiento, sexo, contactoemergencia);
        gestionpaciente.Agregar(nuevo);
        System.out.println("Paciente añadido correctamente");
    }

    public void ModificarPaciente(String dni, String nuevonombre, String nuevoApellido, String nuevoTelefono, String nuevaFechadenacimiento,
            String nuevoSexo, String nuevoContactodeEmergencia) {
        Paciente existente = gestionpaciente.buscarPorDNI(dni);
        if (existente == null) {
            System.out.println("Paciente con DNI: " + dni + " no encontrado");
            return;
        }
        Paciente actualizado = new Paciente(dni, nuevonombre, nuevoApellido, nuevoTelefono, nuevaFechadenacimiento, nuevoSexo, nuevoContactodeEmergencia);
        gestionpaciente.ModificarporDni(dni, actualizado);
        System.out.println("Paciente con DNI: " + dni + " fue modificado correctamente");

    }

    public void EliminarPaciente(String dni) {
        Paciente p = gestionpaciente.buscarPorDNI(dni);
        if (p == null) {
            System.out.println("Paciente con DNI: " + dni + " no encontrado");
            return;
        }
        gestionpaciente.Eliminar(dni);
        System.out.println("Paciente con DNI: " + dni + " fue eliminado correctamente");
    }

    public void CrearCita(String fecha, String hora, String modalidad, String dniPaciente, String dniMedico, String codigoConsultorio) {
        Paciente paciente = gestionpaciente.buscarPorDNI(dniPaciente);
        if (paciente == null) {
            System.out.println("No existe paciente con DNI: " + dniPaciente);
            return;
        }

        Empleado emp = gestionempleado.BuscarEmpleado(dniMedico);
        if (emp == null || !(emp instanceof Medico)) {
            System.out.println("No existe médico con DNI: " + dniMedico);
            return;
        }
        Medico medico = (Medico) emp;

        Consultorio consultorio = gestionconsultorio.Buscar(codigoConsultorio);
        if (consultorio == null) {
            System.out.println("No existe consultorio con código " + codigoConsultorio);
            return;
        }

        if (modalidad.equalsIgnoreCase("Presencial")) {

            if (!medico.estaDisponible(fecha, hora)) {
                System.out.println("El médico NO está disponible en ese horario.");
                return;
            }

            if (!consultorio.estaDisponible(fecha, hora)) {
                System.out.println("El consultorio NO está disponible en ese horario.");
                return;
            }
        }

        Cita nueva = new Cita(fecha, hora, modalidad, paciente, medico, consultorio);

        if (gestioncita.AñadirCita(nueva)) {

            if (modalidad.equalsIgnoreCase("Presencial")) {
                consultorio.AgregarCita(nueva);
            }
            System.out.println("Cita creada correctamente.");
        }
    }

    public void ModificarCita(String fecha, String hora, Cita actualizada) {
        Cita existente = gestioncita.Buscarxfechayhora(fecha, hora);

        if (existente == null) {
            System.out.println("No existe una cita en esa fecha y hora");
            return;
        }

        if (!gestioncita.medicoDisponible(actualizada.getMedico(),
                actualizada.getFecha(),
                actualizada.getHora())) {
            System.out.println("El médico NO está disponible en ese horario.");
            return;
        }

        if (!gestioncita.ConsultorioDisponible(actualizada.getConsultorio(),
                actualizada.getFecha(),
                actualizada.getHora())) {
            System.out.println("El consultorio NO está disponible en ese horario.");
            return;
        }

        gestioncita.Modificar(fecha, hora, actualizada);

        Consultorio cons = existente.getConsultorio();
        Cita[] citasCons = cons.getCitas();

        for (int i = 0; i < citasCons.length; i++) {
            if (citasCons[i] == existente) {
                citasCons[i] = actualizada;
                break;
            }
        }

        System.out.println("Cita modificada correctamente.");
    }

    public void CancelarCita(String fecha, String hora) {
        gestioncita.EliminarCita(fecha, hora);
    }

    public boolean ValidarDisponibilidadMedica(Medico medico, String fecha, String hora) {
        return gestioncita.medicoDisponible(medico, fecha, hora);
    }

    public boolean ValidarDisponibilidaddeConsultorio(Consultorio consultorio, String fecha, String hora) {
        return gestioncita.ConsultorioDisponible(consultorio, fecha, hora);
    }

    public void Buscarcita(String Fecha, String hora) {
        Cita encontrada = gestioncita.Buscarxfechayhora(Fecha, hora);
        if (encontrada == null) {
            System.out.println("No se encontro una cita a esa fecha y hora");
        } else {
            System.out.println("Cita encontrada: ");
            System.out.println(encontrada.Mostrar());
        }

    }

    public void ConfirmarCita(String fecha, String hora) {
        Cita c = gestioncita.Buscarxfechayhora(fecha, hora);

        if (c == null) {
            System.out.println("No existe una cita en esa fecha y hora.");
            return;
        }
        c.Confirmar();
        System.out.println("Cita confirmada correctamente.");
    }

    public void AdmitirPaciente(Cita cita) {
        cita.getConsultorio().CambiarEstado("Ocupado");
        cita.Marcarensala();
        System.out.println("Paciente admitido");
    }

    public void DarAltaPaciente(Cita cita) {
        if (!cita.getEstado().equalsIgnoreCase("ATENDIDA")) {
            System.out.println("El paciente aún no ha sido atendido por el médico. No se puede dar el alta.");
            return;
        }

        if (!cita.getConsultorio().getEstado().equalsIgnoreCase("Disponible")) {
            cita.getConsultorio().CambiarEstado("Disponible");
        }

        System.out.println("Paciente dado de alta correctamente.");

    }

}
