package Intermedios;

import java.util.Scanner;

public class Ejercicio35 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n=6, i=0, aux=0;
        int [] vector = new int[n];

        while (i < n){
            System.out.println("Ingrese el valor en posicón " + (i+1));
            vector[i] = leer.nextInt();
            i++;
        }
        System.out.println("--------Vector Original----------");
        for (i=0; i <= n-1; i++){
            System.out.println(vector[i]);
        }

        for(i=0; i<n; i++){
            aux = vector[n-1-i];
        }

        System.out.println("--------Vector Invertido----------");
        for (i=0; i < n; i++){
            System.out.println(aux);
        }
    }
}
