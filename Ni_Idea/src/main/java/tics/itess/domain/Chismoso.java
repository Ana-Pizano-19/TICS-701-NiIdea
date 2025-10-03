/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tics.itess.domain;

/**
 *
 * @author anade
 */
public class Chismoso {
      private String nombre;
    private String institucion;
    private String correo;

    // Constructor
    public Chismoso(int idUsuario, String username, String password,
                      String nombre, String institucion, String correo) {
        this.nombre = nombre;
        this.institucion = institucion;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
}
