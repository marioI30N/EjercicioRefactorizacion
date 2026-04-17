/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1ut4;

/**
 *
 * @author mario
 * Clase cliente para crear los objetos Cliente
 */
public class Cliente {
    
    /** ID del cliente que realiza la compra */
    private int ID_cliente;
    /** Nombre del cliente que realiza la compra */
    private String nombre;
    /** Edad del cliente que realiza la compra */
    private int edad;
    /** Dirección del cliente que realiza la compra */
    private String direccion; 
    
    /** Constructor de la clase Cliente que inicializa los datos del cliente.
     * @param ID_cliente Identificador único del cliente.
     * @param nombre Nombre completo del cliente.
     * @param edad Edad actual del cliente.
     * @param direccion El domicilio de contacto del cliente.
     */
    public Cliente (int ID_cliente, String nombre, int edad, String direccion){
        this.ID_cliente = ID_cliente;
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
    }
    /**
     * Método que imprime por consola los datos detallados del cliente.
     */
   public void imprimirCliente(){
       System.out.println("nº cliente: " + ID_cliente);
       System.out.println("Nombre: " + nombre);
       System.out.println("Edad: " + edad);
       System.out.println("Dirección: " + direccion);
   }
}
