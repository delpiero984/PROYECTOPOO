/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Consultorio implements HorarioDisponible {

    private String codigo;
    private String especialidad;
    private String estado;
    private Cita[] citas;
    private Horario[] horarios;
    private int cantHorarios;
    private int cantidadcitas;
    private ConversorDia conversor = new ConversorDiaSemana();

    public Consultorio(String codigo, String especialidad, String estado) {
        this.codigo = codigo;
        this.especialidad = especialidad;
        this.citas = new Cita[100];
        this.horarios = new Horario[50];
        this.cantHorarios = 0;
        this.cantidadcitas = 0;
        this.estado = estado;

    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Cita[] getCitas() {
        return citas;
    }

    public void setCitas(Cita[] citas) {
        this.citas = citas;
    }

    public int getCantidadcitas() {
        return cantidadcitas;
    }

    public void setCantidadcitas(int cantidadcitas) {
        this.cantidadcitas = cantidadcitas;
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

    public boolean AgregarCita(Cita cita) {
        for (int i = 0; i < cantidadcitas; i++) {
            if (citas[i].getFecha().equals(cita.getFecha())
                && citas[i].getHora().equals(cita.getHora())) {

                System.out.println("Ya existe una cita en este consultorio en esa fecha y hora.");
                return false;
            }
        }

        if (cantidadcitas < citas.length) {
            citas[cantidadcitas] = cita;
            cantidadcitas++;
            System.out.println("Cita agregada correctamente.");
            return true;
        }

        System.out.println("No hay más espacio para más citas.");
        return false;
    }

    @Override
    public boolean estaDisponible(String fecha, String hora) {

        if (!estado.equalsIgnoreCase("Disponible")) {
            return false;
        }
        String diaConsulta = conversor.obtenerDiaconFecha(fecha);
        boolean dentroHorario = false;

        for (int i = 0; i < cantHorarios; i++) {
            if (horarios[i].Coincide(diaConsulta, hora)) {
                dentroHorario = true;
                break;
            }
        }
        if (!dentroHorario) {
            return false;
        }
        for (int i = 0; i < cantidadcitas; i++) {
            if (citas[i].getFecha().equals(fecha)
                && citas[i].getHora().equals(hora)) {
                return false;

            }

        }
        return true;
    }

    public void CambiarEstado(String nuevoEstado) {
        if (nuevoEstado.equalsIgnoreCase("Disponible") || nuevoEstado.equalsIgnoreCase("Ocupado")
                || nuevoEstado.equalsIgnoreCase("Mantenimiento")) {
            this.estado = nuevoEstado;
        } else {
            System.out.println("Estado no válido");
        }
    }

    public String ver() {
        String cad = "\n--- CONSULTORIO ---\n";
        cad += "Código: " + codigo
                + "\nEspecialidad: " + especialidad
                + "\nEstado: " + estado
                + "\n\n--- HORARIOS ---\n";

        if (cantHorarios == 0) {
            cad += "No tiene horarios registrados\n";
        } else {
            for (int i = 0; i < cantHorarios; i++) {
                cad += "  - " + horarios[i].Mostrar() + "\n";
            }
        }

        cad += "\n--- CITAS ASIGNADAS ---\n";
        if (cantidadcitas == 0) {
            cad += "No tiene citas asignadas\n";
        } else {
            for (int i = 0; i < cantidadcitas; i++) {
                cad += (i + 1) + ". " + citas[i].Mostrar() + "\n";
            }
        }

        return cad;
    }

}
