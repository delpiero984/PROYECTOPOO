/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author O26337
 */
public class Administrador extends Empleado {

    private Sistema sistema;

    public Administrador(String dni, String nombres, String apellidos, String telefono, String rol, Sistema sistema) {
        super(dni, nombres, apellidos, telefono, rol);
        this.sistema = sistema;
    }

    public void CrearEmpleado(String dni, String nombres, String apellidos, String telefono, String rol, String especialidad, String metododepago) {
        Empleado nuevo = null;
        if (rol.equalsIgnoreCase("medico")) {
            if (especialidad == null || especialidad.isEmpty()) {
                System.out.println("El médico necesita una especialidad.");
            }
            nuevo = new Medico(dni, nombres, apellidos, telefono, rol, especialidad, sistema.getGestionConsulta());
        } else if (rol.equalsIgnoreCase("Recepcionista")) {
            nuevo = new Recepcionista(dni, nombres, apellidos, telefono, rol, sistema.getGestionPacientes(),
                    sistema.getGestionCitas(), sistema.getGestionEmpleados(), sistema.getGestionConsultorios());
        } else if (rol.equalsIgnoreCase("Cajero")) {
            if (metododepago == null || metododepago.isEmpty()) {
                System.out.println("El cajero necesita un método de pago");
            }
            nuevo = new Cajero(dni, nombres, apellidos, telefono, rol, sistema.getGestionFactura(), sistema.getGestionConsulta(), metododepago);
        } else if (rol.equalsIgnoreCase("Administrador")) {
            nuevo = new Administrador(dni, nombres, apellidos, telefono, rol, sistema);
        } else {
            System.out.println("Rol no válido");
            return;
        }
        sistema.getGestionEmpleados().AñadirEmpleado(nuevo);
        System.out.println("Empleado creado correctamente");
    }

    public void ModificarEmpleado(String dni, String nuevonombre, String nuevoApellido, String nuevoTelefono, String nuevoRol, String nuevaEspecialidad, String nuevoMetododepago) {
        Empleado existente = sistema.getGestionEmpleados().BuscarEmpleado(dni);
        Empleado actualizado = null;
        if (existente == null) {
            System.out.println("Empleado no encontrado");
            return;
        }
        if (nuevoRol.equalsIgnoreCase("Medico")) {
            actualizado = new Medico(dni, nuevonombre, nuevoApellido, nuevoTelefono, nuevoRol, nuevaEspecialidad, sistema.getGestionConsulta());
        } else if (nuevoRol.equalsIgnoreCase("Recepcionista")) {
            actualizado = new Recepcionista(dni, nuevonombre, nuevoApellido, nuevoTelefono, nuevoRol, sistema.getGestionPacientes(),
                    sistema.getGestionCitas(), sistema.getGestionEmpleados(), sistema.getGestionConsultorios());
        } else if (nuevoRol.equalsIgnoreCase("Cajero")) {
            actualizado = new Cajero(dni, nuevonombre, nuevoApellido, nuevoTelefono, nuevoRol, sistema.getGestionFactura(), sistema.getGestionConsulta(), nuevoMetododepago);
        } else if (nuevoRol.equals("Administrador")) {
            actualizado = new Administrador(dni, nuevonombre, nuevoApellido, nuevoTelefono, nuevoRol, sistema);
        } else {
            System.out.println("No se encontro ese rol");
            return;
        }
        sistema.getGestionEmpleados().Modificar(dni, actualizado);

    }

    public void EliminarEmpleadoporDni(String dni) {
        sistema.getGestionEmpleados().EliminarEmpleado(dni);
    }

    public void RegistrarConsultorio(String codigo, String especialidad, String estado) {
        if (!estado.equalsIgnoreCase("DISPONIBLE") && !estado.equalsIgnoreCase("OCUPADO") && !estado.equalsIgnoreCase("MANTENIMIENTO")) {
            System.out.println("ERROR: Estado inválido para consultorio.");
            return;
        }

        Consultorio c = new Consultorio(codigo, especialidad, estado);
        sistema.getGestionConsultorios().AñadirConsultorio(c);

    }

    public void EliminarConsultorio(String codigo) {
        sistema.getGestionConsultorios().EliminarConsultorio(codigo);
    }

