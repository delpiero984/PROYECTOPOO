/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Orden {

    private String nombre;
    private String descripcion;
    private double precio;
    private String estado;
    private String resultado;

    public Orden(String nombre, String descripcion, double precio, String estado) {
        if (precio < 0) {
            System.out.println("El precio no puede ser negativo.");
        }
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.estado = estado;
        this.resultado = null;
    }

    public double getPrecio() {
        return precio;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            System.out.println("El precio no puede ser negativo.");
            return;
        }
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    

    public String Mostrar() {
        String txt = "Orden: " + nombre
                + "\nDescripcion: " + descripcion
                + "\nPrecio: " + precio
                + "\nEstado: " + estado;
        if (resultado != null) {
            txt += "\nResultado: " + resultado;
        }

        return txt + "\n";
    }

}
