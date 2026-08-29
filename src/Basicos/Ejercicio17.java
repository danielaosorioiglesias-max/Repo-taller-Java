package Basicos;

import java.util.Scanner;

//Tabla de multiplicar.
public class Ejercicio17 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int num, i;
        System.out.println("Ingresa un número para mostrar su tabla de multiplicar");
        num = leer.nextInt();

        for (i=0; i<=10; i++){
            System.out.println(num + " X " + i + " = " + (num*i));
        }
    }
}
