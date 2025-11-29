/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import modelos.Factura;

/**
 *
 * @author USER
 */
public class GestionFactura {
    
    private static Factura[] facturas;
    private static int cantidad;

    public GestionFactura() {   
        if (facturas == null) { 
            facturas = new Factura[100];
            cantidad = 0;
        }
    }

    public static Factura[] getFacturas() {
        return facturas;
    }

    public static int getCantidad() {
        return cantidad;
    }
    

    public void AñadirFactura(Factura factura) {
        if (cantidad < facturas.length) {
            facturas[cantidad] = factura;
            cantidad++;
        } else {
            System.out.println("No hay espacio");
        }
    }

    public void EliminarFactura(int numero) {
        for (int i = 0; i < cantidad; i++) {
            if (facturas[i].getNumero() == numero) {
                facturas[i] = facturas[cantidad - 1];
                facturas[cantidad-1]=null;
                cantidad--;
                System.out.println("Factura de numero: "+numero+" eliminada correctamente");
                return;
            }
        }
        System.out.println("No se encontro una factura con el numero: "+numero);
        
    }
    
    public double CalculototalFacturado(){
        double suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma += facturas[i].CalcularPago();
        }
        return suma;
    }
    
    public String Mostrar(){
        if (cantidad == 0) {
            return "No hay facturas registradas.";
        }

        String cad = "\n===== LISTA DE FACTURAS =====\n";

        for (int i = 0; i < cantidad; i++) {
            cad += "\n--- FACTURA " + (i + 1) + " ---\n";
            cad += facturas[i].Mostrar() + "\n";
        }

        cad += "\nTOTAL FACTURADO: " + CalculototalFacturado() + "\n";

        return cad;
    }
}