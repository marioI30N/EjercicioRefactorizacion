/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1ut4;

/**
 *
 * @author mario
 */
public class Ejercicio1UT4 {

    public static void main(String[] args) {
      Factura F1 = new Factura ("Jose Antonio", 17.0, 23);
      Factura F2 = new Factura ("Raul", 8.0, 14);
      
      //F1.imprimirFactura();
      //F2.imprimirFactura();
      
      Cliente C1 = new Cliente (1, "Jose Antonio", 34, "Calle Balmes nº25, Barcelona");
      Cliente C2 = new Cliente (2, "Raul", 29, "Gran Vía nº217, Madrid");
      
      C1.imprimirCliente();
      C2.imprimirCliente();
    }
}

