/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Medicamento {

    private double dosis;
    private int frecuencia;
    private int duracion;
    private String nombre;
    private String marca;

    public Medicamento(double dosis, int frecuencia, int duracion, String nombre, String marca) {
        if (dosis <= 0 || frecuencia <= 0 || duracion <= 0) {
            System.out.println("Los valores del medicamento deben ser positivos.");
        }
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.duracion = duracion;
        this.nombre = nombre;
        this.marca = marca;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDosis() {
        return dosis;
    }

    public void setDosis(double dosis) {
        this.dosis = dosis;
    }

    public int getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(int frecuencia) {
        this.frecuencia = frecuencia;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String Mostrar() {
        return "Medicamento: " + nombre +
               "\nMarca: " + marca +
               "\nDosis: " + dosis + " mg" +
               "\nFrecuencia: " + frecuencia + " veces al día" +
               "\nDuración: " + duracion + " días";
    }
}
