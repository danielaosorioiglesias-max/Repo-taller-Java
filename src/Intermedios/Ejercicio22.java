package Intermedios;

import java.util.Scanner;

//Factorial de un número.
public class Ejercicio22 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n, i;
        long factorial = 1;

        System.out.println("Ingresa el número para calcular su factorial");
        n = leer.nextInt();

        for (i=1; i<=n; i++){
            factorial*= i;
        }
        System.out.println("La factorial del número " + n +  " es " + factorial);
    }
}
