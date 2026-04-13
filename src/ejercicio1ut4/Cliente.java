/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1ut4;

/**
 *
 * @author mario
 */
public class Cliente {
    
    private int ID_cliente;
    private String nombre;
    private int edad;
    private String direccion;
    
    public Cliente (int ID_cliente, String nombre, int edad, String direccion){
        this.ID_cliente = ID_cliente;
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
    }
   public void imprimirCliente(){
       System.out.println("nº cliente: " + ID_cliente);
       System.out.println("Nombre: " + nombre);
       System.out.println("Edad: " + edad);
       System.out.println("Dirección: " + direccion);
   }
}
