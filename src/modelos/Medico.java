/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import Controller.GestionConsulta;

/**
 *
 * @author USER
 */
public class Medico extends Empleado implements HorarioDisponible {

    private String especialidad;
    private GestionConsulta gestionconsulta;
    private Horario[] horarios;
    private int cantHorarios;
    private ConversorDia conversor = new ConversorDiaSemana();

    public Medico(String dni, String nombres, String apellidos, String telefono, String rol, String especialidad, GestionConsulta gestionconsulta) {
        super(dni, nombres, apellidos, telefono, rol);
        this.especialidad = especialidad;
        this.gestionconsulta = gestionconsulta;
        this.horarios = new Horario[50];
        this.cantHorarios = 0;

    }

    public Consulta CrearConsulta(String motivo, String antecedentes, String signosvitales, String examenfisico, String diagnostico,
            String plan, Receta receta, double precio, Paciente paciente, Cita cita, Consultorio consultorio) {
        if (!cita.getEstado().equalsIgnoreCase("EN SALA")) {
            System.out.println("No se puede crear consulta. El paciente no está en sala.");
            return null;
        }
        Consulta nueva = new Consulta(motivo, antecedentes, signosvitales, examenfisico, diagnostico, plan, receta, precio, "ABIERTA", this, paciente, cita, consultorio);
        gestionconsulta.AgregarConsulta(nueva);
        System.out.println("Consulta creada correctamente. Estado: Abierta");
        return nueva;

    }

    public boolean abrirConsulta(Cita cita) {
        if (!cita.getEstado().equalsIgnoreCase("EN SALA")) {
            System.out.println("La cita debe estar en sala para iniciar consulta");
            return false;
        }
        System.out.println("El paciente se encuentra en sala");
        return true;
    }

    public void finalizarConsulta(Consulta consulta) {
        if (!consulta.getEstado().equalsIgnoreCase("ABIERTA")) {
            System.out.println("La consulta no puede finalizarse porque no está ABIERTA.");
            return;
        }

        if (!consulta.getCita().getEstado().equalsIgnoreCase("EN SALA")) {
            System.out.println("No se puede finalizar porque el paciente no está EN SALA.");
            return;
        }
        consulta.setEstado("ATENDIDA");
        consulta.getCita().Atendida();
        consulta.getConsultorio().CambiarEstado("Disponible");
        consulta.getPaciente().RegistrarEnHistoria(consulta);
        System.out.println("Consulta finalizada. La cita fue ATENDIDA.");
    }

    public void IniciarOrden(Orden orden) {
        if (!orden.getEstado().equalsIgnoreCase("PENDIENTE")) {
            System.out.println("La orden no puede pasar a proceso.");
            return;
        }
        orden.setEstado("EN PROCESO");
        System.out.println("Orden en proceso: " + orden.getNombre());
    }

    public void RegistrarResultado(Orden orden, String resultado) {
        if (!orden.getEstado().equalsIgnoreCase("EN PROCESO")) {
            System.out.println("La orden debe estar en proceso para registrar el resultado.");
            return;
        }
        orden.setResultado(resultado);
        orden.setEstado("CON RESULTADO");
        System.out.println("Resultado registrado en la orden.");
    }

    public void EntregarOrden(Orden orden) {
        if (!orden.getEstado().equalsIgnoreCase("CON RESULTADO")) {
            System.out.println("La orden no puede ser entregada al paciente.");
            return;
        }
        orden.setEstado("ENTREGADA");
        System.out.println("Orden entregada al paciente.");
    }

    public void CrearOrden(Consulta consulta, String nombre, String descripcion, double precio) {
        if (!consulta.getEstado().equalsIgnoreCase("ABIERTA")) {
            System.out.println("No se puede agregar una orden porque la consulta no está ABIERTA.");
            return;
        }

        Orden nueva = new Orden(nombre, descripcion, precio, "PENDIENTE");
        consulta.AgregarOrden(nueva);
        System.out.println("Orden agregada correctamente: " + nombre);
    }

    @Override
    public boolean agregarHorario(Horario horario) {
        for (int i = 0; i < cantHorarios; i++) {
            if (horarios[i].Mostrar().equals(horario.Mostrar())) {
                System.out.println("Este horario ya está registrado ");
                return false;
            }
        }
        if (cantHorarios < horarios.length) {
            horarios[cantHorarios] = horario;
            cantHorarios++;
            return true;

        }
        System.out.println("No hay espacio para más horarios");
        return false;
    }

    @Override
    public boolean estaDisponible(String fecha, String hora) {
        String diaConsulta = conversor.obtenerDiaconFecha(fecha);
        for (int i = 0; i < cantHorarios; i++) {
            if (horarios[i].Coincide(diaConsulta, hora)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String Mostrar() {
        String texto = super.Mostrar()
                + "\nEspecialidad: " + this.especialidad;

        if (cantHorarios == 0) {
            texto += "\nHorarios: No tiene horarios registrados\n";
        } else {
            texto += "\nHorarios:\n";
            for (int i = 0; i < cantHorarios; i++) {
                texto += "  - " + horarios[i].Mostrar() + "\n";
            }
        }

        return texto;
    }
}
