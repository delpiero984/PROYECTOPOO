/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Empleado extends Persona{
    private String rol;

    public Empleado(String dni, String nombres, String apellidos, String telefono,String rol ) {
        super(dni, nombres, apellidos, telefono);
        this.rol = rol;
    }

    
    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    @Override
    public String Mostrar(){
        return super.Mostrar()+"\nRol: "+this.rol;
    }
}