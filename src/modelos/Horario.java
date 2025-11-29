/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Horario {

    private String dia;
    private String horaInicio;
    private String horaFin;

    public Horario(String dia, String horaInicio, String horaFin) { 
        this.dia=dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }
    
    

    public boolean Coincide(String diaConsulta, String horaConsulta) {
        if (!dia.equalsIgnoreCase(diaConsulta)) 
            return false;

        return horaConsulta.compareTo(horaInicio) >= 0 &&
               horaConsulta.compareTo(horaFin) <= 0;
    }

    public String Mostrar() {
        return dia + ": " + horaInicio + " - " + horaFin;
    }
}
