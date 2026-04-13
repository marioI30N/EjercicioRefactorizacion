/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1ut4;

/**
 *
 * @author mario
 */
public class Factura {
    //Clase refactorizada con Patrón Extract Class
    private String nombre;
    private double precio;
    private int cantidad;
    
public Factura (String nombre, double precio, int cantidad){
    this.nombre= nombre;
    this.precio= precio;
    this.cantidad= cantidad;
    }

public double aplicarDescuento(double total){
    if (cantidad > 10) {
        total = total - (total * 0.1);
    }                       
        return total;
}

public double calcularPrecioTotal(){
        double total = precio * cantidad;
        return aplicarDescuento(total) ;
}

public void imprimirFactura() {
        System.out.println("Cliente: " + nombre);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Total a pagar: " + calcularPrecioTotal());
    }
}




