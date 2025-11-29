/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public interface HorarioDisponible {
    
    public boolean agregarHorario(Horario horario);
    public boolean estaDisponible(String fecha, String hora);
    
}
