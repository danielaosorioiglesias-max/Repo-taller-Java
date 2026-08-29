package Basicos;

import java.util.Scanner;

//Area de un circulo.
public class Ejercicio4 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double radio, area, circunf;

        System.out.println("Ingrese el radio del circulo del que requiere el área");
        radio = leer.nextDouble();

        area= Math.PI * Math.pow(radio,2);
        circunf = 2 * Math.PI * radio;

        System.out.println("El área del circulo es: ");
        System.out.printf("%.2f", area);
        System.out.println();
        System.out.println("Y su circunferencia es: ");
        System.out.printf("%.2f", circunf);
    }
}
