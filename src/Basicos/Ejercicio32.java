package Basicos;

import java.util.Scanner;

public class Ejercicio32 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n=10, i=0;
        int [] vector = new int[10];
        double suma=0, prom;

        while (i < n){
            System.out.println("Ingrese el valor en posicón " + (i+1));
            vector[i] = leer.nextInt();
            i++;
        }
        for (i=0; i<=n-1; i++){
            suma+= vector[i];
        }
        System.out.println("La suma de todos los elementos del vector es: " + suma);
        prom=suma/n;
        System.out.println("El promedio de sus elementos es: " + prom);
    }
}
