/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package archivobinario;
import java.io.*;

/**
 *
 * @author lidia24
 */
public class Dato implements Serializable {
    
    // ------- Atributos -------------
    private String Nombre;
    private String Apellido;
    private String Telefono ; 
    private String Correo;
    
    // ------- Constructor sin parametro ------
    public Dato(){
        this.Nombre = "";
        this.Apellido ="";
        this.Telefono = "";
        this.Correo = "";
    }
    
    // ------- Constructor con parametro 
    public Dato(String Nombre,String Apellido,String Telefono, String Correo ){
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Telefono = Telefono;
        this.Correo = Correo;
    }
    
    //  --------- Metodos de acceso ---------

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }
}
