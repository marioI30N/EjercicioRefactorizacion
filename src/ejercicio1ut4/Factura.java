/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1ut4;

/**
 *
 * @author mario
 * Clase principal que gestiona el flujo de la aplicación de facturación.
 * Contiene la lógica de cálculo y la ejecución principal. 
 */
public class Factura {
    //Clase refactorizada con Patrón Extract Class
    /**Nombre del cliente referenciado en la factura*/
    private String nombre;
    /**Precio del artrículo/s*/
    private double precio;
    /**Cantidad de productos facturados*/
    private int cantidad;
    
    /**
     * Constructor de la clase Factura que inicializa los datos de la Factura.
     * @param nombre Nombre completo del cliente
     * @param precio Precio del/los artículos comprados
     * @param cantidad Cantidad de productos facturados
     */
public Factura (String nombre, double precio, int cantidad){
    this.nombre= nombre;
    this.precio= precio;
    this.cantidad= cantidad;
    }
/**
 * Método para aplicar descuento a partir de la compra de 10 artículos.
 * @param total El importe bruto antes de descuentos.
 * @return El precio final tras aplicar el descuento del 10% si corresponde.
 */
public double aplicarDescuento(double total){
    if (cantidad > 10) {
        total = total - (total * 0.1);
    }                       
        return total;
}

/**
 * Método para caulcular el precio total teniendo en cuenta el método anterior aplicarDescuento()
 * @return El importe total de la factura.
 */

public double calcularPrecioTotal(){
        double total = precio * cantidad;
        return aplicarDescuento(total) ;
}

/**
 * Método para imprimir los datos de la factura.
 */
public void imprimirFactura() {
        System.out.println("Cliente: " + nombre);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Total a pagar: " + calcularPrecioTotal());
    }
}