    public void ModificarConsultorio(String codigo, String nuevaEspecialidad, String nuevoEstado) {
        if (!nuevoEstado.equalsIgnoreCase("DISPONIBLE")
                && !nuevoEstado.equalsIgnoreCase("OCUPADO")
                && !nuevoEstado.equalsIgnoreCase("MANTENIMIENTO")) {

            System.out.println("ERROR: Estado inválido.");
            return;
        }

        Consultorio existente = sistema.getGestionConsultorios().Buscar(codigo);

        if (existente == null) {
            System.out.println("ERROR: No existe un consultorio con código " + codigo);
            return;
        }

        existente.setEspecialidad(nuevaEspecialidad);
        existente.setEstado(nuevoEstado);

        System.out.println("Consultorio " + codigo + " modificado correctamente.");
    }

    public void CrearHorarioMedico(String dniMedico, String dia, String inicio, String fin) {

        Empleado emp = sistema.getGestionEmpleados().BuscarEmpleado(dniMedico);

        if (emp == null) {
            System.out.println("No existe un empleado con el DNI: " + dniMedico);
            return;
        }

        if (!(emp instanceof Medico)) {
            System.out.println("El empleado con DNI " + dniMedico + " no es un medico.");
            return;
        }

        Medico medico = (Medico) emp;

        Horario h = new Horario(dia, inicio, fin);

        if (medico.agregarHorario(h)) {
            System.out.println("Horario agregado correctamente al medico " + medico.getNombres());
        } else {
            System.out.println("No se pudo agregar el horario (repetido o sin espacio).");
        }
    }

    public void CrearHorarioConsultorio(String codigo, String dia, String inicio, String fin) {

        Consultorio consultorio = sistema.getGestionConsultorios().Buscar(codigo);

        if (consultorio == null) {
            System.out.println("No existe consultorio con código " + codigo);
            return;
        }

        Horario h = new Horario(dia, inicio, fin);

        if (consultorio.agregarHorario(h)) {
            System.out.println("Horario agregado correctamente al consultorio " + codigo);
        } else {
            System.out.println("No se pudo agregar el horario (repetido o sin espacio).");
        }
    }

    public void generarReporteProduccionPorMedico() {

        System.out.println("===== REPORTE DE PRODUCCIÓN POR MÉDICO =====\n");

        Empleado[] empleados = sistema.getGestionEmpleados().getEmpleados();
        int totalEmpleados = sistema.getGestionEmpleados().getCantidad();

        if (totalEmpleados == 0) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        Consulta[] consultas = sistema.getGestionConsulta().getConsultas();
        int totalConsultas = sistema.getGestionConsulta().getCantidad();

        Factura[] facturas = sistema.getGestionFactura().getFacturas();
        int totalFacturas = sistema.getGestionFactura().getCantidad();

        for (int i = 0; i < totalEmpleados; i++) {

            if (empleados[i] instanceof Medico) {

                Medico medico = (Medico) empleados[i];

                int consultasRealizadas = 0;
                int facturasEmitidas = 0;
                double totalFacturado = 0;

                for (int j = 0; j < totalConsultas; j++) {
                    if (consultas[j].getMedico().getDni().equals(medico.getDni())) {
                        consultasRealizadas++;
                    }
                }

                for (int k = 0; k < totalFacturas; k++) {
                    Factura f = facturas[k];

                    if (f.getConsulta().getMedico().getDni().equals(medico.getDni())) {
                        facturasEmitidas++;
                        totalFacturado += f.CalcularPago();
                    }
                }

                System.out.println("MÉDICO: " + medico.getNombres() + " " + medico.getApellidos());
                System.out.println("Consultas realizadas: " + consultasRealizadas);
                System.out.println("Facturas generadas: " + facturasEmitidas);
                System.out.println("Total facturado: S/ " + totalFacturado);
                System.out.println("-----------------------------------\n");
            }
        }
    }

    public void generarReporteConsultorios() {
        System.out.println("----REPORTE DE CONSULTORIO----");
        sistema.getGestionConsultorios().Ver();
        System.out.println("------------------------------");
    }

    public void GenerarReportIngresos() {
        double total = sistema.getGestionFactura().CalculototalFacturado();
        System.out.println("----REPORTE DE INGRESOS----");
        System.out.println("Total geneado por facturas: " + sistema.getGestionFactura().CalculototalFacturado());
    }
}
