package modelos;

import Controller.*;

public class Sistema {


    private GestionEmpleado gestionEmpleados = new GestionEmpleado();
    private GestionConsultorio gestionConsultorios = new GestionConsultorio();
    private GestionCita gestionCitas = new GestionCita();
    private GestionPaciente gestionPacientes = new GestionPaciente();
    private GestionConsulta gestionConsulta = new GestionConsulta();
    private GestionFactura gestionFactura = new GestionFactura();


    private static Usuario[] usuarios;
    private static int cantidad;

    public Sistema() {

        if (usuarios == null) {
            usuarios = new Usuario[1000];
            cantidad = 0;
        }
    }


    public GestionEmpleado getGestionEmpleados() { return gestionEmpleados; }
    public GestionConsultorio getGestionConsultorios() { return gestionConsultorios; }
    public GestionCita getGestionCitas() { return gestionCitas; }
    public GestionPaciente getGestionPacientes() { return gestionPacientes; }
    public GestionConsulta getGestionConsulta() { return gestionConsulta; }
    public GestionFactura getGestionFactura() { return gestionFactura; }

    public void Agregar(Usuario usuario) {
        if (cantidad < usuarios.length) {
            usuarios[cantidad] = usuario;
            cantidad++;
        } else {
            System.out.println("No hay espacio");
        }
    }

    public Usuario ValidarUsuario(String username, String password) {
        System.out.println("--- INTENTO DE LOGIN ---");
        System.out.println("Buscando a: " + username + " con clave: " + password);
        System.out.println("Total usuarios en memoria: " + cantidad);
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Revisando usuario #" + i + ": " + usuarios[i].getUsername() + " - " + usuarios[i].getPassword());

            if (usuarios[i].getUsername().equals(username) && 
                usuarios[i].getPassword().equals(password)) {
                return usuarios[i];
            }
        }
        return null;
    }
    

}