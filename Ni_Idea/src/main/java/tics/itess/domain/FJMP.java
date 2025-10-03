/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tics.itess.domain;

/**
 *
 * @author anade
 */
public class FJMP {
    private String nombre;
    private String correo;
    private String departamento;

    // Constructor
    public FJMP(int idUsuario, String username, String password,
                   String nombre, String correo, String departamento) {
        this.nombre = nombre;
        this.correo = correo;
        this.departamento = departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
}
