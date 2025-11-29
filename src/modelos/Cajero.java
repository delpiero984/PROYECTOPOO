/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import Controller.GestionConsulta;
import Controller.GestionFactura;

/**
 *
 * @author USER
 */
public class Cajero extends Empleado {

    private GestionFactura gestionfactura;
    private GestionConsulta gestionconsulta;
    private String metododepago;

    public Cajero(String dni, String nombres, String apellidos, String telefono, String rol, GestionFactura gestionfactura,
            GestionConsulta gestionconsulta, String metododepago) {
        super(dni, nombres, apellidos, telefono, rol);
        this.gestionconsulta = gestionconsulta;
        this.gestionfactura = gestionfactura;
        this.metododepago = metododepago;
    }

    public double CalcularTotal(Consulta consulta) {
        double total = consulta.getPrecio();
        for (int i = 0; i < consulta.getCantordenes(); i++) {
            total += consulta.getOrdenes()[i].getPrecio();
        }
        return total;
    }

    public Factura generarFactura(int numero, String descripcion, Consulta consulta, String metodoDePago) {

        if (!consulta.getEstado().equalsIgnoreCase("ATENDIDA")) {
            System.out.println("No se puede generar factura: la consulta no ha sido atendida.");
            return null;
        }
        Factura factura = new Factura(numero, descripcion, consulta, metodoDePago);
        factura.setMontototal(CalcularTotal(consulta));
        gestionfactura.AñadirFactura(factura);

        return factura;
    }

    @Override
    public String Mostrar() {
        return super.Mostrar() + "Metodo de pago: " + this.metododepago + "\n";
    }

    public String GenerarComprobante(Factura f, Consulta consulta) {
        return f.Mostrar();
    }
}
