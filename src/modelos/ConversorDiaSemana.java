/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class ConversorDiaSemana implements ConversorDia {

    @Override
    public String obtenerDiaconFecha(String fecha) {
        String [] partes =fecha.split("/");
        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int año = Integer.parseInt(partes[2]);
        if (mes<3) {
            mes+=12;
            año-=1;
        }
        int K = año % 100;
        int J = año / 100; 
        int h = (dia + (13 * (mes + 1)) / 5 + K + (K / 4) + (J / 4) + (5 * J)) % 7;

        switch (h) {
            case 2: return "Lunes";
            case 3: return "Martes";
            case 4: return "Miércoles";
            case 5: return "Jueves";
            case 6: return "Viernes";
            case 0: return "Sábado";
            case 1: return "Domingo";
        }

        return "";
    }
    
}
