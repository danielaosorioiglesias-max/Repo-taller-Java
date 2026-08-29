package Intermedios;

import java.util.Scanner;

//Serie Fibonacci.
public class Ejercicio29 {
    static void main(String[] args) {

        Scanner Leer = new Scanner(System.in);

        int n = 0, i, num1, num2, acum;
        num1 = 0;
        num2 = 1;

        System.out.println("Hasta que valor de la serie quieres mostrar");
        n = Leer.nextInt();
        System.out.println();

        for (i=1; i<=n; i++){
            System.out.println(num1 + "");
            acum=num1+num2;
            num1=num2;
            num2=acum;
        }
    }
}