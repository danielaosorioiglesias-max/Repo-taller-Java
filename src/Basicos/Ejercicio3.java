package Basicos;

import java.util.Scanner;

//Conversión de Celsius a Fahrenheit.
public class Ejercicio3 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double celsius, fahrenheit;

        System.out.println("Ingrese la temperatura en grados Celsius");
        celsius = leer.nextDouble();
        fahrenheit = (celsius*(9/5)) + 32;

        System.out.println("La temperatura en grados Fahrenheit es: ");
        System.out.printf("%.2f",fahrenheit);
    }
}
