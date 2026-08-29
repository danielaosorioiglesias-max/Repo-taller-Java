package Basicos;

import java.util.Scanner;

public class Ejercicio31 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n=5, i=0;
        int [] vector = new int[5];

        while (i < n){
            System.out.println("Ingrese el valor en posicón " + (i+1));
            vector[i] = leer.nextInt();
            i++;
        }
        System.out.println("--------Vector----------");
        for (i = 0; i <= n - 1; i++) {
            System.out.println(vector[i]);
        }







    }
}
