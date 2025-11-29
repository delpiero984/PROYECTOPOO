/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class prueba2 {

    public static void main(String[] args) {

        // ================================
        // 1. CREAR SISTEMA Y ADMIN
        // ================================
        Sistema sistema = new Sistema();
        Administrador admin = new Administrador("9999", "Carlos", "Perez", "9999", "ADMIN", sistema);

        // ================================
        // 2. CREAR EMPLEADOS
        // ================================
        admin.CrearEmpleado("30019865", "Jose", "Fu", "955123", "cajero", null, "Tarjeta");
        admin.CrearEmpleado("598237623", "Ana", "Gomez", "992564098", "medico", "Cirujano", null);
        admin.CrearEmpleado("19283471", "Tito", "Quispe", "998512098", "medico", "Pediatra", null);
        admin.CrearEmpleado("20015612", "Ana", "Ramirez", "912345541", "recepcionista", null, null);
        admin.CrearEmpleado("40015274", "Elena", "Vargas", "955777412", "administrador", null, null);

        admin.ModificarEmpleado("30019865", "PEPE", "Gomez", "9812374", "cajero", null, "Efectivo");



        Medico medico = (Medico) sistema.getGestionEmpleados().BuscarEmpleado("598237623");
        Recepcionista recep = (Recepcionista) sistema.getGestionEmpleados().BuscarEmpleado("20015612");
        Cajero cajero = (Cajero) sistema.getGestionEmpleados().BuscarEmpleado("30019865");

        // ================================
        // 3. CONSULTORIOS Y HORARIOS
        // ================================
        admin.RegistrarConsultorio("C01", "Cirugia", "Disponible");
        admin.RegistrarConsultorio("C02", "Pediatria", "Disponible");
        admin.RegistrarConsultorio("C99", "Dermatología", "Disponible");
        System.out.println("=== EMPLEADOS REGISTRADOS ===");
        admin.CrearHorarioMedico("598237623", "Lunes", "08:00", "14:00");
        admin.CrearHorarioMedico("19283471", "Lunes", "10:00", "18:00");
        System.out.println(sistema.getGestionEmpleados().Ver());
        admin.CrearHorarioConsultorio("C01", "Lunes", "08:00", "14:00");
        admin.CrearHorarioConsultorio("C02", "Martes", "10:00", "18:00");
        admin.ModificarConsultorio("C99", "Dermatología", "Ocupado");
        admin.EliminarConsultorio("C99");
        System.out.println("\n=== CONSULTORIOS REGISTRADOS ===");
        sistema.getGestionConsultorios().Ver();

        // ================================
        // 4. PACIENTES
        // ================================
        recep.AñadirPaciente("501", "Pedro", "Lopez", "987321654",
                "12/03/1995", "Masculino", "999111222");
        recep.AñadirPaciente("502", "Maria", "Torres", "955112233",
                "20/10/2000", "Femenino", "988776655");

        recep.ModificarPaciente("501", "Pedro", "Lopez Ramirez",
                "987000111", "12/03/1995", "Masculino", "999222333");

        System.out.println("\n=== PACIENTES REGISTRADOS ===");
        System.out.println(sistema.getGestionPacientes().ver());


        Paciente paciente = sistema.getGestionPacientes().buscarPorDNI("501");
        if (paciente != null) {
            System.out.println("=== PACIENTE ENCONTRADO ===");
            System.out.println(paciente.Mostrar());
        }

        recep.EliminarPaciente("502");
        System.out.println("\n=== PACIENTES TRAS ELIMINAR ===");
        System.out.println(sistema.getGestionPacientes().ver());

        // ================================
        // 5. CREAR CITA ORIGINAL (09:00)
        // ================================
        System.out.println("--- CREANDO CITA ---");
        recep.CrearCita("10/03/2025", "09:00", "Presencial", "501", "598237623", "C01");
        recep.CrearCita("10/03/2025", "10:00", "Presencial", "501", "598237623", "C01");
        System.out.println("Antes de eliminar:");
        recep.Buscarcita("10/03/2025", "10:00");

        recep.CancelarCita("10/03/2025", "10:00");

        System.out.println("Después de eliminar:");
        recep.Buscarcita("15/03/2025", "11:00");
        System.out.println("\nBuscando cita 10/03/2025 09:00:");
        recep.Buscarcita("10/03/2025", "09:00");

        Consultorio cons = sistema.getGestionConsultorios().Buscar("C01");

        // ================================
        // 5.1 MODIFICAR CITA 09:00 → 10:00
        // ================================
        Cita citaModificada = new Cita("10/03/2025", "10:00", "Presencial", paciente, medico, cons);
        System.out.println("\n=== MODIFICANDO CITA 09:00 - 10:00 ===");
        recep.ModificarCita("10/03/2025", "09:00", citaModificada);
        System.out.println(recep.ValidarDisponibilidadMedica(medico,"10/03/2025", "10:00"));
        System.out.println(recep.ValidarDisponibilidaddeConsultorio(cons,"10/03/2025", "10:00"));
        System.out.println("\nBuscando cita 10/03/2025 10:00:");
        recep.Buscarcita("10/03/2025", "10:00");

        Cita cita = sistema.getGestionCitas().Buscarxfechayhora("10/03/2025", "10:00");

        // ================================
        // 6. CONFIRMAR Y ADMITIR CITA
        // ================================
        System.out.println("\n=== CONFIRMANDO CITA (10:00) ===");
        recep.ConfirmarCita("10/03/2025", "10:00");

        System.out.println("\n=== ADMISION PACIENTE (EN SALA) ===");
        recep.AdmitirPaciente(cita); 

        System.out.println("\n=== MÉDICO ABRE CONSULTA ===");
        medico.abrirConsulta(cita); 

        // ================================
        // 7. CREAR CONSULTA, RECETA Y ÓRDENES
        // ================================
        System.out.println("\n=== CREANDO CONSULTA CLÍNICA ===");

        Receta receta = new Receta();
        receta.AgregarMedicamento(500, 3, 5, "Paracetamol", "Genérico");
        receta.AgregarMedicamento(200, 2, 7, "Ibuprofeno", "Genérico");

        Consulta consulta = medico.CrearConsulta("Dolor abdominal","Sin antecedentes relevantes","PA: 120/80, FC: 80, Temperatura: 37.0",
                "Dolor a la palpación en FID","Apendicitis aguda","Derivar a cirugía, analgesia y estudios",receta,
                150.0,paciente,cita,cons);

        medico.CrearOrden(consulta, "Hemograma completo", "Laboratorio", 40.0);
        medico.CrearOrden(consulta, "Ecografía abdominal", "Imagenología", 120.0);

        System.out.println("\n=== PROCESANDO ÓRDENES ===");
        for (int i = 0; i < consulta.getCantordenes(); i++) {
            Orden o = consulta.getOrdenes()[i];
            medico.IniciarOrden(o);
            medico.RegistrarResultado(o, "Resultado automático de " + o.getNombre());
            medico.EntregarOrden(o);
        }

        System.out.println("\n=== ÓRDENES ACTUALIZADAS ===");
        for (int i = 0; i < consulta.getCantordenes(); i++) {
            System.out.println(consulta.getOrdenes()[i].Mostrar());
        }

        System.out.println("\n=== RESUMEN DE CONSULTA ===");
        System.out.println(consulta.Mostrar());

        // ================================
        // 8. CIERRE DE CONSULTA Y ALTA
        // ================================
        System.out.println("\n=== FINALIZANDO CONSULTA ===");
        medico.finalizarConsulta(consulta); // 

        System.out.println("\n=== DAR ALTA PACIENTE (Recepción) ===");
        recep.DarAltaPaciente(cita);

        // ================================
        // 9. HISTORIA CLÍNICA 
        // ================================
        System.out.println("\n=== HISTORIA CLÍNICA DEL PACIENTE ===");
        paciente.getHistoria().ver();

        // ================================
        // 10. FACTURACIÓN Y COMPROBANTES
        // ================================
        System.out.println("\n=== FACTURACIÓN ===");

        // FACTURA 1
        Factura factura1 = cajero.generarFactura(1, "Consulta + Órdenes", consulta, "Tarjeta");

        System.out.println("\n--- COMPROBANTE FACTURA 1 ---");
        System.out.println(cajero.GenerarComprobante(factura1, consulta));

        // FACTURA 2 
        Factura factura2 = cajero.generarFactura(2, "Consulta + Órdenes (segunda factura)", consulta, "Efectivo");

        System.out.println("\n--- COMPROBANTE FACTURA 2 ---");
        System.out.println(cajero.GenerarComprobante(factura2, consulta));

        // ================================
        // 11. REPORTES
        // ================================
        admin.generarReporteProduccionPorMedico();

        admin.generarReporteConsultorios();

        admin.GenerarReportIngresos();
    }
}
