package Basicos;

import java.util.Scanner;

//Numeros pares de unvector.
public class Ejercicio34 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n=10, i=0, par=0;
        int [] vector = new int [10];

        while (i < n){
            System.out.println("Ingrese el valor en posicón " + (i+1));
            vector[i] = leer.nextInt();
            i++;
        }
        for (i=0; i<n; i++){
            if(vector[i] %2 ==0){
                par++;
            }
        }
        System.out.println("El vector tiene " + par + " números pares");

    }
}
