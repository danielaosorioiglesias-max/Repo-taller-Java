package Intermedios;

import java.util.Scanner;

//Determinar si un numero es primo
public class Ejercicio27 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int numero=0, i=0, div=0;

        System.out.println("Ingresa un número entero mayor a 1");
        numero = leer.nextInt();

        for(i=1; i <= numero; i++){
            if(numero % i == 0){
                div+=1;
            }
        }

        if (div==2){
            System.out.println("El número " + numero + " es primo");
        }else {
            System.out.println("El número " + numero + " NO es primo");
        }
    }
}
