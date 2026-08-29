package Intermedios;

import java.util.Scanner;

//Mayor de tres números.
public class Ejercicio15 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int num1, num2, num3;
        System.out.println("Ingrese el primer número");
        num1 = leer.nextInt();
        System.out.println("Ingrese el segundo número");
        num2 = leer.nextInt();
        System.out.println("Ingrese el tercer número");
        num3 = leer.nextInt();

        if (num1 > num2 && num1 > num3){
            System.out.println("El mayor número es el número: " + num1);
        } else if (num2 > num1 && num2 > num3) {
            System.out.println("El mayor número es el número: " + num2);
        }else {
            System.out.println("El mayor número es el número: " + num3);
        }
    }
}
