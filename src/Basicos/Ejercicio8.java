package Basicos;

import java.util.Scanner;

//Signo de un número.
public class Ejercicio8 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double num;
        System.out.println("Ingrese el número del cual quiere conocer su signo");
        num = leer.nextDouble();

        if (num == 0){
            System.out.println("El número es cero");
        } else if (num > 0) {
            System.out.println("El número es positivo");
        }else{
            System.out.println("El número es negativo");
        }
    }
}
