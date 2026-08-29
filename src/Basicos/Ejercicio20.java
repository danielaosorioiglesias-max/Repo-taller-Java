package Basicos;

import java.util.Scanner;

//Suma de los primeros N naturales
public class Ejercicio20 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int i, n, suma=0;

        System.out.println("Ingresa un número Natural");
        n = leer.nextInt();

        for (i=0; i <= n; i++){
            suma = suma + i;
        }
        System.out.println("Esta es la suma de los números hasta el número " + n);
        System.out.println(suma);
    }
}
