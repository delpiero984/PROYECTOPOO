/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Factura {
    private int numero;
    private String descripcion;
    private double montototal;
    private Consulta consulta;
    private String metododepago;

    public Factura(int numero, String descripcion, Consulta consulta, String metododepago) {
        this.numero = numero;
        this.descripcion = descripcion;
        this.consulta = consulta;
        this.metododepago = metododepago;
        this.montototal=CalcularPago();
    }
    
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getMontototal() {
        return montototal;
    }

    public void setMontototal(double montototal) {
        this.montototal = montototal;
    }

    public Consulta getConsulta() {
        return consulta;
    }
    


    public double CalcularPago(){
        double total=consulta.getPrecio();
        for (int i = 0; i < consulta.getCantordenes(); i++) {
            total+=consulta.getOrdenes()[i].getPrecio();
        }
        return total;
        
    }
    public String Mostrar(){
        String texto = "";
        texto += "======== FACTURA ========\n";
        texto += "Factura N°: " + numero + "\n";
        texto += "Descripción: " + descripcion + "\n";
        texto += "Metodo de pago: " + metododepago + "\n\n";
        texto += "Fecha: " + consulta.getCita().getFecha() + "\n";
        texto += "Hora: " + consulta.getCita().getHora() + "\n\n";
        texto += "Total a pagar: " + montototal + "\n";
        texto += "==========================\n";

        return texto;
    }   
}
