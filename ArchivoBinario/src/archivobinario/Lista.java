/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package archivobinario;

import java.util.logging.Logger;
import java.util.logging.Level;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lidia24
 */
public class Lista {

    private ArrayList<Dato> Agenda;
    private String Nombre_Archivo = "Amigos.dat";
    private Scanner Leer;

    public Lista(){
        Agenda = new ArrayList<>();
        Leer = new Scanner(System.in);
    }

    // -----------  Guardar lista completa -------------------
    public void GuardarLista(){
        try (ObjectOutputStream oos =
             new ObjectOutputStream(new FileOutputStream(Nombre_Archivo))) {

            oos.writeObject(Agenda);
            System.out.println("--Datos guardados con exito");

        } catch (IOException e){
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // ----------------- Leer lista completa --------------------
    public void LeerLista(){
        File archivo = new File(Nombre_Archivo);

        if(!archivo.exists()){
            Agenda = new ArrayList<>();
            return;
        }

        try (ObjectInputStream ois =
             new ObjectInputStream(new FileInputStream(archivo))) {

            Agenda = (ArrayList<Dato>) ois.readObject();

        } catch (Exception e){
            System.out.println("Error al leer archivo");
            Agenda = new ArrayList<>();
        }
    }
    

    // -------------- Pedir datos ----------------------
    public Dato PedirDatos(){
        Dato contacto = new Dato();

        System.out.println("Nombre:");
        contacto.setNombre(Leer.next());

        System.out.println("Apellido:");
        contacto.setApellido(Leer.next());

        System.out.println("Telefono:");
        contacto.setTelefono(Leer.next());

        System.out.println("Correo:");
        contacto.setCorreo(Leer.next());

        return contacto;
    }

    // -------  Nuevo contacto --------------------------
    public void NuevoContacto(){
        System.out.println("---- NUEVO CONTACTO ----");
        LeerLista(); // cargar datos actuales

        Dato contacto = PedirDatos();
        Agenda.add(contacto);

    }

    // ------  Mostrar lista -------------------
    public void ListarDatos(){
        LeerLista();

        System.out.println("----LISTA DE CONTACTOS---");

        for(Dato d : Agenda){
            System.out.println("Nombre: " + d.getNombre());
            System.out.println("Apellido: " + d.getApellido());
            System.out.println("Telefono: " + d.getTelefono());
            System.out.println("Correo: " + d.getCorreo());
            System.out.println("--------------------------------------");
        }
    }
}
