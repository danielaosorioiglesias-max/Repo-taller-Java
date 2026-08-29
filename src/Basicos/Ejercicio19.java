package Basicos;

import java.util.Scanner;

//Validar numero positivo con do while.
public class Ejercicio19 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int numero;

        do{
            System.out.println("Ingrese un número positivo");
            numero = leer.nextInt();
        } while (numero < 0);

        System.out.println("¡Muy bien! " + numero + " es un número positivo");
    }
}
