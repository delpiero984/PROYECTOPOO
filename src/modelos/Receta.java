/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author USER
 */
public class Receta {

    private Medicamento[] medicamentos;
    private int cantidad;

    public Receta() {
        this.medicamentos = new Medicamento[10];
        this.cantidad = 0;
    }

    public static Receta CrearReceta(String nombre, String marca, double dosis, int frecuencia, int duracion) {
        Receta nueva = new Receta();
        nueva.AgregarMedicamento(dosis, frecuencia, duracion, nombre, marca);
        return nueva;

    }

    public void AgregarMedicamento(double dosis, int frecuencia, int duracion, String nombre, String marca) {
        if (dosis <= 0 || frecuencia <= 0 || duracion <= 0) {
            System.out.println("Datos inválidos para el medicamento.");
            return;
        }
        if (this.cantidad < medicamentos.length) {
            this.medicamentos[cantidad] = new Medicamento(dosis, frecuencia, duracion, nombre, marca);
            cantidad++;
        } else {
            System.out.println("No hay espacio para más medicamentos");
        }
    }

    public void EliminarMedicamento(String nombre) {
        for (int i = 0; i < cantidad; i++) {
            if (medicamentos[i].getNombre().equals(nombre)) {
                medicamentos[i] = medicamentos[cantidad - 1];
                medicamentos[cantidad-1]=null;
                cantidad--;
                System.out.println("Se elimino el medicamento");
                return;
            }
        }
        System.out.println("No se ha encontrado ese medicamento");
    }

    public boolean VerificarMedicamento(String nombre) {
        for (int i = 0; i < cantidad; i++) {
            if (medicamentos[i].getNombre().equals(nombre)) {
                return true;
            }
        }
        return false;
    }

    public void Modificar(String nombredemedicamento, double nuevadosis, int nuevafrecuencia, int nuevaduracion, String nuevoNombre, String nuevaMarca) {
        for (int i = 0; i < cantidad; i++) {
            if (medicamentos[i].getNombre().equals(nombredemedicamento)) {
                medicamentos[i].setDosis(nuevadosis);
                medicamentos[i].setDuracion(nuevaduracion);
                medicamentos[i].setFrecuencia(nuevafrecuencia);
                medicamentos[i].setMarca(nuevaMarca);
                medicamentos[i].setNombre(nuevoNombre);
                System.out.println("Medicamento modificado correctamente");
                return;
            }
        }
        System.out.println("No se encontro ese medicamento");
    }

    public String Mostrar() {
        String cad = "--- RECETA MÉDICA ---\n";

        if (cantidad == 0) {
            cad += "(No contiene medicamentos)\n";
            return cad;
        }

        for (int i = 0; i < cantidad; i++) {
            cad += (i + 1) + ". " + medicamentos[i].Mostrar() + "\n";
        }
        return cad;
    }
}
