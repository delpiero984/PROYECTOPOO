/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

public class Usuario {

    private String username;
    private String password;
    private String role;

    public Usuario(String username, String password, String role) {
        this.username = username;
        this.password = password;
        setRole(role);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        if (esRolValido(role)) {
            this.role = role;
        } else {
            System.out.println("ERROR: Rol inválido. Roles permitidos: administrador, cajero, recepcionista, medico");
        }
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private boolean esRolValido(String rol) {
        if (rol == null) {
            return false;
        }
        return rol.equalsIgnoreCase("administrador")
                || rol.equalsIgnoreCase("cajero")
                || rol.equalsIgnoreCase("recepcionista")
                || rol.equalsIgnoreCase("medico");
    }

    public boolean Autentica(String user, String password) {
        return this.getUsername().equals(user) && this.password.equals(password);
    }

    @Override
    public String toString() {
        return "Usuario: " + this.username + "\nRole: " + this.role;
    }
}
