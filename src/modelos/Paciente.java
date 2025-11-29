/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Paciente extends Persona {
    private String fechadenacimiento;
    private String sexo;
    private String contactoemergencia;
    private HistoriaClinica historia;
    private Cita[] citas;
    

    public Paciente(String dni, String nombres, String apellidos, String telefono, String fechadenacimiento, String sexo, String contactoemergencia) {
        super(dni, nombres, apellidos, telefono);
        this.fechadenacimiento = fechadenacimiento;
        this.sexo = sexo;
        this.contactoemergencia = contactoemergencia;
        this.historia= new HistoriaClinica(this);
    }

    public String getFechadenacimiento() {
        return fechadenacimiento;
    }

    public void setFechadenacimiento(String fechadenacimiento) {
        this.fechadenacimiento = fechadenacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getContactoemergencia() {
        return contactoemergencia;
    }

    public void setContactoemergencia(String contactoemergencia) {
        this.contactoemergencia = contactoemergencia;
    }

    public HistoriaClinica getHistoria() {
        return historia;
    }

    public Cita[] getCitas() {
        return citas;
    }

    public void RegistrarEnHistoria(Consulta consulta) {
        historia.AñadirConsulta(consulta);
    }

    public void setCitas(Cita[] citas) {
        this.citas = citas;
    }
    
    
    
    @Override
    public String Mostrar(){
        return super.Mostrar()+"\nFecha de nacimiento: "+this.fechadenacimiento+"\nSexo: "+this.sexo+
                "\nContacto de emergencia: "+this.contactoemergencia+"\n";
    }
}
