package Basicos;

import java.util.Scanner;

public class Ejercicio33 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n=8, i=0, max=0, min=0;
        int [] vector = new int[8];

        while (i < n){
            System.out.println("Ingrese el valor en posicón " + (i+1));
            vector[i] = leer.nextInt();
            i++;
        }
        for (i=0; i<n; i++){
            if (vector[i]>max){
                max= vector[i];
            } else if (vector[i]<min) {
                min=vector[i];
            }
        }
        System.out.println("El máximo valor del vector es: " + max + " y el mínimo es: " + min);
    }
}
