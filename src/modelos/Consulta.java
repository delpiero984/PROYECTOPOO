/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

public class Consulta {

    private String motivo;
    private String antecedentes;
    private String signosvitales;
    private String estado;
    private double precio;
    private String examenfisico;
    private String diagnostico;
    private String plan;
    private Receta receta;
    private Orden[] ordenes;
    private int cantordenes;
    private Cita cita;
    private Medico medico;
    private Paciente paciente;
    private Consultorio consultorio;

    public Consulta(String motivo, String antecedentes, String signosvitales, String examenfisico, String diagnostico, String plan,
            Receta receta, double precio, String estado, Medico medico, Paciente paciente, Cita cita, Consultorio consultorio) {
        this.motivo = motivo;
        this.antecedentes = antecedentes;
        this.signosvitales = signosvitales;
        this.examenfisico = examenfisico;
        this.diagnostico = diagnostico;
        this.plan = plan;
        this.ordenes = new Orden[5];
        this.cantordenes = 0;
        this.receta = receta;
        this.precio = precio;
        this.medico = medico;
        this.paciente = paciente;
        this.cita = cita;
        this.consultorio = consultorio;
        this.estado = estado;
    }

    public Consulta(String motivo, String antecedentes, String signosvitales, String examenfisico, String diagnostico, String plan, Receta receta, double precio, Cita citaOrigen) {
        this.motivo = motivo;
        this.antecedentes = antecedentes;
        this.signosvitales = signosvitales;
        this.examenfisico = examenfisico;
        this.diagnostico = diagnostico;
        this.plan = plan;
        this.receta = receta;
        this.precio = precio;

        this.cita = citaOrigen;
        this.medico = citaOrigen.getMedico();
        this.paciente = citaOrigen.getPaciente();
        this.consultorio = citaOrigen.getConsultorio();
        this.estado = "ATENDIDA";

        this.ordenes = new Orden[5];
        this.cantordenes = 0;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Orden[] getOrdenes() {
        return ordenes;
    }

    public int getCantordenes() {
        return cantordenes;
    }

    public String getMotivo() {
        return motivo;
    }

    public Cita getCita() {
        return this.cita;
    }

    public Medico getMedico() {
        return medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Consultorio getConsultorio() {
        return consultorio;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    public double calcularTotal() {
        double total = this.precio;
        for (int i = 0; i < cantordenes; i++) {
            total += ordenes[i].getPrecio();
        }
        return total;
    }

    public void AgregarOrden(Orden orden) {
        if (this.cantordenes < ordenes.length) {
            ordenes[cantordenes] = orden;
            cantordenes++;
        } else {
            System.out.println("No se pueden agergar más ordenes");
        }
    }

    public String Mostrar() {
        String resumen = "\n===== RESUMEN CLÍNICO =====\n"
                + "Paciente: " + paciente.getNombres() + " " + paciente.getApellidos() + "\n"
                + "Médico: " + medico.getNombres() + " " + medico.getApellidos() + "\n"
                + "Motivo: " + motivo + "\n"
                + "Diagnóstico: " + diagnostico + "\n"
                + "Plan: " + plan + "\n"
                + "Precio: " + precio + "\n";

        if (receta != null) {
            resumen += "\n--- RECETA ---\n" + receta.Mostrar();
        }
        if (cantordenes > 0) {
            resumen += "--- ÓRDENES ---\n";
            for (int i = 0; i < cantordenes; i++) {
                resumen += (i + 1) + ". " + ordenes[i].Mostrar() + "\n";
            }
            resumen += "\n";
        }

        resumen += "Estado: " + estado + "\n============================\n";
        return resumen;
    }
    private boolean pagada = false; 

    public boolean isPagada() {
        return pagada;
    }

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }
}
