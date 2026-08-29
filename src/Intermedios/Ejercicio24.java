package Intermedios;

import java.util.Scanner;

//Suma de pares entre 1 y N
public class Ejercicio24 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int numero, pares=0, i;

        System.out.println("Ingrese un número");
        numero = leer.nextInt();

        for (i=0; i<=numero; i++ ){
            if (i %2 == 0){
                pares += i;
            }
        }
        System.out.println("La suma de los números pares hasta el número " + numero + " es: " + pares);
    }
}
