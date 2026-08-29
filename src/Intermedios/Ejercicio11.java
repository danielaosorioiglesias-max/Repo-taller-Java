package Intermedios;

import java.util.Scanner;

//Clasificación de un número.
public class Ejercicio11 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double numero;
        System.out.println("Ingrese un número");
        numero = leer.nextDouble();

        if (numero < 0){
            System.out.println("El número es negativo");
        } else if (numero == 0) {
            System.out.println("El número es cero");
        }else {
            System.out.println("El número es positivo");
        }
        if (numero % 2 == 0){
            System.out.println("El número es par");
        }else {
            System.out.println("El número es impar");
        }
    }
}
