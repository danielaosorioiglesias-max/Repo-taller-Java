package Intermedios;

import java.util.Scanner;

//Descuento
public class Ejercicio14 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double vlrCompra, total, dcto;

        System.out.println("Ingrese el valor de la compra");
        vlrCompra = leer.nextDouble();

        if (vlrCompra < 50000){
            dcto= 0.00;
        } else if (vlrCompra <= 150000 && vlrCompra >= 50000) {
            dcto = 0.05;            
        } else if (vlrCompra <= 300000 && vlrCompra > 150000) {
            dcto = 0.10;
        }else {
            dcto = 0.15;
        }

        total = vlrCompra - (vlrCompra * dcto);
        System.out.println("El total a pagar es: " + total + " .Con un descuento de: " + (dcto*100) + "%");
    }
}
